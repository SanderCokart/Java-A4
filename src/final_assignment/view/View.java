package final_assignment.view;

import javax.swing.*;
import com.formdev.flatlaf.FlatDarkLaf;
import java.awt.*;
import java.awt.event.*;

public class View{
    //COMPONENTS START
    private JTextField textField;
    private JPanel calculatorPanel;
    private JButton cButton;
    private JButton caButton;
    private JButton keypad0;
    private JButton keypad1;
    private JButton keypad2;
    private JButton keypad3;
    private JButton keypad4;
    private JButton keypad5;
    private JButton keypad6;
    private JButton keypad7;
    private JButton keypad8;
    private JButton keypad9;
    private JButton keypadDot;
    private JButton keypadEquals;
    private JButton keypadPlus;
    private JButton keypadMinus;
    private JButton keypadMultiply;
    private JButton keypadDivide;
    private JButton backspaceButton;
    private JButton factorialButton;
    private JButton squaredButton;
    private JCheckBox darkModeCheckBox;
    private JToolBar toolBar;
    private JButton squareRootButton;
    private JButton[] keyNumberpadArray;
    private JButton[] keyOperatorpadArray;
    private JButton[] otherButtonsArray;
    private boolean darkMode = true;
    //COMPONENTS END

    public View(){
        try {
            UIManager.setLookAndFeel(new FlatDarkLaf());
        } catch (UnsupportedLookAndFeelException ignored) {
        }
        $$$setupUI$$$();
        createFrame("final_assignment");
        filterTextField();
        initNumberKeypadArray();
        initOperatorKeypadArray();
        initOtherButtonsArray();
        initColors();
        removeFocus();
        setupDarkModeCheckBoxActionListener();
    }//constructor

