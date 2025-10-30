import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BMICalculator extends JFrame {
    private JTextField weightField, heightField;
    private JButton calculateButton;

    public BMICalculator() {
        setTitle("BMI Calculator");
        setSize(350, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 2, 10, 10));
        setLocationRelativeTo(null);

        // Components
        add(new JLabel("Weight (kg):"));
        weightField = new JTextField();
        add(weightField);

        add(new JLabel("Height (m):"));
        heightField = new JTextField();
        add(heightField);

        calculateButton = new JButton("Calculate BMI");
        add(new JLabel("")); // empty cell
        add(calculateButton);

        // Action Listener
        calculateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculateBMI();
            }
        });
    }

    private void calculateBMI() {
        try {
            double weight = Double.parseDouble(weightField.getText());
            double height = Double.parseDouble(heightField.getText());

            if (weight <= 0 || height <= 0) {
                JOptionPane.showMessageDialog(this, "Weight and height must be positive!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double bmi = weight / (height * height);
            String category;

            if (bmi < 18.5) category = "Underweight";
            else if (bmi < 25) category = "Normal weight";
            else if (bmi < 30) category = "Overweight";
            else category = "Obese";

            String message = String.format(
                    "Your BMI: %.2f\nCategory: %s", bmi, category
            );

            JOptionPane.showMessageDialog(this, message, "BMI Result", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers!", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new BMICalculator().setVisible(true);
        });
    }
}