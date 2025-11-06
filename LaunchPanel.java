package frontend;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import javax.swing.border.Border;

public class LaunchPanel extends JPanel {
    private CabBookingApp app;
    private JButton getStartedBtn;
    private Timer fadeOutTimer;
    private float opacity = 1.0f;

    public LaunchPanel(CabBookingApp app) {
        this.app = app;
        setLayout(new BorderLayout());
        setOpaque(true);

        // Center content panel
        JPanel centerPanel = new JPanel();
        centerPanel.setOpaque(false);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));

        // Add vertical glue for centering
        centerPanel.add(Box.createVerticalGlue());

        // Yellow cab emoji - single, clean
        JLabel cabEmoji = new JLabel("🚕");
        cabEmoji.setFont(new Font("Segoe UI", Font.PLAIN, 120));
        cabEmoji.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Brand name - elegant typography
        JLabel brandName = new JLabel("CoolCab");
        brandName.setFont(new Font("Segoe UI", Font.BOLD, 72));
        brandName.setForeground(Color.WHITE);
        brandName.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Tagline - subtle and premium
        JLabel tagline = new JLabel("Premium Rides, Anytime");
        tagline.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        tagline.setForeground(new Color(255, 255, 255, 200));
        tagline.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Spacing
        centerPanel.add(cabEmoji);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        centerPanel.add(brandName);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        centerPanel.add(tagline);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 60)));

        // Premium "Get Started" button
        getStartedBtn = new JButton("Get Started") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Gradient background
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(255, 215, 0),
                    0, getHeight(), new Color(255, 185, 0)
                );
                g2.setPaint(gradient);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                
                // Glossy highlight
                g2.setColor(new Color(255, 255, 255, 80));
                g2.fillRoundRect(2, 2, getWidth() - 4, getHeight() / 2, 30, 30);
                
                g2.dispose();
                super.paintComponent(g);
            }
        };

        getStartedBtn.setFont(new Font("Segoe UI", Font.BOLD, 22));
        getStartedBtn.setForeground(new Color(75, 0, 130)); // Indigo text
        getStartedBtn.setFocusPainted(false);
        getStartedBtn.setBorderPainted(false);
        getStartedBtn.setContentAreaFilled(false);
        getStartedBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        getStartedBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        getStartedBtn.setMaximumSize(new Dimension(280, 65));
        getStartedBtn.setPreferredSize(new Dimension(280, 65));
        getStartedBtn.setBorder(new RoundedBorder(30, new Color(255, 255, 255, 100)));

        // Elegant hover effect
        getStartedBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                getStartedBtn.setFont(new Font("Segoe UI", Font.BOLD, 24));
            }
            @Override
            public void mouseExited(MouseEvent e) {
                getStartedBtn.setFont(new Font("Segoe UI", Font.BOLD, 22));
            }
        });

        // Click with smooth fade-out animation
        getStartedBtn.addActionListener(e -> {
            fadeOutAndTransition();
        });

        centerPanel.add(getStartedBtn);
        centerPanel.add(Box.createVerticalGlue());

        add(centerPanel, BorderLayout.CENTER);
    }

    // Smooth fade-out animation before transitioning
    private void fadeOutAndTransition() {
        getStartedBtn.setEnabled(false); // Prevent multiple clicks
        
        fadeOutTimer = new Timer(30, e -> {
            opacity -= 0.05f;
            if (opacity <= 0) {
                opacity = 0;
                fadeOutTimer.stop();
                app.show(app.LOGIN);
                opacity = 1.0f; // Reset for next time
                getStartedBtn.setEnabled(true);
            }
            repaint();
        });
        fadeOutTimer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        // Premium indigo gradient background
        GradientPaint gradient = new GradientPaint(
            0, 0, new Color(76, 41, 130),
            0, h, new Color(138, 43, 226)
        );
        g2d.setPaint(gradient);
        g2d.fillRect(0, 0, w, h);

        // Subtle animated circles for depth
        g2d.setColor(new Color(255, 255, 255, 20));
        int time = (int) (System.currentTimeMillis() / 50);
        for (int i = 0; i < 5; i++) {
            int offset = (time + i * 100) % (h + 200);
            g2d.fillOval(w / 2 - 100 + i * 40, offset - 100, 150, 150);
        }

        // Apply fade-out opacity
        if (opacity < 1.0f) {
            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f - opacity));
            g2d.setColor(new Color(76, 41, 130));
            g2d.fillRect(0, 0, w, h);
        }

        g2d.dispose();
    }

    // Custom rounded border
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
            g2d.setStroke(new BasicStroke(2));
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
