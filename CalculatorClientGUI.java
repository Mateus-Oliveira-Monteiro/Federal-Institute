import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.rmi.Naming;

public class CalculatorClientGUI extends JFrame implements ActionListener {
    
    private ICalculator calculator;
    private JTextField display;
    
    // State variables
    private double firstOperand = 0;
    private String operator = "";
    private boolean startNewNumber = true;
    
    private int currentBase = 10;
    private ButtonGroup baseGroup;
    private JRadioButton decButton;
    private JRadioButton binButton;
    private JRadioButton hexButton;

    // Theme colors
    private final Color bgColor = new Color(30, 30, 30);
    private final Color fgColor = new Color(240, 240, 240);
    private final Color btnColor = new Color(60, 60, 60);
    private final Color btnHoverColor = new Color(80, 80, 80);
    private final Color opColor = new Color(255, 150, 0);
    private final Font font = new Font("Segoe UI", Font.PLAIN, 24);
    private final Font displayFont = new Font("Segoe UI", Font.BOLD, 36);

    public CalculatorClientGUI() {
        super("Calculadora RMI");
        try {
            // Connect to the RMI server
            calculator = (ICalculator) Naming.lookup("rmi://localhost/CalculatorService");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao conectar ao servidor RMI: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }

        initUI();
    }

    private void initUI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 600);
        setLocationRelativeTo(null);
        getContentPane().setBackground(bgColor);
        setLayout(new BorderLayout(10, 10));

        // Display panel
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(bgColor);
        topPanel.setBorder(new EmptyBorder(20, 20, 10, 20));

        display = new JTextField("0");
        display.setFont(displayFont);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setBackground(bgColor);
        display.setForeground(fgColor);
        display.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, btnColor));
        display.setEditable(false);
        topPanel.add(display, BorderLayout.CENTER);

        // Base Conversion Panel
        JPanel basePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        basePanel.setBackground(bgColor);
        decButton = createRadioButton("Dec", true);
        binButton = createRadioButton("Bin", false);
        hexButton = createRadioButton("Hex", false);
        
        baseGroup = new ButtonGroup();
        baseGroup.add(decButton);
        baseGroup.add(binButton);
        baseGroup.add(hexButton);
        
        basePanel.add(decButton);
        basePanel.add(binButton);
        basePanel.add(hexButton);
        topPanel.add(basePanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);

        // Buttons panel
        JPanel gridPanel = new JPanel(new GridLayout(7, 4, 10, 10));
        gridPanel.setBackground(bgColor);
        gridPanel.setBorder(new EmptyBorder(10, 20, 20, 20));

        String[] buttons = {
            "AC", "n!", "Mod", "√",
            "D", "E", "F", "/",
            "A", "B", "C", "*",
            "7", "8", "9", "-",
            "4", "5", "6", "+",
            "1", "2", "3", "^",
            "0", ".", "%", "=" 
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(font);
            btn.setBackground(isOp(text) ? opColor : btnColor);
            btn.setForeground(isOp(text) ? Color.WHITE : fgColor);
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
            btn.addActionListener(this);
            gridPanel.add(btn);
        }

        add(gridPanel, BorderLayout.CENTER);
    }

    private JRadioButton createRadioButton(String text, boolean selected) {
        JRadioButton rb = new JRadioButton(text, selected);
        rb.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        rb.setForeground(fgColor);
        rb.setBackground(bgColor);
        rb.setFocusPainted(false);
        rb.addActionListener(e -> handleBaseChange(text));
        return rb;
    }

    private boolean isOp(String text) {
        return text.equals("AC") || text.equals("n!") || text.equals("Mod") || text.equals("√") || 
               text.equals("/") || text.equals("*") || text.equals("-") || text.equals("+") || 
               text.equals("=") || text.equals("^") || text.equals("%");
    }

    private void handleBaseChange(String newBaseStr) {
        int targetBase = 10;
        if (newBaseStr.equals("Bin")) targetBase = 2;
        if (newBaseStr.equals("Hex")) targetBase = 16;
        
        if (targetBase == currentBase) return;

        try {
            String currentVal = display.getText();
            String converted = calculator.convertBase(currentVal, currentBase, targetBase);
            display.setText(converted);
            currentBase = targetBase;
            startNewNumber = true;
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro de conversão: " + ex.getMessage());
            // revert radio button
            if(currentBase == 10) decButton.setSelected(true);
            else if(currentBase == 2) binButton.setSelected(true);
            else hexButton.setSelected(true);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        
        try {
            if ("0123456789ABCDEF.".contains(cmd) && cmd.length() == 1) {
                if (startNewNumber) {
                    display.setText(cmd);
                    startNewNumber = false;
                } else {
                    display.setText(display.getText() + cmd);
                }
            } else if (cmd.equals("AC")) {
                display.setText("0");
                firstOperand = 0;
                operator = "";
                startNewNumber = true;
            } else if (cmd.equals("n!")) {
                int val = Integer.parseInt(display.getText());
                long res = calculator.factorial(val);
                display.setText(String.valueOf(res));
                startNewNumber = true;
            } else if (cmd.equals("=")) {
                if (!operator.isEmpty()) {
                    double secondOperand = Double.parseDouble(display.getText());
                    double result = 0;
                    
                    switch (operator) {
                        case "+": result = calculator.add(firstOperand, secondOperand); break;
                        case "-": result = calculator.subtract(firstOperand, secondOperand); break;
                        case "*": result = calculator.multiply(firstOperand, secondOperand); break;
                        case "/": result = calculator.divide(firstOperand, secondOperand); break;
                        case "Mod": result = calculator.modulo(firstOperand, secondOperand); break;
                        case "√": result = calculator.root(firstOperand, secondOperand); break;
                        case "^": result = calculator.power(firstOperand, secondOperand); break;
                        case "%": result = calculator.percentage(firstOperand, secondOperand); break;
                    }
                    
                    if (result == Math.floor(result) && !Double.isInfinite(result)) {
                        display.setText(String.valueOf((long)result));
                    } else {
                        display.setText(String.valueOf(result));
                    }
                    operator = "";
                    startNewNumber = true;
                }
            } else {
                // binary operators (+, -, *, /, Mod, √, ^, %)
                firstOperand = Double.parseDouble(display.getText());
                operator = cmd;
                startNewNumber = true;
            }
        } catch (Exception ex) {
            display.setText("Erro");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            startNewNumber = true;
        }
    }

    public static void main(String[] args) {
        // Set Flat LookAndFeel roughly by using UIManager if we want, but simple colors work too.
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {}
        
        SwingUtilities.invokeLater(() -> {
            new CalculatorClientGUI().setVisible(true);
        });
    }
}
