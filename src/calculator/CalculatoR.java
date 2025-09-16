package calculator;

import java.awt.*;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class CalculatoR {
    int boardWidth = 360;
    int boardHeight = 540;

    Color colorgray = new Color(51, 51, 51);
    Color colorgreen = new Color(0, 153, 0);
    Color darkgreen = new Color(0, 102, 0);
    Color black = new Color(0, 0, 0);

    String[] buttonValues = {
        "AC", "+/-", "%", "÷",
        "7", "8", "9", "×",
        "4", "5", "6", "-",
        "1", "2", "3", "+",
        "0", ".", "√", "="
    };

    String[] rightSymbols = {"÷", "×", "-", "+", "="};
    String[] topSymbols = {"AC", "+/-", "%"};

    JFrame frame = new JFrame("Calculator");
    JLabel displayLabel = new JLabel();
    JPanel displayPanel = new JPanel();
    JPanel buttonsPanel = new JPanel();

    String A = "0";
    String operator = null;
    String B = null;

    public CalculatoR() {
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        displayLabel.setBackground(black);
        displayLabel.setForeground(Color.white);
        displayLabel.setFont(new Font("Arial", Font.PLAIN, 60));
        displayLabel.setHorizontalAlignment(JLabel.RIGHT);
        displayLabel.setText("0");
        displayLabel.setOpaque(true);

        displayPanel.setLayout(new BorderLayout());
        displayPanel.add(displayLabel);
        frame.add(displayPanel, BorderLayout.NORTH);

        buttonsPanel.setLayout(new GridLayout(5, 4));
        buttonsPanel.setBackground(black);
        frame.add(buttonsPanel);

        for (String buttonValue : buttonValues) {
            JButton button = new JButton(buttonValue);
            button.setFont(new Font("Arial", Font.PLAIN, 30));
            button.setFocusable(false);
            button.setBorder(new LineBorder(black));

            if (Arrays.asList(topSymbols).contains(buttonValue)) {
                button.setBackground(colorgreen);
                button.setForeground(Color.white);
            } else if (Arrays.asList(rightSymbols).contains(buttonValue)) {
                button.setBackground(darkgreen);
                button.setForeground(Color.white);
            } else {
                button.setBackground(colorgray);
                button.setForeground(Color.white);
            }

           
            button.addActionListener(e -> handleButtonClick(buttonValue));
            buttonsPanel.add(button);
        }

        frame.setVisible(true);
    }

    private void handleButtonClick(String buttonValue) {
        if (Arrays.asList(rightSymbols).contains(buttonValue)) {
            if (buttonValue.equals("=")) {
                if (A != null) {
                    B = displayLabel.getText();
                    double numA = Double.parseDouble(A);
                    double numB = Double.parseDouble(B);

                    switch (operator) {
                        case "+" -> displayLabel.setText(removeZeroDecimal(numA + numB));
                        case "-" -> displayLabel.setText(removeZeroDecimal(numA - numB));
                        case "×" -> displayLabel.setText(removeZeroDecimal(numA * numB));
                        case "÷" -> {
                            if (numB != 0) {
                                displayLabel.setText(removeZeroDecimal(numA / numB));
                            } else {
                                displayLabel.setText("Error");
                            }
                        }
                    }
                    clearAll();
                }
            } else { 
                if (operator == null) {
                    A = displayLabel.getText();
                    displayLabel.setText("0");
                    B = "0";
                }
                operator = buttonValue;
            }
        } else if (Arrays.asList(topSymbols).contains(buttonValue)) {
            if (buttonValue.equals("AC")) {
                clearAll();
                displayLabel.setText("0");
            } else if (buttonValue.equals("+/-")) {
                double numDisplay = Double.parseDouble(displayLabel.getText());
                numDisplay *= -1;
                displayLabel.setText(removeZeroDecimal(numDisplay));
            } else if (buttonValue.equals("%")) {
                double numDisplay = Double.parseDouble(displayLabel.getText());
                numDisplay /= 100;
                displayLabel.setText(removeZeroDecimal(numDisplay));
            }
        } else {
            if (buttonValue.equals(".")) {
                if (!displayLabel.getText().contains(".")) {
                    displayLabel.setText(displayLabel.getText() + ".");
                }
            } else if ("0123456789".contains(buttonValue)) {
                if (displayLabel.getText().equals("0")) {
                    displayLabel.setText(buttonValue);
                } else {
                    displayLabel.setText(displayLabel.getText() + buttonValue);
                }
            }
        }
    }

    void clearAll() {
        A = "0";
        operator = null;
        B = null;
    }

    String removeZeroDecimal(double numDisplay) {
        if (numDisplay % 1 == 0) {
            return Integer.toString((int) numDisplay);
        }
        return Double.toString(numDisplay);
    }

    public static void main(String[] args) {
        new CalculatoR();
    }
}
