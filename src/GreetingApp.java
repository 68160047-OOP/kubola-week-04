import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GreetingApp {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Greeting Program");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 150);
        frame.setLayout(new FlowLayout());

        JLabel label = new JLabel("Enter Name :");
        JTextField textField = new JTextField(15);
        JButton sendButton = new JButton("Send");

        sendButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = textField.getText();
                JOptionPane.showMessageDialog(frame, "Hello " + name);
            }
        });

        frame.add(label);
        frame.add(textField);
        frame.add(sendButton);

        frame.setVisible(true);
    }
}