# Java Calculator App — Dark Minimal Web Calculator

A sleek, minimalist calculator web app with a dark aesthetic, served by a tiny Java HTTP server. Designed for quick demos, learning, and everyday utility — no external dependencies and instant startup.

Keywords: java calculator, dark theme, minimalist UI, vanilla js, httpserver, static server, responsive grid, lightweight, no dependencies, path traversal protection, cross-platform

## Features
- Dark, minimal UI with modern styling and subtle shadows
- Core math operations: add, subtract, multiply, divide
- Helpers: percent (`%`), toggle sign (`±`), decimal point (`.`)
- Lightweight Java server using `com.sun.net.httpserver`
- Static asset serving with basic path traversal protection
- Auto-selected ephemeral port; URL printed on startup
- Responsive grid keypad with hover/active transitions

## Tech Stack
- Java 21 (JDK `HttpServer`)
- HTML5, CSS3
- Vanilla JavaScript

## Installation
Prerequisites:
- Java 21+ (check with `javac -version`)
- Git (optional for cloning the repository)

Clone the repository:
```
git clone https://github.com/MbengeniMuano/java-calculator-app.git
cd java-calculator-app
```

## Building & Running
Compile the server:
```
javac -d out src/Server.java
```

Run the server:
```
java -cp out Server
```

Open the printed URL (example):
```
http://localhost:63207/
```

## Usage
- Click number keys and operators to build expressions.
- Use `=` to evaluate the current expression.
- `AC` clears the calculator; `±` toggles sign; `%` converts the current value to a percentage.
- Decimal input is supported via the `.` key.

## Configuration
- The server binds to an ephemeral port to avoid conflicts and prints the URL at startup.
- To bind a fixed port, edit `src/Server.java` and replace the `new InetSocketAddress("127.0.0.1", 0)` with a specific port (e.g., `8080`). Recompile and rerun.

## Project Structure
```
src/
  Server.java        # Minimal static file server
public/
  index.html         # Calculator UI
  style.css          # Dark minimal styling
  app.js             # Calculator logic
out/                 # Compiled classes (generated)
```

## Troubleshooting
- If the port is busy, the server selects a different one and prints the correct URL.
- If assets return 404, ensure files exist under `public/` and paths are correct.
- If Java isn’t found, install JDK 21+ and ensure `javac`/`java` are in your PATH.

## Contributing
Issues and pull requests are welcome. For larger changes, please open an issue to discuss your proposal first.

## License
Licensed under the MIT License. See `LICENSE` for details.