import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class InlineGreetingApp1 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Greeting Program");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(550, 120);
        frame.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 25));

        JLabel label = new JLabel("Enter Name:");
        JTextField textField = new JTextField(12);
        JButton sendButton = new JButton("Send");

        JLabel resultLabel = new JLabel("");

        sendButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = textField.getText().trim();
                if (!name.isEmpty()) {
                    resultLabel.setText("Hello " + name);
                } else {
                    resultLabel.setText("");
                }
            }
        });

        frame.add(label);
        frame.add(textField);
        frame.add(sendButton);
        frame.add(resultLabel);

        frame.setVisible(true);
    }
}
