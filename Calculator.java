import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.LineBorder;   

public class Calculator {
    int boardWidth = 360;
    int boardHeight = 540;

    Color customHotPink = new Color (255, 105, 180); 
    Color customPastelPink = new Color (248, 200, 220);
    Color customLavender = new Color (230, 230, 250);
    Color customOrchid = new Color (218, 112, 214);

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

    Calculator() {
        //frame.setVisible(true);
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        displayLabel.setBackground(customHotPink);
        displayLabel.setForeground(customPastelPink);
        displayLabel.setFont(new Font("Arial", Font.PLAIN,80));
        displayLabel.setHorizontalAlignment(JLabel.RIGHT);
        displayLabel.setText("0");
        displayLabel.setOpaque(true);

        displayPanel.setLayout(new BorderLayout());
        displayPanel.add(displayLabel);
        frame.add(displayPanel, BorderLayout.NORTH);

        buttonsPanel.setLayout(new GridLayout(5, 4));
        buttonsPanel.setBackground(customHotPink);
        frame.add(buttonsPanel);

        for (int i = 0; i < buttonValues.length; i++) {
            JButton button = new JButton();
            String buttonValue = buttonValues[i];
            button.setFont(new Font("Arial", Font.PLAIN, 30));
            button.setFocusable(false);
            button.setText(buttonValue);
            button.setBorder(new LineBorder(Color.WHITE));
            buttonsPanel.add(button);
            if (Arrays.asList(topSymbols).contains(buttonValue)) {
                button.setBackground(new Color(236, 196, 255));
                button.setForeground(new Color(88,24,69));
            }
            else if (Arrays.asList(rightSymbols).contains(buttonValue)) {
                button.setBackground(customOrchid);
                button.setForeground(Color.WHITE);

            }

            else {
                button.setBackground(customPastelPink);
                button.setForeground(new Color(88,24,69));
            }
 
            button.addActionListener( new ActionListener() {
                  public void actionPerformed(ActionEvent e) {
                    JButton button = (JButton) e.getSource();
                    String buttonValue = button.getText();
                    if (Arrays.asList(rightSymbols).contains(buttonValue)) {
                        if (buttonValue.equals("=")) {
                            if (A != null) {
                                B = displayLabel.getText();
                                double numA = Double.parseDouble(A);
                                double numB = Double.parseDouble(B);

                                if (operator == "+") {
                                    displayLabel.setText(removeZeroDecimal(numA+numB));
                                }
                                else if (operator == "-") {
                                    displayLabel.setText(removeZeroDecimal(numA-numB));
                                }
                                else if (operator == "×") {
                                    displayLabel.setText(removeZeroDecimal(numA*numB));
                                }
                                else if (operator == "÷") {
                                    displayLabel.setText(removeZeroDecimal(numA/numB));
                                }
                                clearAll();
                            }
                        }
                        else if ("+-×÷".contains(buttonValue)) {
                            if(operator == null) {
                            A = displayLabel.getText();
                            displayLabel.setText("0");
                            B = "0";
                            }
                            operator = buttonValue;
                        }
 
                    }

                        else if (Arrays.asList(topSymbols).contains(buttonValue)) {
                            if (buttonValue == "AC") {
                                clearAll();
                                displayLabel.setText("0");

                            }
                            else if (buttonValue == "+/-") {
                                double numDisplay = Double.parseDouble(displayLabel.getText());
                                numDisplay *= -1;
                                displayLabel.setText(removeZeroDecimal(numDisplay));

                            }
                            else if (buttonValue == "%") {
                                double numDisplay = Double.parseDouble(displayLabel.getText());
                                numDisplay /= 100;
                                displayLabel.setText(removeZeroDecimal(numDisplay));

                            }

                           }

                           else {
                            if (buttonValue == ".") {
                                if (!displayLabel.getText().contains(buttonValue)) {
                                    displayLabel.setText(displayLabel.getText() + buttonValue);
                                }
                            }
                              else if("0123456789".contains(buttonValue)) {
                                    if (displayLabel.getText() == "0") {
                                        displayLabel.setText(buttonValue);
                                    }
                                    else {
                                        displayLabel.setText(displayLabel.getText() + buttonValue);
                                   }
                              }
                        }
                  }               
        });
        frame.setVisible(true);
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
}