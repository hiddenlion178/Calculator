import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StylishCalculator extends JFrame implements ActionListener {
    // Text field to display numbers and results
    private JTextField display;

    // Buttons for numbers and operations
    private JButton[] numberButtons = new JButton[10];
    private JButton addButton, subButton, mulButton, divButton, clearButton, equalsButton, dotButton;

    // For calculations
    private double num1 = 0, num2 = 0, result = 0;
    private char operator;

    public StylishCalculator() {
        setTitle("Stylish Calculator");
        setSize(400, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(Color.DARK_GRAY);

        // Display setup
        display = new JTextField();
        display.setBounds(30, 40, 340, 50);
        display.setEditable(false);
        display.setBackground(Color.BLACK);
        display.setForeground(Color.WHITE);
        display.setFont(new Font("Arial", Font.BOLD, 28));
        add(display);

        // Create buttons
        addButton = createButton("+", 250, 150);
        subButton = createButton("-", 250, 220);
        mulButton = createButton("*", 250, 290);
        divButton = createButton("/", 250, 360);
        clearButton = createButton("C", 30, 360);
        equalsButton = createButton("=", 160, 360);
        dotButton = createButton(".", 90, 360);

        // Number buttons 0-9
        int x = 30, y = 150;
        for (int i = 1; i <= 9; i++) {
            numberButtons[i] = createButton(String.valueOf(i), x, y);
            x += 80;
            if (i % 3 == 0) {
                x = 30;
                y += 70;
            }
        }
        numberButtons[0] = createButton("0", 30, 430);

        setVisible(true);
    }

    // Helper to create a button with style
    private JButton createButton(String text, int x, int y) {
        JButton button = new JButton(text);
        button.setBounds(x, y, 80, 60);
        button.setFont(new Font("Arial", Font.BOLD, 24));
        button.setForeground(Color.WHITE);
        button.setBackground(Color.GRAY);
        button.addActionListener(this);
        add(button);
        return button;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        for (int i = 0; i <= 9; i++) {
            if (e.getSource() == numberButtons[i]) {
                display.setText(display.getText() + i);
                return;
            }
        }

        if (e.getSource() == dotButton) {
            if (!display.getText().contains(".")) {
                display.setText(display.getText() + ".");
            }
        }

        if (e.getSource() == addButton) {
            num1 = Double.parseDouble(display.getText());
            operator = '+';
            display.setText("");
        }
        if (e.getSource() == subButton) {
            num1 = Double.parseDouble(display.getText());
            operator = '-';
            display.setText("");
        }
        if (e.getSource() == mulButton) {
            num1 = Double.parseDouble(display.getText());
            operator = '*';
            display.setText("");
        }
        if (e.getSource() == divButton) {
            num1 = Double.parseDouble(display.getText());
            operator = '/';
            display.setText("");
        }

        if (e.getSource() == equalsButton) {
            num2 = Double.parseDouble(display.getText());
            switch (operator) {
                case '+': result = num1 + num2; break;
                case '-': result = num1 - num2; break;
                case '*': result = num1 * num2; break;
                case '/':
                    if(num2 != 0) result = num1 / num2;
                    else { display.setText("Error"); return; }
                    break;
            }
            display.setText(String.valueOf(result));
            num1 = result; // allow chaining
        }

        if (e.getSource() == clearButton) {
            display.setText("");
            num1 = num2 = result = 0;
        }
    }

    public static void main(String[] args) {
        new StylishCalculator();
    }
}
