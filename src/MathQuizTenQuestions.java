import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class MathQuizTenQuestions {
    private static int score = 0;
    private static int questionCount = 0;
    private static int num1, num2, correctAnswer;
    private static String selectedOp;
    private static final int MAX_QUESTIONS = 10;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Math Quiz Challenge (10 Questions)");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 200);
        frame.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));

        JLabel qNumberLabel = new JLabel("Question: 1/10");
        JLabel mathLabel = new JLabel("");
        mathLabel.setFont(new Font("Arial", Font.BOLD, 20));

        JTextField answerField = new JTextField(5);
        JButton checkButton = new JButton("Submit");
        JLabel scoreLabel = new JLabel("Score: 0");

        Runnable generateQuestion = () -> {
            Random random = new Random();
            num1 = random.nextInt(12) + 1;
            num2 = random.nextInt(12) + 1;
            String[] operators = {"+", "-", "*"};
            selectedOp = operators[random.nextInt(3)];

            if (selectedOp.equals("+")) {
                correctAnswer = num1 + num2;
            } else if (selectedOp.equals("-")) {
                if (num1 < num2) {
                    int temp = num1;
                    num1 = num2;
                    num2 = temp;
                }
                correctAnswer = num1 - num2;
            } else if (selectedOp.equals("*")) {
                correctAnswer = num1 * num2;
            }

            mathLabel.setText(num1 + " " + selectedOp + " " + num2 + " = ");
            qNumberLabel.setText("Question: " + (questionCount + 1) + " / " + MAX_QUESTIONS);
            answerField.setText("");
        };

        generateQuestion.run();

        checkButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int userAnswer = Integer.parseInt(answerField.getText());
                    questionCount++;

                    if (userAnswer == correctAnswer) {
                        score++;
                        scoreLabel.setText("Score: " + score);
                        JOptionPane.showMessageDialog(frame, "Correct! ✔");
                    } else {
                        JOptionPane.showMessageDialog(frame, "Wrong! The answer was " + correctAnswer);
                    }

                    if (questionCount < MAX_QUESTIONS) {
                        generateQuestion.run();
                    } else {
                        JOptionPane.showMessageDialog(frame, "Quiz Finished!\nYour Total Score: " + score + " / 10");
                        
                        score = 0;
                        questionCount = 0;
                        scoreLabel.setText("Score: 0");
                        generateQuestion.run();
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter a number.");
                }
            }
        });

        frame.add(qNumberLabel);
        frame.add(mathLabel);
        frame.add(answerField);
        frame.add(checkButton);
        frame.add(scoreLabel);

        frame.setVisible(true);
    }
}
