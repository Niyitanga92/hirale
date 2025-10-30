git commit -m "import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class FoodOrderingSystem extends JFrame {

    private JTextField nameField, contactField;
    private JCheckBox pizzaBox, burgerBox, friesBox, drinkBox;
    private JButton showBtn;

    // Prices
    private static final int PIZZA = 100;
    private static final int BURGER = 80;
    private static final int FRIES = 50;
    private static final int DRINK = 30;

    public FoodOrderingSystem() {
        // === Main Interface Setup ===
        setTitle("Food Ordering System");
        setSize(400, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(8, 2, 10, 10));
        setLocationRelativeTo(null);

        // Name
        add(new JLabel("Name:"));
        nameField = new JTextField();
        add(nameField);

        // Contact
        add(new JLabel("Contact:"));
        contactField = new JTextField();
        add(contactField);

        // Menu Items (Checkboxes)
        pizzaBox = new JCheckBox("Pizza - 100");
        burgerBox = new JCheckBox("Burger - 80");
        friesBox = new JCheckBox("Fries - 50");
        drinkBox = new JCheckBox("Soft Drink - 30");

        add(pizzaBox);  add(new JLabel(""));
        add(burgerBox); add(new JLabel(""));
        add(friesBox);  add(new JLabel(""));
        add(drinkBox);  add(new JLabel(""));

        // Button
        add(new JLabel(""));
        showBtn = new JButton("Show Message Dialog");
        add(showBtn);

        // Action: Show Message Dialog
        showBtn.addActionListener(e -> showOrderSummary());
    }

    // === Show Message Dialog Logic ===
    private void showOrderSummary() {
        String name = nameField.getText().trim();
        String contact = contactField.getText().trim();

        // Validation
        if (name.isEmpty() || contact.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter Name and Contact!", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        ArrayList<String> selectedItems = new ArrayList<>();
        int total = 0;

        if (pizzaBox.isSelected()) {
            selectedItems.add("Pizza x 1 = 100");
            total += PIZZA;
        }
        if (burgerBox.isSelected()) {
            selectedItems.add("Burger x 1 = 80");
            total += BURGER;
        }
        if (friesBox.isSelected()) {
            selectedItems.add("Fries x 1 = 50");
            total += FRIES;
        }
        if (drinkBox.isSelected()) {
            selectedItems.add("Soft Drink x 1 = 30");
            total += DRINK;
        }

        if (selectedItems.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please select at least one item!", "No Selection",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Build Message
        StringBuilder message = new StringBuilder();
        message.append("Name: ").append(name).append("\n");
        message.append("Contact: ").append(contact).append("\n\n");
        message.append("You have ordered:\n");
        for (String item : selectedItems) {
            message.append(item).append("\n");
        }
        message.append("\nTotal: ").append(total);

        // === Show Message Dialog ===
        JOptionPane.showMessageDialog(this,
                message.toString(),
                "Order Summary",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // === Main Method ===
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FoodOrderingSystem().setVisible(true);
        });
    }
}