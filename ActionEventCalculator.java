import javax.swing.*;
import java.awt.event.*;

public class ActionEventCalculator implements ActionListener {
    JFrame frame;
    JTextField text1, text2, resultField;
    JButton addButton, subButton, mulButton, divButton;

    ActionEventCalculator() {
        frame = new JFrame("Simple Calculator");
        frame.setSize(400, 250);
        frame.setLayout(null);

        JLabel label1 = new JLabel("Number 1:");
        label1.setBounds(50, 20, 100, 20);
        frame.add(label1);

        JLabel label2 = new JLabel("Number 2:");
        label2.setBounds(50, 60, 100, 20);
        frame.add(label2);

        JLabel label3 = new JLabel("Result:");
        label3.setBounds(50, 100, 100, 20);
        frame.add(label3);

        text1 = new JTextField();
        text1.setBounds(150, 20, 150, 20);
        frame.add(text1);

        text2 = new JTextField();
        text2.setBounds(150, 60, 150, 20);
        frame.add(text2);

        resultField = new JTextField();
        resultField.setBounds(150, 100, 150, 20);
        resultField.setEditable(false);
        frame.add(resultField);

        addButton = new JButton("+");
        addButton.setBounds(50, 150, 50, 30);
        addButton.addActionListener(this);
        frame.add(addButton);

        subButton = new JButton("-");
        subButton.setBounds(110, 150, 50, 30);
        subButton.addActionListener(this);
        frame.add(subButton);

        mulButton = new JButton("*");
        mulButton.setBounds(170, 150, 50, 30);
        mulButton.addActionListener(this);
        frame.add(mulButton);

        divButton = new JButton("/");
        divButton.setBounds(230, 150, 50, 30);
        divButton.addActionListener(this);
        frame.add(divButton);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        double num1 = Double.parseDouble(text1.getText());
        double num2 = Double.parseDouble(text2.getText());
        double result = 0;

        if (e.getSource() == addButton) {
            result = num1 + num2;
        } else if (e.getSource() == subButton) {
            result = num1 - num2;
        } else if (e.getSource() == mulButton) {
            result = num1 * num2;
        } else if (e.getSource() == divButton) {
            result = num1 / num2;
        }

        resultField.setText(String.valueOf(result));
    }

    public static void main(String[] args) {
        new ActionEventCalculator();
    }
}
