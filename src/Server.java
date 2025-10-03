import com.sun.net.httpserver.Headers;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.concurrent.Executors;

public class Server {
    public static void main(String[] args) throws Exception {
        // Bind to ephemeral port to avoid conflicts
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);

        Path publicRoot = Paths.get("public").toAbsolutePath();
        if (!Files.exists(publicRoot)) {
            Files.createDirectories(publicRoot);
        }

        server.createContext("/", new StaticFileHandler(publicRoot));
        server.setExecutor(Executors.newFixedThreadPool(4));
        server.start();
        int actualPort = server.getAddress().getPort();
        System.out.println("Dark Calc running: http://localhost:" + actualPort + "/");
    }

    static class StaticFileHandler implements HttpHandler {
        private final Path root;

        StaticFileHandler(Path root) {
            this.root = root;
        }

        @Override
        public void handle(HttpExchange exchange) throws IOException {
            try {
                if (!"GET".equalsIgnoreCase(exchange.getRequestMethod())) {
                    sendText(exchange, 405, "Method Not Allowed");
                    return;
                }

                String uriPath = exchange.getRequestURI().getPath();
                if (uriPath == null || uriPath.isEmpty() || "/".equals(uriPath)) {
                    uriPath = "/index.html";
                }

                // Prevent path traversal
                Path requested = root.resolve(uriPath.substring(1)).normalize();
                if (!requested.startsWith(root) || Files.isDirectory(requested) || !Files.exists(requested)) {
                    sendText(exchange, 404, "Not Found");
                    return;
                }

                String contentType = contentType(requested);
                Headers headers = exchange.getResponseHeaders();
                headers.add("Content-Type", contentType);
                headers.add("Cache-Control", "no-store");
                byte[] bytes = Files.readAllBytes(requested);
                exchange.sendResponseHeaders(200, bytes.length);
                try (OutputStream os = exchange.getResponseBody()) {
                    os.write(bytes);
                }
            } catch (Exception e) {
                sendText(exchange, 500, "Internal Server Error");
            } finally {
                exchange.close();
            }
        }

        private void sendText(HttpExchange exchange, int status, String text) throws IOException {
            Headers headers = exchange.getResponseHeaders();
            headers.add("Content-Type", "text/plain; charset=utf-8");
            headers.add("Cache-Control", "no-store");
            byte[] bytes = text.getBytes("UTF-8");
            exchange.sendResponseHeaders(status, bytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(bytes);
            }
        }

        private String contentType(Path path) {
            String name = path.getFileName().toString().toLowerCase();
            if (name.endsWith(".html")) return "text/html; charset=utf-8";
            if (name.endsWith(".css")) return "text/css; charset=utf-8";
            if (name.endsWith(".js")) return "application/javascript; charset=utf-8";
            if (name.endsWith(".svg")) return "image/svg+xml";
            if (name.endsWith(".png")) return "image/png";
            if (name.endsWith(".jpg") || name.endsWith(".jpeg")) return "image/jpeg";
            if (name.endsWith(".ico")) return "image/x-icon";
            return "application/octet-stream";
        }
    }
}