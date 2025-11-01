import javax.swing.*; 
import java.awt.*; 
public class CalculatorGuiiiiii { 
public static void main(String[] args) { 
JFrame frame = new JFrame("Simple Calculator"); 
frame.setSize(400, 400); 
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
frame.setLayout(new GridLayout(4, 4, 10, 10)); // 10px gaps between buttons 
String[] buttons = { 
"7", "8", "9", "+", 
"4", "5", "6", "-", 
"1", "2", "3", "*", 
"0", "=", "/", "C" 
}; 
for (String text : buttons) { 
JButton button = new JButton(text); 
button.setFont(new Font("Arial", Font.BOLD, 20)); // bigger font 
button.setFocusPainted(false); // remove focus border 
frame.add(button); 
} 
frame.getContentPane().setBackground(Color.LIGHT_GRAY); // background color 
frame.setVisible(true); 
} 
} 
