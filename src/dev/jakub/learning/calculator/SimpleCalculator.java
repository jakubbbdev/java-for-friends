package dev.jakub.learning.calculator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * SimpleCalculator - Einfacher Swing Taschenrechner
 * 
 * Diese Klasse demonstriert:
 * - Swing GUI Framework
 * - Event Handling mit ActionListener
 * - GridLayout für Button-Anordnung
 * - BorderLayout für Gesamtlayout
 * - JTextField für Display
 * - JButton für Eingabe
 * - Mathematische Operationen
 * - State Management
 */
public class SimpleCalculator extends JFrame implements ActionListener {
    
    // UI-Komponenten
    private JTextField displayField;
    private JButton[] numberButtons;
    private JButton[] operatorButtons;
    private JButton equalsButton, clearButton, clearEntryButton, backspaceButton, decimalButton;
    
    // Rechner-Zustand
    private String currentNumber = "";
    private String previousNumber = "";
    private String operation = "";
    private boolean waitingForNewNumber = false;
    
    // Konstanten
    private static final String[] NUMBER_LABELS = {"7", "8", "9", "4", "5", "6", "1", "2", "3", "0"};
    private static final String[] OPERATOR_LABELS = {"÷", "×", "-", "+"};
    
    /**
     * Konstruktor - erstellt den Taschenrechner
     */
    public SimpleCalculator() {
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Apple Style Taschenrechner");
        setResizable(false);
        setSize(320, 500); // Apple Style Größe
        setLocationRelativeTo(null); // Zentriert das Fenster
    }
    
    /**
     * Initialisiert alle UI-Komponenten mit Apple-Style Design
     */
    private void initializeComponents() {
        // Apple-Style Farben
        Color darkBackground = new Color(28, 28, 30);      // Dunkler Hintergrund
        Color darkerBackground = new Color(22, 22, 24);    // Noch dunkler
        Color lightGray = new Color(99, 99, 102);          // Hellgrau für Zahlen
        Color orange = new Color(255, 149, 0);             // Apple Orange
        Color blue = new Color(0, 122, 255);               // Apple Blau
        Color red = new Color(255, 59, 48);                // Apple Rot
        Color white = new Color(255, 255, 255);            // Weiß für Text
        
        // Display Field - Apple Style
        displayField = new JTextField("0", 20);
        displayField.setHorizontalAlignment(JTextField.RIGHT);
        displayField.setFont(new Font("SF Pro Display", Font.PLAIN, 32));
        displayField.setEditable(false);
        displayField.setBackground(darkBackground);
        displayField.setForeground(white);
        displayField.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        displayField.setCaretColor(white);
        
        // Hauptfenster Hintergrund
        getContentPane().setBackground(darkBackground);
        
        // Number Buttons - Apple Style
        numberButtons = new JButton[NUMBER_LABELS.length];
        for (int i = 0; i < NUMBER_LABELS.length; i++) {
            numberButtons[i] = new JButton(NUMBER_LABELS[i]);
            numberButtons[i].setFont(new Font("SF Pro Display", Font.PLAIN, 20));
            numberButtons[i].setPreferredSize(new Dimension(70, 70));
            numberButtons[i].setBackground(lightGray);
            numberButtons[i].setForeground(white);
            numberButtons[i].setFocusPainted(false);
            numberButtons[i].setBorder(BorderFactory.createEmptyBorder());
            // Runde Ecken werden durch Custom Button Design erreicht
        }
        
        // Operator Buttons - Apple Orange
        operatorButtons = new JButton[OPERATOR_LABELS.length];
        for (int i = 0; i < OPERATOR_LABELS.length; i++) {
            operatorButtons[i] = new JButton(OPERATOR_LABELS[i]);
            operatorButtons[i].setFont(new Font("SF Pro Display", Font.PLAIN, 20));
            operatorButtons[i].setPreferredSize(new Dimension(70, 70));
            operatorButtons[i].setBackground(orange);
            operatorButtons[i].setForeground(white);
            operatorButtons[i].setFocusPainted(false);
            operatorButtons[i].setBorder(BorderFactory.createEmptyBorder());
            // Runde Ecken werden durch Custom Button Design erreicht
        }
        
        // Special Buttons - Apple Style
        equalsButton = new JButton("=");
        equalsButton.setFont(new Font("SF Pro Display", Font.PLAIN, 20));
        equalsButton.setPreferredSize(new Dimension(70, 70));
        equalsButton.setBackground(blue);
        equalsButton.setForeground(white);
        equalsButton.setFocusPainted(false);
        equalsButton.setBorder(BorderFactory.createEmptyBorder());
        // Runde Ecken werden durch Custom Button Design erreicht
        
        clearButton = new JButton("C");
        clearButton.setFont(new Font("SF Pro Display", Font.PLAIN, 20));
        clearButton.setPreferredSize(new Dimension(70, 70));
        clearButton.setBackground(red);
        clearButton.setForeground(white);
        clearButton.setFocusPainted(false);
        clearButton.setBorder(BorderFactory.createEmptyBorder());
        // Runde Ecken werden durch Custom Button Design erreicht
        
        clearEntryButton = new JButton("CE");
        clearEntryButton.setFont(new Font("SF Pro Display", Font.PLAIN, 18));
        clearEntryButton.setPreferredSize(new Dimension(70, 70));
        clearEntryButton.setBackground(red);
        clearEntryButton.setForeground(white);
        clearEntryButton.setFocusPainted(false);
        clearEntryButton.setBorder(BorderFactory.createEmptyBorder());
        // Runde Ecken werden durch Custom Button Design erreicht
        
        backspaceButton = new JButton("⌫");
        backspaceButton.setFont(new Font("SF Pro Display", Font.PLAIN, 20));
        backspaceButton.setPreferredSize(new Dimension(70, 70));
        backspaceButton.setBackground(darkerBackground);
        backspaceButton.setForeground(white);
        backspaceButton.setFocusPainted(false);
        backspaceButton.setBorder(BorderFactory.createEmptyBorder());
        // Runde Ecken werden durch Custom Button Design erreicht
        
        decimalButton = new JButton(".");
        decimalButton.setFont(new Font("SF Pro Display", Font.PLAIN, 20));
        decimalButton.setPreferredSize(new Dimension(70, 70));
        decimalButton.setBackground(lightGray);
        decimalButton.setForeground(white);
        decimalButton.setFocusPainted(false);
        decimalButton.setBorder(BorderFactory.createEmptyBorder());
        // Runde Ecken werden durch Custom Button Design erreicht
    }
    
