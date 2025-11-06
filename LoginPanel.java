package frontend;

import backend.*;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.Border;

public class LoginPanel extends JPanel {
    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginPanel(CabBookingApp app, Backend backend) {
        setLayout(new BorderLayout());
        setOpaque(false);

        // Main container with proper centering
        JPanel mainContainer = new JPanel(new GridBagLayout());
        mainContainer.setOpaque(false);

        // Content panel with fixed width
        JPanel contentPanel = new JPanel();
        contentPanel.setOpaque(false);
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setPreferredSize(new Dimension(420, 600));
        contentPanel.setMaximumSize(new Dimension(420, 600));

        // Yellow cab emoji - brand consistency
        JLabel cabEmoji = new JLabel("🚕");
        cabEmoji.setFont(new Font("Segoe UI", Font.PLAIN, 65));
        cabEmoji.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Welcome text
        JLabel welcomeLabel = new JLabel("Welcome Back");
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Subtitle
        JLabel subtitleLabel = new JLabel("Sign in to continue");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        subtitleLabel.setForeground(new Color(255, 255, 255, 170));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Add header elements
        contentPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        contentPanel.add(cabEmoji);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 18)));
        contentPanel.add(welcomeLabel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 6)));
        contentPanel.add(subtitleLabel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 40)));

        // Form section with left-aligned labels
        JPanel formPanel = new JPanel();
        formPanel.setOpaque(false);
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setMaximumSize(new Dimension(360, 350));
        formPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Username section
        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        usernameLabel.setForeground(new Color(255, 255, 255, 230));
        usernameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        usernameField = createModernTextField();
        usernameField.setAlignmentX(Component.LEFT_ALIGNMENT);

        formPanel.add(usernameLabel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        formPanel.add(usernameField);
        formPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // Password section
        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        passwordLabel.setForeground(new Color(255, 255, 255, 230));
        passwordLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        passwordField = createModernPasswordField();
        passwordField.setAlignmentX(Component.LEFT_ALIGNMENT);

        formPanel.add(passwordLabel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        formPanel.add(passwordField);
        formPanel.add(Box.createRigidArea(new Dimension(0, 28)));

        // Login button - Premium golden
       JButton loginBtn = new JButton("Sign In") {
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        GradientPaint gradient = new GradientPaint(
            0, 0, new Color(255, 215, 0),
            0, getHeight(), new Color(255, 185, 0)
        );
        g2.setPaint(gradient);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 28);
        
        g2.setColor(new Color(255, 255, 255, 65));
        g2.fillRoundRect(2, 2, getWidth() - 4, getHeight() / 2, 25, 28);
        
        g2.dispose();
        super.paintComponent(g);
    }
};

loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
loginBtn.setForeground(new Color(75, 0, 130));
loginBtn.setFocusPainted(false);
loginBtn.setBorderPainted(false);
loginBtn.setContentAreaFilled(false);
loginBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
loginBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
loginBtn.setMaximumSize(new Dimension(360, 55)); // Increased from 48 to 55
loginBtn.setPreferredSize(new Dimension(360, 55)); // Increased from 48 to 55

