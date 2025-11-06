function Calculator() {
  const [display, setDisplay] = React.useState('0');
  const [prevValue, setPrevValue] = React.useState(null);
  const [operation, setOperation] = React.useState(null);
  const [newNumber, setNewNumber] = React.useState(true);

  const handleNumber = (num) => {
    if (newNumber) {
      setDisplay(String(num));
      setNewNumber(false);
    } else {
      setDisplay(display === '0' ? String(num) : display + num);
    }
  };

  const handleDecimal = () => {
    if (newNumber) {
      setDisplay('0.');
      setNewNumber(false);
    } else if (!display.includes('.')) {
      setDisplay(display + '.');
    }
  };

  const handleOperation = (op) => {
    const currentValue = parseFloat(display);
    
    if (prevValue === null) {
      setPrevValue(currentValue);
    } else if (operation) {
      const result = calculate(prevValue, currentValue, operation);
      setDisplay(String(result));
      setPrevValue(result);
    }
    
    setOperation(op);
    setNewNumber(true);
  };

  const calculate = (a, b, op) => {
    switch (op) {
      case '+': return a + b;
      case '-': return a - b;
      case '×': return a * b;
      case '÷': return b !== 0 ? a / b : 'Error';
      default: return b;
    }
  };

  const handleEquals = () => {
    if (operation && prevValue !== null) {
      const result = calculate(prevValue, parseFloat(display), operation);
      setDisplay(String(result));
      setPrevValue(null);
      setOperation(null);
      setNewNumber(true);
    }
  };

  const handleClear = () => {
    setDisplay('0');
    setPrevValue(null);
    setOperation(null);
    setNewNumber(true);
  };

  const handleBackspace = () => {
    if (display.length > 1) {
      setDisplay(display.slice(0, -1));
    } else {
      setDisplay('0');
    }
  };

  const Button = ({ value, onClick, className = '' }) => (
    React.createElement('button', {
      onClick: onClick,
      className: className,
      style: {
        padding: '20px',
        fontSize: '20px',
        border: 'none',
        borderRadius: '8px',
        cursor: 'pointer',
        fontWeight: '500',
        transition: 'all 0.2s',
        background: className.includes('operation') ? '#ff9500' : 
                   className.includes('function') ? '#a5a5a5' : '#505050',
        color: 'white',
        boxShadow: '0 2px 4px rgba(0,0,0,0.2)'
      },
      onMouseOver: (e) => e.target.style.opacity = '0.8',
      onMouseOut: (e) => e.target.style.opacity = '1'
    }, value)
  );

  return React.createElement('div', {
    style: {
      display: 'flex',
      justifyContent: 'center',
      alignItems: 'center',
      minHeight: '100vh',
      background: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)',
      fontFamily: 'Arial, sans-serif'
    }
  },
    React.createElement('div', {
      style: {
        background: '#1c1c1c',
        borderRadius: '20px',
        padding: '20px',
        boxShadow: '0 10px 50px rgba(0,0,0,0.3)',
        width: '320px'
      }
    },
      React.createElement('div', {
        style: {
          background: '#000',
          padding: '30px 20px',
          borderRadius: '10px',
          marginBottom: '20px',
          textAlign: 'right',
          fontSize: '48px',
          color: 'white',
          fontWeight: '300',
          minHeight: '80px',
          display: 'flex',
          alignItems: 'center',
          justifyContent: 'flex-end',
          wordBreak: 'break-all'
        }
      }, display),
      React.createElement('div', {
        style: {
          display: 'grid',
          gridTemplateColumns: 'repeat(4, 1fr)',
          gap: '10px'
        }
      },
        React.createElement(Button, { value: 'C', onClick: handleClear, className: 'function' }),
        React.createElement(Button, { value: '⌫', onClick: handleBackspace, className: 'function' }),
        React.createElement(Button, { value: '%', onClick: () => setDisplay(String(parseFloat(display) / 100)), className: 'function' }),
        React.createElement(Button, { value: '÷', onClick: () => handleOperation('÷'), className: 'operation' }),
        
        React.createElement(Button, { value: '7', onClick: () => handleNumber(7) }),
        React.createElement(Button, { value: '8', onClick: () => handleNumber(8) }),
        React.createElement(Button, { value: '9', onClick: () => handleNumber(9) }),
        React.createElement(Button, { value: '×', onClick: () => handleOperation('×'), className: 'operation' }),
        
        React.createElement(Button, { value: '4', onClick: () => handleNumber(4) }),
        React.createElement(Button, { value: '5', onClick: () => handleNumber(5) }),
        React.createElement(Button, { value: '6', onClick: () => handleNumber(6) }),
        React.createElement(Button, { value: '-', onClick: () => handleOperation('-'), className: 'operation' }),
        
        React.createElement(Button, { value: '1', onClick: () => handleNumber(1) }),
        React.createElement(Button, { value: '2', onClick: () => handleNumber(2) }),
        React.createElement(Button, { value: '3', onClick: () => handleNumber(3) }),
        React.createElement(Button, { value: '+', onClick: () => handleOperation('+'), className: 'operation' }),
        
        React.createElement(Button, { value: '±', onClick: () => setDisplay(String(parseFloat(display) * -1)) }),
        React.createElement(Button, { value: '0', onClick: () => handleNumber(0) }),
        React.createElement(Button, { value: '.', onClick: handleDecimal }),
        React.createElement(Button, { value: '=', onClick: handleEquals, className: 'operation' })
      )
    )
  );
}

ReactDOM.render(React.createElement(Calculator), document.getElementById('root'));