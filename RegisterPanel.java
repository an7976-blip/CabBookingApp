package frontend;

import backend.*;
import java.awt.*;
import java.util.Date;
import javax.swing.*;
import javax.swing.border.*;

public class RegisterPanel extends JPanel {
    public RegisterPanel(CabBookingApp app, Backend backend) {
        setLayout(new BorderLayout());

        JPanel p = new JPanel(new GridBagLayout());
        p.setOpaque(false);
        p.setBorder(new EmptyBorder(30, 50, 30, 50));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField fullName = new JTextField(20);
        JTextField username = new JTextField(20);
        JPasswordField password = new JPasswordField(20);
        JTextField email = new JTextField(20);
        JTextField phone = new JTextField(20);
        JTextField location = new JTextField(20);
        JSpinner dob = new JSpinner(new SpinnerDateModel());
        dob.setEditor(new JSpinner.DateEditor(dob, "dd-MM-yyyy"));

        // Style all fields - white boxes with rounded edges like LoginPanel
        Component[] fields = {fullName, username, password, email, phone, location, dob};
        for (Component c : fields) {
            if (c instanceof JComponent jc) {
                jc.setFont(new Font("Segoe UI", Font.PLAIN, 15)); // +1 size from 14 to 15
                jc.setForeground(new Color(50, 50, 70));
                jc.setBackground(new Color(255, 255, 255, 210)); // White semi-transparent
                jc.setOpaque(true);
                jc.setBorder(BorderFactory.createCompoundBorder(
                    new RoundedBorder(12, new Color(255, 255, 255, 50)),
                    BorderFactory.createEmptyBorder(10, 14, 10, 14)
                ));
            }
        }

        String[] labels = {"Full Name:", "Username:", "Password:", "Email:", "Phone:", "Location:", "DOB:"};

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0; gbc.gridy = i;
            JLabel label = new JLabel(labels[i]);
            label.setFont(new Font("Segoe UI", Font.BOLD, 14)); // +1 size from 13 to 14
            label.setForeground(new Color(255, 255, 255, 230));
            p.add(label, gbc);

            gbc.gridx = 1;
            p.add(fields[i], gbc);
        }

        gbc.gridy++;
        
        // Back button - Transparent with white border (like "Create New Account")
        JButton backBtn = new JButton("Back");
        backBtn.setFont(new Font("Segoe UI", Font.BOLD, 15)); // +1 size from 14 to 15
        backBtn.setPreferredSize(new Dimension(120, 48));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);
        backBtn.setContentAreaFilled(false);
        backBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        backBtn.setBorder(new RoundedBorder(25, new Color(255, 255, 255, 120)));
        
        // Register button - Golden yellow (like "Sign In")
        JButton registerBtn = new JButton("Register") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(255, 215, 0),
                    0, getHeight(), new Color(255, 185, 0)
                );
                g2.setPaint(gradient);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
                
                g2.setColor(new Color(255, 255, 255, 65));
                g2.fillRoundRect(2, 2, getWidth() - 4, getHeight() / 2, 25, 25);
                
                g2.dispose();
                super.paintComponent(g);
            }
        };
        registerBtn.setFont(new Font("Segoe UI", Font.BOLD, 17)); // +1 size from 16 to 17
        registerBtn.setForeground(new Color(75, 0, 130));
        registerBtn.setFocusPainted(false);
        registerBtn.setBorderPainted(false);
        registerBtn.setContentAreaFilled(false);
        registerBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        registerBtn.setPreferredSize(new Dimension(120, 48));

        gbc.gridx = 0; p.add(backBtn, gbc);
        gbc.gridx = 1; p.add(registerBtn, gbc);

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);
        centerPanel.add(p);

        add(centerPanel, BorderLayout.CENTER);

        backBtn.addActionListener(e -> app.show("login"));
        registerBtn.addActionListener(e -> {
            if (username.getText().trim().isEmpty() || new String(password.getPassword()).isEmpty()) {
                JOptionPane.showMessageDialog(app.getFrame(), "Username & Password required!");
                return;
            }
            if (backend.userExists(username.getText())) {
                JOptionPane.showMessageDialog(app.getFrame(), "Username already taken!");
                return;
            }
            backend.registerUser(new User(fullName.getText(), username.getText(),
                    email.getText(), location.getText(),
                    new String(password.getPassword()), phone.getText(),
                    (Date) dob.getValue()));
            JOptionPane.showMessageDialog(app.getFrame(), "Registration successful!");
            app.show("login");
        });
    }

    // Same animated gradient background as LoginPanel
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        // Premium gradient background (same as LoginPanel)
        GradientPaint gradient = new GradientPaint(
            0, 0, new Color(76, 41, 130),
            0, h, new Color(138, 43, 226)
        );
        g2d.setPaint(gradient);
        g2d.fillRect(0, 0, w, h);

        // Subtle animated circles (same as LoginPanel)
        g2d.setColor(new Color(255, 255, 255, 10));
        int time = (int) (System.currentTimeMillis() / 50);
        for (int i = 0; i < 5; i++) {
            int offset = (time + i * 100) % (h + 200);
            g2d.fillOval(w / 2 - 100 + i * 40, offset - 100, 150, 150);
        }

        g2d.dispose();
    }

    // Custom rounded border
    public static class RoundedBorder implements Border {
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
            return new Insets(radius/2, radius/2, radius/2, radius/2);
        }
        
        @Override
        public boolean isBorderOpaque() { 
            return false; 
        }
    }
}
