import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginBMISystem extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginBtn;

    // Hardcoded credentials (as per exam logic)
    private static final String USERNAME = "admin";
    private static final String PASSWORD = "1234";

    public LoginBMISystem() {
        // === Login Interface ===
        setTitle("Login Page");
        setSize(350, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(230, 240, 255));

        // Username
        JLabel userLabel = new JLabel("USERNAME");
        userLabel.setBounds(50, 30, 100, 25);
        userLabel.setFont(new Font("Arial", Font.BOLD, 12));
        add(userLabel);

        usernameField = new JTextField();
        usernameField.setBounds(150, 30, 150, 30);
        add(usernameField);

        // Password
        JLabel passLabel = new JLabel("PASSWORD");
        passLabel.setBounds(50, 80, 100, 25);
        passLabel.setFont(new Font("Arial", Font.BOLD, 12));
        add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(150, 80, 150, 30);
        add(passwordField);

        // Login Button
        loginBtn = new JButton("LOGIN");
        loginBtn.setBounds(150, 130, 100, 35);
        loginBtn.setBackground(new Color(30, 144, 255));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFont(new Font("Arial", Font.BOLD, 14));
        add(loginBtn);

        // Action
        loginBtn.addActionListener(e -> attemptLogin());
    }

    private void attemptLogin() {
        String user = usernameField.getText().trim();
        String pass = new String(passwordField.getPassword()).trim();

        if (user.equals(USERNAME) && pass.equals(PASSWORD)) {
            JOptionPane.showMessageDialog(this, "Login Successful!", "Success",
                    JOptionPane.INFORMATION_MESSAGE);
            dispose(); // Close login window
            openBMICalculator(); // Open BMI window
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password!", "Login Failed",
                    JOptionPane.ERROR_MESSAGE);
            passwordField.setText("");
        }
    }

    // === BMI Calculator Window ===
    private void openBMICalculator() {
        JFrame bmiFrame = new JFrame("BMI Calculator");
        bmiFrame.setSize(380, 250);
        bmiFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        bmiFrame.setLayout(new GridLayout(5, 2, 10, 10));
        bmiFrame.setLocationRelativeTo(null);

        JTextField weightField = new JTextField();
        JTextField heightField = new JTextField();
        JButton calcBtn = new JButton("Calculate BMI");

        // Components
        bmiFrame.add(new JLabel("  Weight (kg):"));
        bmiFrame.add(weightField);
        bmiFrame.add(new JLabel("  Height (m):"));
        bmiFrame.add(heightField);
        bmiFrame.add(new JLabel(""));
        bmiFrame.add(new JLabel(""));
        bmiFrame.add(new JLabel(""));
        bmiFrame.add(calcBtn);

        calcBtn.setBackground(new Color(255, 165, 0));
        calcBtn.setForeground(Color.WHITE);
        calcBtn.setFont(new Font("Arial", Font.BOLD, 14));

        calcBtn.addActionListener(e -> {
            try {
                double weight = Double.parseDouble(weightField.getText().trim());
                double height = Double.parseDouble(heightField.getText().trim());

                if (weight <= 0 || height <= 0) {
                    JOptionPane.showMessageDialog(bmiFrame, "Enter positive values!", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                double bmi = weight / (height * height);
                String category;

                if (bmi < 18.5) category = "Underweight";
                else if (bmi < 24.9) category = "Normal weight";
                else if (bmi < 29.9) category = "Overweight";
                else category = "Obese";

                String message = String.format(
                        "Your BMI is: %.2f\nYou are classified as: %s\n\n" +
                                "Note: This indicates a possible health risk. " +
                                "Consult a healthcare provider.", bmi, category
                );

                JOptionPane.showMessageDialog(bmiFrame, message, "BMI Result",
                        JOptionPane.INFORMATION_MESSAGE);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(bmiFrame, "Please enter valid numbers!", "Input Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        bmiFrame.setVisible(true);
    }

    // === Main Method ===
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginBMISystem().setVisible(true);
        });
    }
}