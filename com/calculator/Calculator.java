package com.calculator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculator extends JFrame implements ActionListener {

    private static final String FONT_NAME = "Arial";
    private final JTextField display;
    private final JPanel panel;
    private String operator;
    private double num1;
    private double result;

    private final JButton[] numberButtons = new JButton[10];
    private final JButton[] functionButtons = new JButton[9];
    private final JButton addButton;
    private final JButton subButton;
    private final JButton mulButton;
    private final JButton divButton;
    private final JButton decButton;
    private final JButton equButton;
    private final JButton delButton;
    private final JButton clrButton;
    private final JButton negButton;

    public Calculator() {
        this.setTitle("Calculator");
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setSize(420, 550);
        this.setLayout(null);

        display = new JTextField();
        display.setBounds(50, 25, 300, 50);
        display.setFont(new Font(FONT_NAME, Font.PLAIN, 35));
        display.setEditable(false);
        display.setHorizontalAlignment(SwingConstants.RIGHT);

        addButton = new JButton("+");
        subButton = new JButton("-");
        mulButton = new JButton("*");
        divButton = new JButton("/");
        decButton = new JButton(".");
        equButton = new JButton("=");
        delButton = new JButton("Del");
        clrButton = new JButton("C");
        negButton = new JButton("(-)");

        functionButtons[0] = addButton;
        functionButtons[1] = subButton;
        functionButtons[2] = mulButton;
        functionButtons[3] = divButton;
        functionButtons[4] = decButton;
        functionButtons[5] = equButton;
        functionButtons[6] = delButton;
        functionButtons[7] = clrButton;
        functionButtons[8] = negButton;

        for (int i = 0; i < 9; i++) {
            functionButtons[i].addActionListener(this);
            functionButtons[i].setFont(new Font(FONT_NAME, Font.BOLD, 20));
            functionButtons[i].setFocusable(false);
        }

        for (int i = 0; i < 10; i++) {
            numberButtons[i] = new JButton(String.valueOf(i));
            numberButtons[i].addActionListener(this);
            numberButtons[i].setFont(new Font(FONT_NAME, Font.PLAIN, 20));
            numberButtons[i].setFocusable(false);
        }

        negButton.setBounds(50, 430, 100, 50);
        delButton.setBounds(150, 430, 100, 50);
        clrButton.setBounds(250, 430, 100, 50);

        panel = new JPanel();
        panel.setBounds(50, 100, 300, 300);
        panel.setLayout(new GridLayout(4, 4, 10, 10));

        panel.add(numberButtons[1]);
        panel.add(numberButtons[2]);
        panel.add(numberButtons[3]);
        panel.add(addButton);
        panel.add(numberButtons[4]);
        panel.add(numberButtons[5]);
        panel.add(numberButtons[6]);
        panel.add(subButton);
        panel.add(numberButtons[7]);
        panel.add(numberButtons[8]);
        panel.add(numberButtons[9]);
        panel.add(mulButton);
        panel.add(decButton);
        panel.add(numberButtons[0]);
        panel.add(equButton);
        panel.add(divButton);

        this.add(panel);
        this.add(negButton);
        this.add(delButton);
        this.add(clrButton);
        this.add(display);
        this.setVisible(true);
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        for (int i = 0; i < 10; i++) {
            if (source == numberButtons[i]) {
                display.setText(display.getText().concat(String.valueOf(i)));
                return;
            }
        }

        if (source == decButton && !display.getText().contains(".")) {
            display.setText(display.getText().concat("."));
        } else if (source == clrButton) {
            display.setText("");
        } else if (source == delButton) {
            handleDelete();
        } else if (source == negButton) {
            handleNegate();
        } else if (source == equButton) {
            handleEquals();
        } else {
            handleOperator(source);
        }
    }

    private void handleOperator(Object source) {
        if (source == addButton) {
            num1 = Double.parseDouble(display.getText());
            operator = "+";
            display.setText("");
        } else if (source == subButton) {
            num1 = Double.parseDouble(display.getText());
            operator = "-";
            display.setText("");
        } else if (source == mulButton) {
            num1 = Double.parseDouble(display.getText());
            operator = "*";
            display.setText("");
        } else if (source == divButton) {
            num1 = Double.parseDouble(display.getText());
            operator = "/";
            display.setText("");
        }
    }

    private void handleEquals() {
        double num2 = Double.parseDouble(display.getText());
        switch (operator) {
            case "+":
                result = num1 + num2;
                break;
            case "-":
                result = num1 - num2;
                break;
            case "*":
                result = num1 * num2;
                break;
            case "/":
                if (num2 == 0) {
                    display.setText("Error");
                    return;
                }
                result = num1 / num2;
                break;
            default:
                break;
        }
        display.setText(String.valueOf(result));
        num1 = result;
    }

    private void handleDelete() {
        String string = display.getText();
        if (!string.isEmpty()) {
            display.setText(string.substring(0, string.length() - 1));
        }
    }

    private void handleNegate() {
        String currentText = display.getText();
        if (!currentText.isEmpty()) {
            double temp = Double.parseDouble(currentText);
            temp *= -1;
            display.setText(String.valueOf(temp));
        }
    }
}
