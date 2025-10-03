(() => {
  const display = document.getElementById('display');

  let a = null;        // first operand
  let b = null;        // second operand (when typing)
  let op = null;       // current operator
  let fresh = true;    // whether display should be replaced

  const format = (num) => {
    if (num === null || Number.isNaN(num)) return '0';
    const s = Number(num).toString();
    return s.length > 12 ? Number(num).toExponential(6) : s;
  };

  const setDisplay = (val) => {
    display.textContent = val;
  };

  const getDisplayNumber = () => {
    const v = display.textContent;
    const n = Number(v);
    return Number.isFinite(n) ? n : 0;
  };

  const handleDigit = (d) => {
    if (fresh || display.textContent === '0') {
      setDisplay(String(d));
      fresh = false;
    } else {
      setDisplay(display.textContent + String(d));
    }
  };

  const handleDot = () => {
    if (fresh) {
      setDisplay('0.');
      fresh = false;
      return;
    }
    if (!display.textContent.includes('.')) {
      setDisplay(display.textContent + '.');
    }
  };

  const applyOp = () => {
    if (a === null || op === null) return;
    const right = getDisplayNumber();
    let res = a;
    switch (op) {
      case '+': res = a + right; break;
      case '-': res = a - right; break;
      case '*': res = a * right; break;
      case '/': res = right === 0 ? NaN : a / right; break;
    }
    a = res;
    setDisplay(format(res));
    fresh = true;
  };

  const handleOp = (nextOp) => {
    if (op && !fresh) {
      applyOp();
    } else {
      a = getDisplayNumber();
      fresh = true;
    }
    op = nextOp;
  };

  const handleEquals = () => {
    if (!op) return;
    applyOp();
    op = null;
  };

  const handleClear = () => {
    a = null; b = null; op = null; fresh = true; setDisplay('0');
  };

  const handleToggleSign = () => {
    const n = getDisplayNumber();
    setDisplay(format(-n));
  };

  const handlePercent = () => {
    const n = getDisplayNumber();
    setDisplay(format(n / 100));
  };

  document.querySelectorAll('.key').forEach(btn => {
    btn.addEventListener('click', () => {
      const action = btn.getAttribute('data-action');
      switch (action) {
        case 'digit': handleDigit(btn.getAttribute('data-digit')); break;
        case 'dot': handleDot(); break;
        case 'op': handleOp(btn.getAttribute('data-op')); break;
        case 'equals': handleEquals(); break;
        case 'clear': handleClear(); break;
        case 'toggle-sign': handleToggleSign(); break;
        case 'percent': handlePercent(); break;
      }
    });
  });
})();