import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BMICalculator {
    public static void main(String[] args) {
        JFrame frame = new JFrame("BMI Analyzer");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 550);
        frame.setLayout(new BorderLayout(10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        JLabel wLabel = new JLabel("Weight (kg):");
        JTextField wText = new JTextField();
        JLabel hLabel = new JLabel("Height (cm):");
        JTextField hText = new JTextField();

        inputPanel.add(wLabel);
        inputPanel.add(wText);
        inputPanel.add(hLabel);
        inputPanel.add(hText);

        JButton calcBtn = new JButton("CALCULATE BMI");
        calcBtn.setFont(new Font("Arial", Font.BOLD, 18));
        calcBtn.setBackground(new Color(70, 130, 180));
        calcBtn.setForeground(Color.WHITE);
        calcBtn.setFocusPainted(false);
        calcBtn.setPreferredSize(new Dimension(0, 50));

        JPanel buttonWrapper = new JPanel(new BorderLayout());
        buttonWrapper.setBorder(BorderFactory.createEmptyBorder(0, 20, 10, 20));
        buttonWrapper.add(calcBtn, BorderLayout.CENTER);

        BodyPanel bodyDisplay = new BodyPanel();

        JLabel resultLabel = new JLabel("Ready", SwingConstants.CENTER);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 20));
        resultLabel.setPreferredSize(new Dimension(400, 60));

        calcBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double weight = Double.parseDouble(wText.getText());
                    double heightCm = Double.parseDouble(hText.getText());
                    double heightM = heightCm / 100.0;
                    double bmi = weight / (heightM * heightM);

                    String category;
                    if (bmi < 18.5) {
                        category = "UNDERWEIGHT";
                        bodyDisplay.updateShape(45, new Color(173, 216, 230));
                    } else if (bmi < 25) {
                        category = "NORMAL";
                        bodyDisplay.updateShape(75, new Color(144, 238, 144));
                    } else if (bmi < 30) {
                        category = "OVERWEIGHT";
                        bodyDisplay.updateShape(110, new Color(255, 215, 0));
                    } else {
                        category = "OBESE";
                        bodyDisplay.updateShape(150, new Color(255, 99, 71));
                    }

                    resultLabel.setText(String.format("BMI: %.2f - %s", bmi, category));
                    resultLabel.setForeground(Color.DARK_GRAY);

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Error: Enter numbers only.");
                }
            }
        });

        frame.add(inputPanel, BorderLayout.NORTH);
        frame.add(buttonWrapper, BorderLayout.CENTER);

        JPanel bottomContainer = new JPanel(new BorderLayout());
        bottomContainer.add(bodyDisplay, BorderLayout.CENTER);
        bottomContainer.add(resultLabel, BorderLayout.SOUTH);
        frame.add(bottomContainer, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}

class BodyPanel extends JPanel {
    private int widthVal = 0;
    private Color colorVal = Color.LIGHT_GRAY;

    public void updateShape(int w, Color c) {
        this.widthVal = w;
        this.colorVal = c;
        repaint();
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (widthVal == 0) return;

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int midX = getWidth() / 2;
        g2.setColor(colorVal);

        g2.fillOval(midX - 20, 10, 40, 40);
        g2.fillRoundRect(midX - (widthVal / 2), 55, widthVal, 100, 20, 20);
        g2.fillRect(midX - 30, 160, 20, 60);
        g2.fillRect(midX + 10, 160, 20, 60);
    }

    public Dimension getPreferredSize() {
        return new Dimension(400, 230);
    }
}