formPanel.add(loginBtn);
formPanel.add(Box.createRigidArea(new Dimension(0, 22)));

        // Divider with "or" text
        JPanel dividerPanel = new JPanel();
        dividerPanel.setOpaque(false);
        dividerPanel.setLayout(new BorderLayout(8, 0));
        dividerPanel.setMaximumSize(new Dimension(360, 18));
        dividerPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JSeparator leftSep = new JSeparator(SwingConstants.HORIZONTAL);
        leftSep.setForeground(new Color(255, 255, 255, 70));
        leftSep.setBackground(new Color(255, 255, 255, 70));
        
        JLabel orLabel = new JLabel("or", SwingConstants.CENTER);
        orLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        orLabel.setForeground(new Color(255, 255, 255, 130));
        orLabel.setPreferredSize(new Dimension(28, 18));
        
        JSeparator rightSep = new JSeparator(SwingConstants.HORIZONTAL);
        rightSep.setForeground(new Color(255, 255, 255, 70));
        rightSep.setBackground(new Color(255, 255, 255, 70));
        
        dividerPanel.add(leftSep, BorderLayout.WEST);
        dividerPanel.add(orLabel, BorderLayout.CENTER);
        dividerPanel.add(rightSep, BorderLayout.EAST);
        
        formPanel.add(dividerPanel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 22)));

        // Sign up button - Transparent with border
        JButton signupBtn = new JButton("Create New Account");
        signupBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        signupBtn.setForeground(Color.WHITE);
        signupBtn.setFocusPainted(false);
        signupBtn.setContentAreaFilled(false);
        signupBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        signupBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        signupBtn.setMaximumSize(new Dimension(360, 48));
        signupBtn.setPreferredSize(new Dimension(360, 48));
        signupBtn.setBorder(new RoundedBorder(25, new Color(255, 255, 255, 120)));

        formPanel.add(signupBtn);

        contentPanel.add(formPanel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 30)));

        mainContainer.add(contentPanel);
        add(mainContainer, BorderLayout.CENTER);

        // Event handlers
        loginBtn.addActionListener(e -> doLogin(app, backend));
        signupBtn.addActionListener(e -> app.layout.show(app.mainPanel, app.REGISTER));
        passwordField.addActionListener(e -> doLogin(app, backend));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        // Premium gradient background
        GradientPaint gradient = new GradientPaint(
            0, 0, new Color(76, 41, 130),
            0, h, new Color(138, 43, 226)
        );
        g2d.setPaint(gradient);
        g2d.fillRect(0, 0, w, h);

        // Subtle animated circles
        g2d.setColor(new Color(255, 255, 255, 10));
        int time = (int) (System.currentTimeMillis() / 50);
        for (int i = 0; i < 5; i++) {
            int offset = (time + i * 100) % (h + 200);
            g2d.fillOval(w / 2 - 100 + i * 40, offset - 100, 150, 150);
        }

        g2d.dispose();
    }

    private JTextField createModernTextField() {
        JTextField field = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(255, 255, 255, 210));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setForeground(new Color(50, 50, 70));
        field.setOpaque(false);
        field.setBorder(BorderFactory.createCompoundBorder(
            new RoundedBorder(12, new Color(255, 255, 255, 50)),
            BorderFactory.createEmptyBorder(10, 14, 10, 14)
        ));
        field.setMaximumSize(new Dimension(360, 42));
        field.setPreferredSize(new Dimension(360, 42));
        
        return field;
    }

    private JPasswordField createModernPasswordField() {
        JPasswordField field = new JPasswordField() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(255, 255, 255, 210));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setForeground(new Color(50, 50, 70));
        field.setOpaque(false);
        field.setBorder(BorderFactory.createCompoundBorder(
            new RoundedBorder(12, new Color(255, 255, 255, 50)),
            BorderFactory.createEmptyBorder(10, 14, 10, 14)
        ));
        field.setMaximumSize(new Dimension(360, 42));
        field.setPreferredSize(new Dimension(360, 42));
        
        return field;
    }

    private void doLogin(CabBookingApp app, Backend backend) {
        String uname = usernameField.getText().trim();
        String pwd = new String(passwordField.getPassword());

        if (uname.isEmpty() || pwd.isEmpty()) {
            JOptionPane.showMessageDialog(app.frame, "Please enter both username and password", "Input Required", JOptionPane.WARNING_MESSAGE);
            return;
        }

        User u = backend.login(uname, pwd);

        SwingUtilities.invokeLater(() -> {
            if (u != null) {
                app.currentUser = u;
                app.initializeMapComponents();
                JOptionPane.showMessageDialog(app.frame, "Welcome back, " + u.getFullName() + "!", "Login Successful", JOptionPane.INFORMATION_MESSAGE);
                app.mapPanel.resetTripDetails();
                app.layout.show(app.mainPanel, app.MAP);
            } else {
                JOptionPane.showMessageDialog(app.frame, "Invalid credentials. Please try again", "Login Failed", JOptionPane.ERROR_MESSAGE);
                passwordField.setText("");
            }
        });
    }

    private static class RoundedBorder implements Border {
        private int radius;
        private Color color;

        public RoundedBorder(int radius, Color color) {
            this.radius = radius;
            this.color = color;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setColor(color);
            g2d.setStroke(new BasicStroke(1.5f));
            g2d.drawRoundRect(x + 1, y + 1, width - 3, height - 3, radius, radius);
            g2d.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(radius / 2, radius / 2, radius / 2, radius / 2);
        }

        @Override
        public boolean isBorderOpaque() {
            return false;
        }
    }
}