    /**
     * Richtet das Layout ein - Apple Style
     */
    private void setupLayout() {
        setLayout(new BorderLayout(10, 10));
        
        // Display oben
        add(displayField, BorderLayout.NORTH);
        
        // Button-Panel in der Mitte - Apple Style
        JPanel buttonPanel = new JPanel(new GridLayout(5, 4, 15, 15));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        buttonPanel.setBackground(new Color(28, 28, 30)); // Dunkler Hintergrund
        
        // Zeile 1: C, CE, ⌫, ÷
        buttonPanel.add(clearButton);
        buttonPanel.add(clearEntryButton);
        buttonPanel.add(backspaceButton);
        buttonPanel.add(operatorButtons[0]); // ÷
        
        // Zeile 2: 7, 8, 9, ×
        buttonPanel.add(numberButtons[0]); // 7
        buttonPanel.add(numberButtons[1]); // 8
        buttonPanel.add(numberButtons[2]); // 9
        buttonPanel.add(operatorButtons[1]); // ×
        
        // Zeile 3: 4, 5, 6, -
        buttonPanel.add(numberButtons[3]); // 4
        buttonPanel.add(numberButtons[4]); // 5
        buttonPanel.add(numberButtons[5]); // 6
        buttonPanel.add(operatorButtons[2]); // -
        
        // Zeile 4: 1, 2, 3, +
        buttonPanel.add(numberButtons[6]); // 1
        buttonPanel.add(numberButtons[7]); // 2
        buttonPanel.add(numberButtons[8]); // 3
        buttonPanel.add(operatorButtons[3]); // +
        
        // Zeile 5: 0 (spannt 2 Spalten), ., =
        buttonPanel.add(numberButtons[9]); // 0
        buttonPanel.add(decimalButton);
        buttonPanel.add(equalsButton);
        buttonPanel.add(new JLabel("")); // Leerer Platz
        
        add(buttonPanel, BorderLayout.CENTER);
    }
    
    /**
     * Richtet Event-Handler ein mit Apple-Style Hover-Effekten
     */
    private void setupEventHandlers() {
        // Number Buttons
        for (JButton button : numberButtons) {
            button.addActionListener(this);
            addHoverEffect(button, new Color(99, 99, 102), new Color(120, 120, 123));
        }
        
        // Operator Buttons
        for (JButton button : operatorButtons) {
            button.addActionListener(this);
            addHoverEffect(button, new Color(255, 149, 0), new Color(255, 165, 0));
        }
        
        // Special Buttons
        equalsButton.addActionListener(this);
        addHoverEffect(equalsButton, new Color(0, 122, 255), new Color(0, 140, 255));
        
        clearButton.addActionListener(this);
        addHoverEffect(clearButton, new Color(255, 59, 48), new Color(255, 80, 70));
        
        clearEntryButton.addActionListener(this);
        addHoverEffect(clearEntryButton, new Color(255, 59, 48), new Color(255, 80, 70));
        
        backspaceButton.addActionListener(this);
        addHoverEffect(backspaceButton, new Color(22, 22, 24), new Color(40, 40, 42));
        
        decimalButton.addActionListener(this);
        addHoverEffect(decimalButton, new Color(99, 99, 102), new Color(120, 120, 123));
    }
    
