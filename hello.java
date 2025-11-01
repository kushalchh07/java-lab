import javax.swing.*;
public class MainJavaApplet {
public static void main(String[] args) {
JFrame frame = new JFrame("My Information");
frame.setSize(400, 200);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.setLayout(null);
JLabel nameLabel = new JLabel("Name: Bishal Timilsina");
JLabel collegeLabel = new JLabel("College: Prithvi Narayan Campus");
nameLabel.setBounds(50, 50, 300, 20);
collegeLabel.setBounds(50, 80, 300, 20);
frame.add(nameLabel);
frame.add(collegeLabel);
frame.setVisible(true);
}
}
