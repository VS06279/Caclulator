import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class Calculator {
    //Creates  a window for the calculator
    int boardWidth = 360;
    int boardHeight = 540;

    //Sets the color background for the calculator
    Color customLightGray = new Color(212, 212, 210);
    Color customDarkGray = new Color(80, 80, 80);
    Color customBlack = new Color( 28, 28, 28);
    Color customOrange = new Color(255, 149, 0);

    //This is for our button balues
    String[] buttonValues = {
            "AC", "+/-", "%", "÷",
            "7", "8", "9", "×",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "0", ".", "√", "="
    };
    //for the operators and equal symbol
    String[] rightSymbols = {"÷", "×", "-", "+", "="};
    String[] topSymbols = {"AC", "+/-", "%"};

    //Names the Window that we created
    JFrame frame = new JFrame("Calculator");
    JLabel displayLabel = new JLabel();
    JPanel displayPanel = new JPanel();
    JPanel buttonsPanel = new JPanel();

    //A+b, A-B, A*B, A/B
    // This is all int he function "Clear all"
    String A = "0"; //saves first number to this
    String operator = null; //saves the operator to null so it resets to the default state
    String B = null;

    Calculator()
    {
        //set to true so that  we can see the window
        // frame.setVisible(true); Cpommented out and moved to after the });
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null); //going to center the window
        frame.setResizable(false); //Set to false so that user can't change the width and height of the window
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //When the user clicks x button ont he window, the progrma will be terminated
        frame.setLayout(new BorderLayout()); //You can place components north south east or west within the window.

        displayLabel.setBackground(customBlack); //Background color
        displayLabel.setForeground(Color.white); //Text color
        displayLabel.setFont(new Font("Arial", Font.PLAIN,80));  //Sets font size
        displayLabel.setHorizontalAlignment(JLabel.RIGHT); //Displays the text to the right
        displayLabel.setText("0"); //sets default text
        displayLabel.setOpaque(true);

        displayPanel.setLayout(new BorderLayout());
        displayPanel.add(displayLabel); //putting text label inside the panel
        frame.add(displayPanel, BorderLayout.NORTH); //Puts the panel in our window
        // The BorderLayout.NORTH makes it so it stays on the top 1/5 of the window

        buttonsPanel.setLayout(new GridLayout(5, 4)); // 5 rows in 4 columns
        buttonsPanel.setBackground(customBlack);
        frame.add(buttonsPanel);

        for ( int i =0; i < buttonValues.length; i++)
        {
            JButton button = new JButton();
            String buttonValue = buttonValues[i];
            button.setFont(new Font("Arial", Font.PLAIN, 30));  //Set properties for the buttons
            button.setText(buttonValue);
            button.setFocusable(false); //removes the rectangle around the text on the calculator when you click on any of the "buttons"
            button.setBorder(new LineBorder(customBlack));
            if(Arrays.asList(topSymbols).contains(buttonValue))
            {
                button.setBackground(customLightGray);
                button.setForeground(customBlack);
            }
            else if (Arrays.asList(rightSymbols).contains(buttonValue))
            {
                button.setBackground(customOrange); //makes the 4th column (rightSymbols) text color orange
                button.setForeground(Color.white); //makes text color white
            }
            else
            {
                button.setBackground(customDarkGray);
                button.setForeground(Color.white);
            }
            buttonsPanel.add(button);

            button.addActionListener(new ActionListener()
            {
                // actionPerformed refers to a mouse click and e refers to the action
                public void actionPerformed(ActionEvent e)
                {
                    JButton button = (JButton) e.getSource(); //e is the action event and source is where that event comes from
                    String buttonValue = button.getText();
                    if (Arrays.asList(rightSymbols).contains(buttonValue))
                    {
                        if(buttonValue == "=")
                        {
                            if (A != null)
                            {
                                B = displayLabel.getText();
                                double numA = Double.parseDouble(A);
                                double numB = Double.parseDouble(B);

                                if (operator == "+")
                                {
                                    displayLabel.setText(removeZeroDecimal(numA+numB));
                                }
                                else if (operator == "-")
                                {
                                    displayLabel.setText(removeZeroDecimal(numA-numB));
                                }
                                else if (operator == "×")
                                {
                                    displayLabel.setText(removeZeroDecimal(numA*numB));
                                }
                                else if (operator == "÷")
                                {
                                    displayLabel.setText(removeZeroDecimal(numA/numB));
                                }
                                clearAll();
                            }
                        }
                        else if ("+-×÷".contains(buttonValue)) //Make sure to use the actual buttonvalue for the multiplciation symbol and not the letter x because it will nto work that way
                        {
                            if (operator == null)
                            {
                                A = displayLabel.getText();
                                displayLabel.setText("0");
                                B = "0";
                            }
                            operator = buttonValue;
                        }
                    }
                    else if (Arrays.asList(topSymbols).contains(buttonValue))
                    {
                        if (buttonValue == "AC")
                        {
                            clearAll();
                            displayLabel.setText("0");

                        }
                        else if (buttonValue == "+/-")
                        {
                            double numDisplay = Double.parseDouble(displayLabel.getText()); //gets text and converts it to a double
                            numDisplay *= -1; //numDisplay = numDisplay * -1
                            displayLabel.setText(removeZeroDecimal(numDisplay));
                        }
                        else if (buttonValue == "%")
                        {
                            double numDisplay = Double.parseDouble(displayLabel.getText()); //gets text and converts it to a double
                            numDisplay /= 100;
                            displayLabel.setText(removeZeroDecimal(numDisplay));
                        }
                    }
                    else
                    { //digits or.
                        if (buttonValue == ".")
                        {
                            if(!displayLabel.getText().contains(buttonValue))
                            {
                                displayLabel.setText(displayLabel.getText() + buttonValue);

                            }
                        }
                        else if ("0123456789".contains(buttonValue))
                        {
                            if (displayLabel.getText() == "0")
                            {
                                displayLabel.setText(buttonValue);
                            }
                            else
                            {
                                displayLabel.setText(displayLabel.getText() + buttonValue);
                            }
                        }
                    }
                }
            });
            frame.setVisible(true); //Added here because normally you want to set the frame to be visible AFTER you've add all the components

        }
    }

    void clearAll()
    {
        A = "0";
        operator = null;
        B = null;
    }

    String removeZeroDecimal(double numDisplay)
    {
        if (numDisplay % 1 == 0)
        {
            return Integer.toString((int) numDisplay);
        }
        return Double.toString(numDisplay);
    }
}
