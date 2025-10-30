import java.awt.*;
import java.awt.event.*;

public class AwtMenuPractice extends Frame {

    // CardLayout to switch pages
    private CardLayout cardLayout;
    private Panel cardPanel;

    public AwtMenuPractice() {
        setTitle("AWT MENU Practice");
        setSize(500, 350);
        setLayout(new BorderLayout());

        // ---------- Menu Bar ----------
        MenuBar menuBar = new MenuBar();

        // Pages menu
        Menu pagesMenu = new Menu("Pages");
        MenuItem loginItem = new MenuItem("Login");
        MenuItem studentItem = new MenuItem("Student");
        pagesMenu.add(loginItem);
        pagesMenu.add(studentItem);
        menuBar.add(pagesMenu);

        // Edit & Help (empty for demo)
        menuBar.add(new Menu("Edit"));
        menuBar.add(new Menu("Help"));

        setMenuBar(menuBar);

        // ---------- Card Panel ----------
        cardLayout = new CardLayout();
        cardPanel = new Panel(cardLayout);

        // Login page
        Panel loginPanel = createLoginPanel();
        cardPanel.add(loginPanel, "Login");

        // Student page (simple placeholder)
        Panel studentPanel = createStudentPanel();
        cardPanel.add(studentPanel, "Student");

        add(cardPanel, BorderLayout.CENTER);

        // ---------- Menu Actions ----------
        loginItem.addActionListener(e -> cardLayout.show(cardPanel, "Login"));
        studentItem.addActionListener(e -> cardLayout.show(cardPanel, "Student"));

        // Close window
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
    }

    // ---- Login Panel ----
    private Panel createLoginPanel() {
        Panel p = new Panel(new BorderLayout());
        p.setBackground(new Color(173, 216, 230)); // light blue

        Label title = new Label("LOGIN PAGE", Label.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setBackground(new Color(0, 0, 139)); // dark blue
        title.setForeground(Color.WHITE);
        p.add(title, BorderLayout.NORTH);

        Panel form = new Panel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        form.add(new Label("Username"), gbc);
        gbc.gridx = 1;
        form.add(new TextField(15), gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        form.add(new Label("Password"), gbc);
        gbc.gridx = 1;
        TextField pwd = new TextField(15);
        pwd.setEchoChar('*');
        form.add(pwd, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        Button loginBtn = new Button("LOGIN");
        loginBtn.setBackground(new Color(0, 100, 0));
        loginBtn.setForeground(Color.WHITE);
        form.add(loginBtn, gbc);

        p.add(form, BorderLayout.CENTER);
        return p;
    }

    // ---- Student Panel (placeholder) ----
    private Panel createStudentPanel() {
        Panel p = new Panel(new FlowLayout());
        p.setBackground(Color.LIGHT_GRAY);
        Label lbl = new Label("STUDENT PAGE – (add your content here)");
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 18));
        p.add(lbl);
        return p;
    }

    // ---------- Main ----------
    public static void main(String[] args) {
        AwtMenuPractice app = new AwtMenuPractice();
        app.setVisible(true);
    }
}