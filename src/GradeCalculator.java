import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GradeCalculator {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Grade Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 150);
        frame.setLayout(new FlowLayout());

        JTextField midText = new JTextField(5);
        JTextField finalText = new JTextField(5);
        JTextField hwText = new JTextField(5);

        JButton gradeButton = new JButton("Grade");

        JLabel resultLabel = new JLabel(" ");
        resultLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        resultLabel.setPreferredSize(new Dimension(40, 25));
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);

        gradeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double mid = Double.parseDouble(midText.getText());
                    double fin = Double.parseDouble(finalText.getText());
                    double hw = Double.parseDouble(hwText.getText());
                    double total = mid + fin + hw;

                    String grade;
                    if (total >= 80) grade = "A";
                    else if (total >= 70) grade = "B";
                    else if (total >= 60) grade = "C";
                    else if (total >= 50) grade = "D";
                    else grade = "F";

                    resultLabel.setText(grade);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please fill in all fields with numbers.");
                }
            }
        });

        frame.add(midText);
        frame.add(finalText);
        frame.add(hwText);
        frame.add(gradeButton);
        frame.add(resultLabel);

        frame.setVisible(true);
    }
}