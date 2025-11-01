import java.awt.*;
import java.awt.event.*;

public class SimpleAWTExample extends Frame implements ActionListener {
    Label label;
    Button button;

    // Constructor
    SimpleAWTExample() {
        // Set window title
        setTitle("AWT Example");

        // Create a label
        label = new Label("Hello, Pranita!");
        label.setBounds(100, 80, 120, 30);

        // Create a button
        button = new Button("Click Me");
        button.setBounds(100, 150, 80, 30);

        // Add action listener to button
        button.addActionListener(this);

        // Add components to frame
        add(label);
        add(button);

        // Frame settings
        setSize(300, 250);
        setLayout(null); // Using no layout manager
        setVisible(true);

        // Handle window closing
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
    }

    // Handle button click
    public void actionPerformed(ActionEvent e) {
        label.setText("Button Clicked!");
    }

    // Main method
    public static void main(String[] args) {
        new SimpleAWTExample();
    }
}