    /**
     * Fügt Hover-Effekte zu Buttons hinzu
     */
    private void addHoverEffect(JButton button, Color normalColor, Color hoverColor) {
        button.setBackground(normalColor);
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(hoverColor);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(normalColor);
            }
        });
    }
    
    /**
     * Behandelt alle Button-Events
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        JButton source = (JButton) e.getSource();
        String command = source.getText();
        
        // Prüfe ob es eine Ziffer ist
        if (isNumber(command)) {
            handleNumberInput(command);
        }
        // Prüfe ob es ein Operator ist
        else if (isOperator(command)) {
            handleOperatorInput(command);
        }
        // Spezielle Buttons
        else {
            switch (command) {
                case "=":
                    handleEquals();
                    break;
                case "C":
                    handleClear();
                    break;
                case "CE":
                    handleClearEntry();
                    break;
                case "⌫":
                    handleBackspace();
                    break;
                case ".":
                    handleDecimal();
                    break;
            }
        }
    }
    
    /**
     * Behandelt Ziffern-Eingabe
     */
    private void handleNumberInput(String number) {
        if (waitingForNewNumber) {
            currentNumber = number;
            waitingForNewNumber = false;
        } else {
            if (currentNumber.equals("0")) {
                currentNumber = number;
            } else {
                currentNumber += number;
            }
        }
        updateDisplay();
        System.out.println("Zahl eingegeben: " + number);
    }
    
    /**
     * Behandelt Operator-Eingabe
     */
    private void handleOperatorInput(String operator) {
        if (!operation.isEmpty() && !waitingForNewNumber) {
            calculate();
        }
        
        previousNumber = currentNumber;
        operation = operator;
        waitingForNewNumber = true;
        System.out.println("Operator gewählt: " + operator);
    }
    
    /**
     * Behandelt Gleichheits-Button
     */
    private void handleEquals() {
        if (!operation.isEmpty() && !waitingForNewNumber) {
            calculate();
            operation = "";
            waitingForNewNumber = true;
        }
        System.out.println("Berechnung ausgeführt");
    }
    
    /**
     * Behandelt Clear-Button
     */
    private void handleClear() {
        currentNumber = "";
        previousNumber = "";
        operation = "";
        waitingForNewNumber = false;
        displayField.setText("0");
        System.out.println("Rechner zurückgesetzt");
    }
    
    /**
     * Behandelt Clear-Entry-Button
     */
    private void handleClearEntry() {
        currentNumber = "";
        displayField.setText("0");
        System.out.println("Aktuelle Eingabe gelöscht");
    }
    
    /**
     * Behandelt Backspace-Button
     */
    private void handleBackspace() {
        if (!currentNumber.isEmpty()) {
            currentNumber = currentNumber.substring(0, currentNumber.length() - 1);
            if (currentNumber.isEmpty()) {
                currentNumber = "0";
            }
            updateDisplay();
        }
        System.out.println("Letzte Ziffer gelöscht");
    }
    
    /**
     * Behandelt Dezimalpunkt-Button
     */
    private void handleDecimal() {
        if (waitingForNewNumber) {
            currentNumber = "0.";
            waitingForNewNumber = false;
        } else if (!currentNumber.contains(".")) {
            currentNumber += ".";
        }
        updateDisplay();
        System.out.println("Dezimalpunkt hinzugefügt");
    }
    
    /**
     * Führt die Berechnung durch
     */
    private void calculate() {
        if (previousNumber.isEmpty() || currentNumber.isEmpty() || operation.isEmpty()) {
            return;
        }
        
        try {
            double prev = Double.parseDouble(previousNumber);
            double current = Double.parseDouble(currentNumber);
            double result = 0;
            
            switch (operation) {
                case "+":
                    result = prev + current;
                    break;
                case "-":
                    result = prev - current;
                    break;
                case "×":
                    result = prev * current;
                    break;
                case "÷":
                    if (current != 0) {
                        result = prev / current;
                    } else {
                        displayField.setText("Error");
                        return;
                    }
                    break;
            }
            
            // Ergebnis formatieren
            if (result == (long) result) {
                currentNumber = String.valueOf((long) result);
            } else {
                currentNumber = String.valueOf(result);
            }
            
            updateDisplay();
            
        } catch (NumberFormatException e) {
            displayField.setText("Error");
            System.err.println("Fehler bei der Berechnung: " + e.getMessage());
        }
    }
    
    /**
     * Aktualisiert das Display
     */
    private void updateDisplay() {
        if (currentNumber.isEmpty()) {
            displayField.setText("0");
        } else {
            displayField.setText(currentNumber);
        }
    }
    
    /**
     * Prüft ob ein String eine Ziffer ist
     */
    private boolean isNumber(String str) {
        return str.matches("[0-9]");
    }
    
    /**
     * Prüft ob ein String ein Operator ist
     */
    private boolean isOperator(String str) {
        return str.equals("+") || str.equals("-") || str.equals("×") || str.equals("÷");
    }
    
    /**
     * Main-Methode zum Starten der Anwendung
     */
    public static void main(String[] args) {
        // Swing Event Dispatch Thread verwenden
        SwingUtilities.invokeLater(() -> {
            new SimpleCalculator().setVisible(true);
            System.out.println("Einfacher Taschenrechner gestartet!");
        });
    }
}
