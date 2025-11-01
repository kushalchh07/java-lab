import javax.swing.*; 
import java.awt.event.*; 
public class MainMenuBar { 
public static void main(String[] args) { 
JFrame frame = new JFrame("Menu Example"); 
JMenuBar menuBar = new JMenuBar(); 
JMenu fileMenu = new JMenu("File"); 
JMenu editMenu = new JMenu("Edit"); 
JMenu helpMenu = new JMenu("Help"); 
JMenuItem openItem = new JMenuItem("Open"); 
JMenuItem saveItem = new JMenuItem("Save"); 
JMenuItem exitItem = new JMenuItem("Exit"); 
fileMenu.add(openItem); 
fileMenu.add(saveItem); 
fileMenu.addSeparator();  
fileMenu.add(exitItem); 
menuBar.add(fileMenu); 
menuBar.add(editMenu); 
menuBar.add(helpMenu); 
// Set menu bar to frame 
frame.setJMenuBar(menuBar); 
// Add event handler for Exit 
exitItem.addActionListener(e -> System.exit(0)); 
frame.setSize(400, 300); 
frame.setVisible(true); 
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
} 
} 
