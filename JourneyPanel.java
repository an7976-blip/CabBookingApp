package frontend;

import backend.Booking;
import java.awt.*;
import java.text.SimpleDateFormat;
import javax.swing.*;
import javax.swing.border.Border;

public class JourneyPanel extends JPanel {
    private JLabel idLabel, cabLabel, fromLabel, toLabel, timeLabel, statusLabel;
    private JLabel fareLabel, etaLabel;
    private JPanel card;

    public JourneyPanel(CabBookingApp app) {
        setLayout(new GridBagLayout());
        setOpaque(false);

        // Frosted glass card with rounded edges
        card = new JPanel(null) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(50, 20, 80, 45)); // Drop shadow
                g2d.fillRoundRect(8, 15, getWidth()-16, getHeight()-30, 40, 40);
                g2d.setColor(new Color(255,255,255,200)); // Frosted glass
                g2d.fillRoundRect(0,0,getWidth(),getHeight(),36,36);
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        card.setOpaque(false);
        card.setPreferredSize(new Dimension(420, 360));
        card.setLayout(null);

        int y = 22, lh = 36;
        idLabel = addInfoLabel(card, "Booking ID: ", 34, y, 330, lh);
        y += lh;
        cabLabel = addInfoLabel(card, "Cab: ", 34, y, 330, lh);
        y += lh;
        fromLabel = addInfoLabel(card, "From: ", 34, y, 330, lh);
        y += lh;
        toLabel = addInfoLabel(card, "To: ", 34, y, 330, lh);
        y += lh;
        timeLabel = addInfoLabel(card, "Time: ", 34, y, 330, lh);
        y += lh;
        statusLabel = addInfoLabel(card, "Status: ", 34, y, 330, lh);

        // Prominent fare and ETA
        fareLabel = new JLabel("Fare: ₹ --");
        fareLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        fareLabel.setForeground(new Color(66, 37, 165));
        fareLabel.setHorizontalAlignment(JLabel.LEFT);
        fareLabel.setBounds(34, y+24, 200, 44);
        card.add(fareLabel);

        etaLabel = new JLabel("ETA: -- mins");
        etaLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        etaLabel.setForeground(new Color(20, 120, 229));
        etaLabel.setHorizontalAlignment(JLabel.RIGHT);
        etaLabel.setBounds(230, y+28, 150, 38);
        card.add(etaLabel);

        // Back to Page button - Transparent with white border
        JButton backBtn = new JButton("Back to Page");
        backBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        backBtn.setForeground(new Color(75, 0, 130));
        backBtn.setFocusPainted(false);
        backBtn.setContentAreaFilled(false);
        backBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        backBtn.setBorder(new RoundedBorder(25, new Color(0, 0, 0)));
        backBtn.setBounds(52, y+80, 140, 45);

        // Finish button - Golden yellow gradient
        JButton finishBtn = new JButton("Finish") {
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
        finishBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        finishBtn.setForeground(new Color(75, 0, 130));
        finishBtn.setFocusPainted(false);
        finishBtn.setBorderPainted(false);
        finishBtn.setContentAreaFilled(false);
        finishBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        finishBtn.setBounds(222, y+80, 140, 45);

        card.add(backBtn);
        card.add(finishBtn);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx=0; gbc.gridy=0; gbc.anchor=GridBagConstraints.CENTER;
        add(card, gbc);

        backBtn.addActionListener(e -> app.show(app.MAP));
        finishBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(app.frame, "Booking Completed!");
            if(app.mapPanel!=null) app.mapPanel.resetTripDetails();
            app.show(app.MAP);
        });
    }

    private JLabel addInfoLabel(JPanel parent, String prefix, int x, int y, int w, int h) {
        JLabel label = new JLabel(prefix);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        label.setForeground(new Color(65,65,80));
        label.setBounds(x, y, w, h);
        parent.add(label);
        return label;
    }

    // Animated gradient background like LaunchPanel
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

    public void setBooking(Booking b) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm");
        idLabel.setText("Booking ID: " + b.getBookingId());
        cabLabel.setText("Cab: " + b.getCab().getDisplayName());
        fromLabel.setText("From: " + b.getSource());
        toLabel.setText("To: " + b.getDestination());
        timeLabel.setText("Time: " + sdf.format(b.getBookingTime()));
        statusLabel.setText("Status: Confirmed ✅");
        fareLabel.setText("Fare: ₹" + String.format("%.2f", b.getFare()));
        etaLabel.setText("ETA: " + b.getEtaMinutes() + " mins");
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
