import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class InlineGreetingApp {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Greeting Program V2");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 350);
        frame.setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(75, 0, 130));
        topPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 40));

        JLabel promptLabel = new JLabel("Enter name : ");
        promptLabel.setForeground(Color.WHITE);
        promptLabel.setFont(new Font("Tahoma", Font.BOLD, 14));

        JTextField textField = new JTextField(12);
        JButton sendButton = new JButton("send");

        topPanel.add(promptLabel);
        topPanel.add(textField);
        topPanel.add(sendButton);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(255, 215, 0));
        bottomPanel.setPreferredSize(new Dimension(500, 60));

        JLabel resultLabel = new JLabel("");
        resultLabel.setFont(new Font("Tahoma", Font.BOLD, 18));
        resultLabel.setForeground(new Color(75, 0, 130));
        bottomPanel.add(resultLabel);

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

        frame.add(topPanel, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}