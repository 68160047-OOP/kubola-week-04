import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class MathQuizApp {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Easy Math Quiz");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(450, 150);
        frame.setLayout(new FlowLayout());

        Random random = new Random();
        int num1 = random.nextInt(20);
        int num2 = random.nextInt(20);

        JLabel label1 = new JLabel(String.valueOf(num1));
        JLabel plusLabel = new JLabel("+");
        JLabel label2 = new JLabel(String.valueOf(num2));
        JLabel equalLabel = new JLabel("=");

        JTextField answerField = new JTextField(5);

        JButton checkButton = new JButton("Check");

        JLabel resultLabel = new JLabel(" ");
        resultLabel.setPreferredSize(new Dimension(80, 25));

        checkButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int userAnswer = Integer.parseInt(answerField.getText());
                    int correctAnswer = num1 + num2;

                    if (userAnswer == correctAnswer) {
                        resultLabel.setText("Correct! ✔");
                        resultLabel.setForeground(new Color(0, 128, 0));
                    } else {
                        resultLabel.setText("Wrong! ✘");
                        resultLabel.setForeground(Color.RED);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter a number.");
                }
            }
        });

        frame.add(label1);
        frame.add(plusLabel);
        frame.add(label2);
        frame.add(equalLabel);
        frame.add(answerField);
        frame.add(checkButton);
        frame.add(resultLabel);

        frame.setVisible(true);
    }
}
