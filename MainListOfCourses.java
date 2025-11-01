import javax.swing.*; 
import java.awt.*; 
public class MainListOfCourses { 
public static void main(String[] args) { 
JFrame frame = new JFrame("Course Selection"); 
frame.setSize(400, 200); 
frame.setLayout(null); 
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
JLabel label = new JLabel("Select a course:"); 
label.setBounds(50, 50, 150, 25); 
String[] courses = {"Computer Science", "Information Technology", "Software Engineering"}; 
JComboBox<String> comboBox = new JComboBox<>(courses); 
comboBox.setBounds(200, 50, 150, 25); 
JLabel output = new JLabel(); 
output.setBounds(50, 100, 300, 25); 
output.setFont(new Font("Arial", Font.BOLD, 14)); 
comboBox.addActionListener(e -> output.setText("Selected: " + comboBox.getSelectedItem())); 
frame.add(label); 
frame.add(comboBox); 
frame.add(output); 
frame.setVisible(true); 
} 
} 
