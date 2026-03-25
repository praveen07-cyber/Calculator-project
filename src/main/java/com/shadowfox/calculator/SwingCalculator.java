package com.shadowfox.calculator;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class SwingCalculator extends JFrame implements ActionListener {

    JTextField textField;
    String operator = "";
    double num1 = 0, num2 = 0;

    public SwingCalculator() {
        setTitle("Calculator");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Text field
        textField = new JTextField();
        textField.setFont(new Font("Arial", Font.BOLD, 20));
        textField.setHorizontalAlignment(JTextField.RIGHT);
        add(textField, BorderLayout.NORTH);

        // Panel for buttons
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 4, 10, 10));

        String[] buttons = {
                "7","8","9","/",
                "4","5","6","*",
                "1","2","3","-",
                "0",".","=","+",
                "Square Root","Power","Clear","INR to USD",
                "Celsius to Fahrenheit"
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 14));
            btn.addActionListener(this);
            panel.add(btn);
        }

        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        try {
            // Numbers
            if (cmd.matches("[0-9.]")) {
                textField.setText(textField.getText() + cmd);
            }

            // Operators
            else if (cmd.matches("[+\\-*/]")) {
                if (textField.getText().isEmpty()) return;
                num1 = Double.parseDouble(textField.getText());
                operator = cmd;
                textField.setText("");
            }

            // Equals
            else if (cmd.equals("=")) {
                if (textField.getText().isEmpty()) return;
                num2 = Double.parseDouble(textField.getText());
                double result = 0;

                switch (operator) {
                    case "+": result = num1 + num2; break;
                    case "-": result = num1 - num2; break;
                    case "*": result = num1 * num2; break;
                    case "/":
                        if (num2 == 0) {
                            textField.setText("Error");
                            return;
                        }
                        result = num1 / num2;
                        break;
                    case "^":
                        result = Math.pow(num1, num2);
                        break;
                }

                textField.setText(String.valueOf(result));
            }

            // Square Root
            else if (cmd.equals("Square Root")) {
                double num = Double.parseDouble(textField.getText());
                textField.setText(String.valueOf(Math.sqrt(num)));
            }

            // Power
            else if (cmd.equals("Power")) {
                if (textField.getText().isEmpty()) return;
                num1 = Double.parseDouble(textField.getText());
                operator = "^";
                textField.setText("");
            }

            // Clear
            else if (cmd.equals("Clear")) {
                textField.setText("");
                num1 = num2 = 0;
                operator = "";
            }

            // Currency Conversion
            else if (cmd.equals("INR to USD")) {
                double inr = Double.parseDouble(textField.getText());
                double usd = inr / 83;
                textField.setText(String.valueOf(usd));
            }

            // Temperature Conversion
            else if (cmd.equals("Celsius to Fahrenheit")) {
                double c = Double.parseDouble(textField.getText());
                double f = (c * 9/5) + 32;
                textField.setText(String.valueOf(f));
            }

        } catch (Exception ex) {
            textField.setText("Error");
        }
    }

    public static void main(String[] args) {
        new SwingCalculator();
    }
}