    private void setupDarkModeCheckBoxActionListener() {
        darkModeCheckBox.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseReleased(MouseEvent e) {
                if (!darkModeCheckBox.isSelected()){
                    darkMode = false;
                    textField.setBackground(Color.gray);
                    textField.setForeground(Color.black);
                    calculatorPanel.setBackground(Color.gray);
                    toolBar.setBackground(Color.gray);
                    for (int i = 0; i < keyNumberpadArray.length; i++) {
                        if (keyNumberpadArray[i].getText().equals(".")){
                            keypadDot.setBackground(Color.lightGray);
                            keypadDot.setForeground(Color.black);
                        } else {
                            keyNumberpadArray[i].setBackground(Color.white);
                            keyNumberpadArray[i].setForeground(Color.black);
                        }
                    }

                    for (int i = 0; i < keyOperatorpadArray.length; i++) {
                        keyOperatorpadArray[i].setBackground(Color.lightGray);
                        keyOperatorpadArray[i].setForeground(Color.black);
                    }

                    for (int i = 0; i < otherButtonsArray.length; i++) {
                        otherButtonsArray[i].setBackground(Color.lightGray);
                        otherButtonsArray[i].setForeground(Color.black);
                    }

                } else {
                    darkMode = true;
                    textField.setBackground(new Color(31,31,31));
                    textField.setForeground(Color.white);
                    calculatorPanel.setBackground(new Color(31,31,31));
                    toolBar.setBackground(new Color(31,31,31));
                    for (int i = 0; i < keyNumberpadArray.length; i++) {
                        if (keyNumberpadArray[i].getText().equals(".")){
                            keypadDot.setBackground(new Color(19,19,19));
                            keypadDot.setForeground(Color.white);
                        } else {
                            keyNumberpadArray[i].setBackground(new Color(0,0,0));
                            keyNumberpadArray[i].setForeground(Color.white);
                        }

                    }
                    for (int i = 0; i < keyOperatorpadArray.length; i++) {
                        keyOperatorpadArray[i].setBackground(new Color(19,19,19));
                        keyOperatorpadArray[i].setForeground(Color.white);
                    }
                    for (int i = 0; i < otherButtonsArray.length; i++) {
                        otherButtonsArray[i].setBackground(new Color(19,19,19));
                        otherButtonsArray[i].setForeground(Color.white);
                    }
                }
            }
        });
    }//sets colors for hovering over buttons dependent on dark mode

    private void removeFocus() {
        for (int i = 0; i < getKeyNumberpadArray().length; i++) {
            getKeyNumberpadArray()[i].setFocusable(false);
        }
        for (int i = 0; i < getKeyOperatorpadArray().length; i++) {
            getKeyOperatorpadArray()[i].setFocusable(false);
        }
        for (int i = 0; i < otherButtonsArray.length; i++) {
            otherButtonsArray[i].setFocusable(false);
        }
    }//makes all elements except for the textField to not be focusable

    private void initColors() {
        toolBar.setBackground(new Color(31,31,31));
        toolBar.setBorder(null);
        darkModeCheckBox.setBackground(new Color(31,31,31));
        darkModeCheckBox.setForeground(Color.white);
        darkModeCheckBox.setBorder(null);
        calculatorPanel.setBackground(new Color(31,31,31));
        textField.setBackground(new Color(31,31,31));
        textField.setForeground(Color.white);
        textField.setBorder(null);
        colorizeNumberButtons();
        colorizeOperatorButtons();
        colorizeOtherButtons();
    }//sets up default colors of items otherwise unreachable

    private void colorizeOtherButtons() {
        for (JButton button : otherButtonsArray) {
            addHoverEffect(button, new Color(31, 31, 31), Color.gray, new Color(19, 19, 19), Color.lightGray);
        }
    }

    private void colorizeOperatorButtons() {
        for (JButton button : keyOperatorpadArray) {
            addHoverEffect(button, new Color(221, 0, 0), new Color(221, 0, 0), new Color(19, 19, 19), Color.lightGray);
        }
    }

    private void colorizeNumberButtons() {
        for (JButton button : keyNumberpadArray) {
            boolean isDot = button == keypadDot;
            addHoverEffect(button, new Color(31, 31, 31), Color.gray,
                    isDot ? new Color(19, 19, 19) : Color.BLACK,
                    isDot ? Color.lightGray : Color.WHITE);
        }
    }

    private void addHoverEffect(JButton button, Color enteredDark, Color enteredLight, Color exitedDark, Color exitedLight) {
        button.setBorder(null);
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(darkMode ? enteredDark : enteredLight);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(darkMode ? exitedDark : exitedLight);
            }
        });
    }
    private void initOtherButtonsArray() {
        otherButtonsArray = new JButton[6];
        otherButtonsArray[0] = backspaceButton;
        otherButtonsArray[1] = factorialButton;
        otherButtonsArray[2] = cButton;
        otherButtonsArray[3] = caButton;
        otherButtonsArray[4] = squaredButton;
        otherButtonsArray[5] = squareRootButton;
    }//initializes an array containing all operator buttons

    private void initOperatorKeypadArray() {
        keyOperatorpadArray = new JButton[5];
        keyOperatorpadArray[0] = keypadEquals;
        keyOperatorpadArray[1] = keypadPlus;
        keyOperatorpadArray[2] = keypadMinus;
        keyOperatorpadArray[3] = keypadMultiply;
        keyOperatorpadArray[4] = keypadDivide;
    }//initializes an array containing all operator buttons

    private void initNumberKeypadArray() {
        keyNumberpadArray = new JButton[11];
        keyNumberpadArray[0] = keypad0;
        keyNumberpadArray[1] = keypad1;
        keyNumberpadArray[2] = keypad2;
        keyNumberpadArray[3] = keypad3;
        keyNumberpadArray[4] = keypad4;
        keyNumberpadArray[5] = keypad5;
        keyNumberpadArray[6] = keypad6;
        keyNumberpadArray[7] = keypad7;
        keyNumberpadArray[8] = keypad8;
        keyNumberpadArray[9] = keypad9;
        keyNumberpadArray[10] = keypadDot;
    }//initializes an array containing all numbered button

    private void filterTextField() {
        textField.addKeyListener(new KeyAdapter() {

            @Override
            public void keyReleased(KeyEvent e) {
                if (!textField.getText().isEmpty()){
                    textField.setText(textField.getText().replaceAll(",","."));
                    textField.setText(textField.getText().replaceAll("[^0-9.]", ""));
                }
            }
        });
    }//removes any characters that are non-numeric from the textField

    private void createFrame(String name) {
        JFrame frame = new JFrame(name);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(calculatorPanel);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
        frame.setSize(400,500);
    }//initializes the frame

    public String getTextFieldText() {
        return textField.getText();
    }//returns textField text

    public void setTextFieldText(String input) {
        this.textField.setText(input);
    }//sets textField text

    public JTextField getTextField() {
        return textField;
    }//returns textField object

    public JButton getCaButton() {
        return caButton;
    }//returns ceButton object

    public JButton getcButton() {
        return cButton;
    }//returns cButton object

    public JButton[] getKeyNumberpadArray() {
        return keyNumberpadArray;
    }//returns array of keyNumberpadArray

    public JButton[] getKeyOperatorpadArray() {
        return keyOperatorpadArray;
    }//returns keyOperatorpadArray

    public JButton getBackspaceButton() {
        return backspaceButton;
    }//returns backspaceButton object

    public JButton getFactorialButton() {
        return factorialButton;
    }//returns factorialButton object

    public JButton getSquaredButton() {
        return squaredButton;
    }//returns squareButton object

    public JButton getSquareRootButton() {
        return squareRootButton;
    }//returns squareRootButton object

    // IntelliJ GUI Designer form instrumentation, generated from View.form
    // (bind-to-class final_assignment.view.View). Keep bindings/texts in sync with the .form:
    // root panel "calculatorPanel" (8 rows x 4 cols), toolbar "toolBar" with
    // "darkModeCheckBox" (row 0), display "textField" (row 1, colspan 4),
    // function row (row 2), C/CE/backspace/divide row (row 3), digit/operator rows 4-7.
    private void $$$setupUI$$$() {
        // Consistent dark look-and-feel defaults (no FlatLaf jar in lib/); the
        // per-button colors further below restore the View.form properties exactly.
        UIManager.put("Panel.background", new Color(31, 31, 31));
        UIManager.put("Button.background", new Color(19, 19, 19));
        UIManager.put("Button.foreground", Color.WHITE);
        UIManager.put("TextField.background", new Color(31, 31, 31));
        UIManager.put("TextField.foreground", Color.WHITE);
        UIManager.put("TextField.caretForeground", Color.WHITE);
        UIManager.put("CheckBox.background", new Color(31, 31, 31));
        UIManager.put("CheckBox.foreground", Color.WHITE);
        UIManager.put("ToolBar.background", new Color(31, 31, 31));

        calculatorPanel = new JPanel(new BorderLayout());

        toolBar = new JToolBar();
        toolBar.setFloatable(false);
        darkModeCheckBox = new JCheckBox("Dark Mode");
        darkModeCheckBox.setSelected(true);
        toolBar.add(darkModeCheckBox);
        calculatorPanel.add(toolBar, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout());
        textField = new JTextField();
        textField.setFont(new Font("Roboto", Font.BOLD, 24));
        textField.setHorizontalAlignment(JTextField.TRAILING);
        centerPanel.add(textField, BorderLayout.NORTH);

        JPanel gridPanel = new JPanel(new GridLayout(6, 4, 3, 3));
        centerPanel.add(gridPanel, BorderLayout.CENTER);
        calculatorPanel.add(centerPanel, BorderLayout.CENTER);

        factorialButton = createCalculatorButton("n!");
        squareRootButton = createCalculatorButton("\u221A");
        squaredButton = createCalculatorButton("x\u00B2");
        gridPanel.add(factorialButton);
        gridPanel.add(squareRootButton);
        gridPanel.add(squaredButton);
        gridPanel.add(new JLabel());

        caButton = createCalculatorButton("CE");
        cButton = createCalculatorButton("C");
        backspaceButton = createCalculatorButton("<");
        keypadDivide = createCalculatorButton("/");
        gridPanel.add(caButton);
        gridPanel.add(cButton);
        gridPanel.add(backspaceButton);
        gridPanel.add(keypadDivide);

        keypad7 = createCalculatorButton("7");
        keypad8 = createCalculatorButton("8");
        keypad9 = createCalculatorButton("9");
        keypadMultiply = createCalculatorButton("*");
        gridPanel.add(keypad7);
        gridPanel.add(keypad8);
        gridPanel.add(keypad9);
        gridPanel.add(keypadMultiply);

        keypad4 = createCalculatorButton("4");
        keypad5 = createCalculatorButton("5");
        keypad6 = createCalculatorButton("6");
        keypadMinus = createCalculatorButton("-");
        gridPanel.add(keypad4);
        gridPanel.add(keypad5);
        gridPanel.add(keypad6);
        gridPanel.add(keypadMinus);

        keypad1 = createCalculatorButton("1");
        keypad2 = createCalculatorButton("2");
        keypad3 = createCalculatorButton("3");
        keypadPlus = createCalculatorButton("+");
        gridPanel.add(keypad1);
        gridPanel.add(keypad2);
        gridPanel.add(keypad3);
        gridPanel.add(keypadPlus);

        keypad0 = createCalculatorButton("0");
        keypadDot = createCalculatorButton(".");
        keypadEquals = createCalculatorButton("=");
        gridPanel.add(new JLabel());
        gridPanel.add(keypad0);
        gridPanel.add(keypadDot);
        gridPanel.add(keypadEquals);

        // View.form button properties: digit/dot buttons black (form background
        // -16777216), operator/function buttons dark blue-gray (form background
        // -15527149), all with white foreground (form foreground -1). Without
        // these initial colors the buttons keep the light Metal look and the
        // hover/dark-mode listeners in initColors() start from the wrong base.
        for (JButton numberButton : new JButton[]{keypad0, keypad1, keypad2, keypad3, keypad4,
                keypad5, keypad6, keypad7, keypad8, keypad9, keypadDot}) {
            numberButton.setBackground(Color.BLACK);
        }
        for (JButton operatorButton : new JButton[]{caButton, cButton, backspaceButton,
                factorialButton, squaredButton, squareRootButton, keypadDivide,
                keypadMultiply, keypadMinus, keypadPlus, keypadEquals}) {
            operatorButton.setBackground(new Color(-15527149));
        }
    }

    private JButton createCalculatorButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Roboto", Font.BOLD, 24));
        button.setForeground(Color.WHITE);
        return button;
    }
}
