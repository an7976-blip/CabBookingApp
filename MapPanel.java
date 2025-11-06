package frontend;

import backend.*;
import java.awt.*;
import java.util.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;

public class MapPanel extends JPanel {
    
    private JButton srcButton;
    private JButton dstButton;
    private String selectedSrc = "Your Location";
    private String selectedDst = "Destination";
    
    private JPanel cabCardsPanel;
    private DestinationInfoPanel infoPanel;
    private Backend backend;
    private Cab selectedCab = null;
    
    private final String DEFAULT_SOURCE = "Your Location";
    private final String DEFAULT_DESTINATION = "Destination";

    private final String[] ALL_DESTINATIONS = {
        "SRM University", DEFAULT_SOURCE, DEFAULT_DESTINATION, "Gudvancheri", "Vandalur", "Tambram", 
        "Tambram Sanatorium", "Chromepet", "Saidapet", "Pallavaram", "Tirusulam", 
        "Meenambakkam", "St. Thomas Mount", "Guindy", "Mambalam", "Kodambakkam", 
        "Velachery", "Chennai Egmore", "Chennai Park", "Chennai Central", "Perambur", 
        "Thiruvallur", "Arakkonam", "Gummidipundi", "Chennai Beach", "Besant Nagar", 
        "Kovalam", "Pondicherry"
    };

    private final Color INDIGO_DARK = new Color(75, 0, 130);
    private final Color INDIGO_MEDIUM = new Color(106, 90, 205);
    private final Color INDIGO_LIGHT = new Color(138, 43, 226);

    private static final Map<String, Double> LOCATION_DISTANCES = new HashMap<>();
    private static final Map<String, String> CAB_NAMES = new HashMap<>();
    
    static {
        LOCATION_DISTANCES.put("SRM University", 0.0);
        LOCATION_DISTANCES.put("Your Location", 0.0);
        LOCATION_DISTANCES.put("Gudvancheri", 5.0);
        LOCATION_DISTANCES.put("Vandalur", 15.0);
        LOCATION_DISTANCES.put("Tambram", 25.0);
        LOCATION_DISTANCES.put("Chennai Central", 60.0);
        LOCATION_DISTANCES.put("Pondicherry", 150.0);
        LOCATION_DISTANCES.put("Tambram Sanatorium", 28.0);
        LOCATION_DISTANCES.put("Chromepet", 35.0);
        LOCATION_DISTANCES.put("Saidapet", 45.0);
        LOCATION_DISTANCES.put("Pallavaram", 48.0);
        LOCATION_DISTANCES.put("Tirusulam", 50.0);
        LOCATION_DISTANCES.put("Meenambakkam", 52.0);
        LOCATION_DISTANCES.put("St. Thomas Mount", 55.0);
        LOCATION_DISTANCES.put("Guindy", 58.0);
        LOCATION_DISTANCES.put("Mambalam", 62.0);
        LOCATION_DISTANCES.put("Kodambakkam", 65.0);
        LOCATION_DISTANCES.put("Velachery", 55.0);
        LOCATION_DISTANCES.put("Chennai Egmore", 65.0);
        LOCATION_DISTANCES.put("Chennai Park", 68.0);
        LOCATION_DISTANCES.put("Perambur", 70.0);
        LOCATION_DISTANCES.put("Thiruvallur", 90.0);
        LOCATION_DISTANCES.put("Arakkonam", 110.0);
        LOCATION_DISTANCES.put("Gummidipundi", 120.0);
        LOCATION_DISTANCES.put("Chennai Beach", 65.0);
        LOCATION_DISTANCES.put("Besant Nagar", 75.0);
        LOCATION_DISTANCES.put("Kovalam", 80.0);
        
        CAB_NAMES.put("Economy", "CoolCab Go");
        CAB_NAMES.put("Premium", "CoolCab Plus");
        CAB_NAMES.put("Luxury", "CoolCab Elite");
    }

    public MapPanel(CabBookingApp app, Backend backend) {
        this.backend = backend;
        setLayout(new BorderLayout());
        setOpaque(false);
        
        // Top bar with logout - transparent with white border
        JPanel top = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        top.setOpaque(false);
        top.setBorder(new EmptyBorder(8, 8, 8, 8));
        
        JButton logout = new JButton("Logout");
        logout.setFont(new Font("Segoe UI", Font.BOLD, 14));
        logout.setForeground(Color.WHITE);
        logout.setFocusPainted(false);
        logout.setContentAreaFilled(false);
        logout.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        logout.setBorder(new RoundedBorder(20, new Color(255, 255, 255, 150)));
        top.add(logout);
        add(top, BorderLayout.NORTH);

        // Left panel - Cab booking section
        JPanel left = new JPanel(new BorderLayout());
        left.setOpaque(false);
        left.setPreferredSize(new Dimension(420, 600));
        
        // Heading panel - transparent
        JPanel headingPanel = new JPanel(new BorderLayout());
        headingPanel.setOpaque(false);
        JLabel headingLabel = new JLabel("Select Your Ride", JLabel.CENTER);
        headingLabel.setForeground(Color.WHITE);
        headingLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        headingLabel.setBorder(new EmptyBorder(12, 0, 12, 0));
        headingPanel.add(headingLabel, BorderLayout.CENTER);
        
        // Form panel - transparent
        JPanel form = new JPanel(new GridLayout(2, 2, 10, 10));
        form.setOpaque(false);
        form.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        
        srcButton = new JButton(DEFAULT_SOURCE) {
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
        srcButton.setForeground(new Color(50, 50, 70));
        srcButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        srcButton.setFocusPainted(false);
        srcButton.setContentAreaFilled(false);
        srcButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        dstButton = new JButton(DEFAULT_DESTINATION) {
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
        dstButton.setForeground(new Color(50, 50, 70));
        dstButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        dstButton.setFocusPainted(false);
        dstButton.setContentAreaFilled(false);
        dstButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        // Show Details button - transparent with white border
        JButton show = new JButton("Show Details");
        show.setFont(new Font("Segoe UI", Font.BOLD, 14));
        show.setForeground(Color.WHITE);
        show.setFocusPainted(false);
        show.setContentAreaFilled(false);
        show.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        show.setBorder(new RoundedBorder(20, new Color(255, 255, 255, 150)));
        
        JLabel srcLabel = new JLabel("From:");
        srcLabel.setForeground(Color.WHITE);
        srcLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        
        JLabel dstLabel = new JLabel("To:");
        dstLabel.setForeground(Color.WHITE);
        dstLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        
        form.add(srcLabel);
        form.add(srcButton);
        form.add(dstLabel);
        form.add(dstButton);
        
        JPanel formContainer = new JPanel(new BorderLayout());
        formContainer.setOpaque(false);
        formContainer.add(headingPanel, BorderLayout.NORTH);
        formContainer.add(form, BorderLayout.CENTER);
        formContainer.add(show, BorderLayout.SOUTH);
        left.add(formContainer, BorderLayout.NORTH);

        // Cab cards panel - transparent
        cabCardsPanel = new JPanel();
        cabCardsPanel.setLayout(new BoxLayout(cabCardsPanel, BoxLayout.Y_AXIS));
        cabCardsPanel.setOpaque(false);
        cabCardsPanel.setBorder(new EmptyBorder(12, 12, 12, 12));
        
        JScrollPane cabScrollPane = new JScrollPane(cabCardsPanel);
        cabScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        cabScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        cabScrollPane.getVerticalScrollBar().setUnitIncrement(16);
        cabScrollPane.setBorder(null);
        cabScrollPane.setOpaque(false);
        cabScrollPane.getViewport().setOpaque(false);
        left.add(cabScrollPane, BorderLayout.CENTER);
        
        // Confirm Booking button - Golden yellow gradient
        JButton book = new JButton("Confirm Booking") {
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
        book.setForeground(new Color(75, 0, 130));
        book.setFont(new Font("Segoe UI", Font.BOLD, 16));
        book.setFocusPainted(false);
        book.setBorderPainted(false);
        book.setContentAreaFilled(false);
        book.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        book.setPreferredSize(new Dimension(420, 50));
        
        left.add(book, BorderLayout.SOUTH);
        add(left, BorderLayout.WEST);

        // Right panel - Destination info
        infoPanel = new DestinationInfoPanel();
        add(infoPanel, BorderLayout.CENTER);

        // Populate cab cards
        populateCabCards();
        resetTripDetails();

        // Action listeners
        srcButton.addActionListener(e -> openSelectionDialog("Select Source", selectedSrc, loc -> selectedSrc = loc, srcButton));
        dstButton.addActionListener(e -> openSelectionDialog("Select Destination", selectedDst, loc -> selectedDst = loc, dstButton));
        
        show.addActionListener(e -> {
            if (selectedSrc.equals(DEFAULT_SOURCE) || selectedDst.equals(DEFAULT_DESTINATION)) {
                JOptionPane.showMessageDialog(app.frame, "Please select valid source and destination!");
                return;
            }
            infoPanel.showDestinationInfo(selectedDst);
            populateCabCards();
        });

        book.addActionListener(e -> {
            if (selectedCab == null) {
                JOptionPane.showMessageDialog(app.frame, "Select a cab first!");
                return;
            }
            if (selectedSrc.equals(DEFAULT_SOURCE) || selectedDst.equals(DEFAULT_DESTINATION)) {
                JOptionPane.showMessageDialog(app.frame, "Please select valid source and destination!");
                return;
            }

            double fare = estimateFare(selectedCab, selectedSrc, selectedDst);
            int eta = estimateETA(selectedSrc, selectedDst);
            
            Booking b = new Booking(app.currentUser.getUsername(), selectedCab.getId(),
                    selectedSrc, selectedDst, new Date(), fare, eta, selectedCab);
            
            backend.addBooking(b);
            app.journeyPanel.setBooking(b);
            app.show(app.JOURNEY);
        });

        logout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(app.frame, "Are you sure you want to exit?", "Confirm Exit", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
    }
    
    // Animated gradient background like other panels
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
    
    private void populateCabCards() {
        cabCardsPanel.removeAll();
        
        // Sort cabs: Economy, Premium, Luxury
        List<Cab> sortedCabs = new ArrayList<>(backend.getCabs());
        sortedCabs.sort((c1, c2) -> {
            Map<String, Integer> order = Map.of("Economy", 1, "Premium", 2, "Luxury", 3);
            return order.getOrDefault(c1.getCategory(), 99) - order.getOrDefault(c2.getCategory(), 99);
        });
        
        for (Cab cab : sortedCabs) {
            JPanel card = createCabCard(cab);
            cabCardsPanel.add(card);
            cabCardsPanel.add(Box.createVerticalStrut(10));
        }
        
        cabCardsPanel.revalidate();
        cabCardsPanel.repaint();
    }
    
    private JPanel createCabCard(Cab cab) {
        // Transparent cab card with rounded edges
        JPanel card = new JPanel(new BorderLayout(12, 8)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Semi-transparent white background
                g2.setColor(new Color(255, 255, 255, 180));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                
                // Border
                g2.setColor(new Color(255, 255, 255, 100));
                g2.setStroke(new BasicStroke(2));
                g2.drawRoundRect(1, 1, getWidth() - 2, getHeight() - 2, 15, 15);
                
                g2.dispose();
                super.paintComponent(g);
            }
        };
        card.setOpaque(false);
        card.setBorder(new EmptyBorder(12, 12, 12, 12));
        card.setMaximumSize(new Dimension(380, 90));
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        // Left: Emoji and cab name
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setOpaque(false);
        
        String emoji = switch (cab.getCategory()) {
            case "Luxury" -> "🚗";
            case "Premium" -> "🚙";
            default -> "🚐";
        };
        
        JLabel emojiLabel = new JLabel(emoji);
        emojiLabel.setFont(new Font("Segoe UI", Font.PLAIN, 32));
        emojiLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel nameLabel = new JLabel(CAB_NAMES.getOrDefault(cab.getCategory(), "CoolCab"));
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        nameLabel.setForeground(INDIGO_DARK);
        nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel categoryLabel = new JLabel(cab.getCategory());
        categoryLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        categoryLabel.setForeground(INDIGO_MEDIUM);
        categoryLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        leftPanel.add(emojiLabel);
        leftPanel.add(Box.createVerticalStrut(4));
        leftPanel.add(nameLabel);
        leftPanel.add(categoryLabel);
        
        // Right: Fare and ETA
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setOpaque(false);
        
        double fare = 0;
        int eta = 0;
        if (!selectedSrc.equals(DEFAULT_SOURCE) && !selectedDst.equals(DEFAULT_DESTINATION)) {
            fare = estimateFare(cab, selectedSrc, selectedDst);
            eta = estimateETA(selectedSrc, selectedDst);
        }
        
        JLabel fareLabel = new JLabel(fare > 0 ? "₹" + String.format("%.2f", fare) : "Select route");
        fareLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        fareLabel.setForeground(INDIGO_DARK);
        fareLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);
        
        JLabel etaLabel = new JLabel(eta > 0 ? eta + " min away" : "");
        etaLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        etaLabel.setForeground(INDIGO_MEDIUM);
        etaLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);
        
        rightPanel.add(Box.createVerticalGlue());
        rightPanel.add(fareLabel);
        if (eta > 0) rightPanel.add(etaLabel);
        rightPanel.add(Box.createVerticalGlue());
        
        card.add(leftPanel, BorderLayout.WEST);
        card.add(rightPanel, BorderLayout.EAST);
        
        // Click to select
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                selectedCab = cab;
                highlightSelectedCard();
            }
        });
        
        return card;
    }
    
    private void highlightSelectedCard() {
        // Reset all cards
        for (Component comp : cabCardsPanel.getComponents()) {
            if (comp instanceof JPanel) {
                comp.repaint();
            }
        }
        
        // Highlight selected card
        for (Component comp : cabCardsPanel.getComponents()) {
            if (comp instanceof JPanel) {
                JPanel panel = (JPanel) comp;
                for (Component inner : panel.getComponents()) {
                    if (inner instanceof JPanel) {
                        JPanel innerPanel = (JPanel) inner;
                        for (Component label : innerPanel.getComponents()) {
                            if (label instanceof JLabel) {
                                JLabel jLabel = (JLabel) label;
                                String cabName = CAB_NAMES.get(selectedCab.getCategory());
                                if (jLabel.getText().equals(cabName)) {
                                    // Highlight with darker border
                                    panel.setBorder(new EmptyBorder(11, 11, 11, 11));
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    private void openSelectionDialog(String title, String current, java.util.function.Consumer<String> setter, JButton button) {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), title, true);
        dialog.setLayout(new BorderLayout());
        dialog.setSize(350, 450);
        dialog.setLocationRelativeTo(this);
        dialog.getContentPane().setBackground(INDIGO_MEDIUM);
        
        JList<String> list = new JList<>(ALL_DESTINATIONS);
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.setSelectedValue(current, true);
        list.setBackground(INDIGO_LIGHT);
        list.setForeground(Color.WHITE);
        list.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        
        JButton selectButton = new JButton("Select");
        selectButton.setBackground(Color.WHITE);
        selectButton.setForeground(INDIGO_DARK);
        selectButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        selectButton.setPreferredSize(new Dimension(350, 45));
        selectButton.setFocusPainted(false);
        selectButton.addActionListener(e -> {
            String selected = list.getSelectedValue();
            if (selected != null) {
                setter.accept(selected);
                button.setText(selected);
            }
            dialog.dispose();
        });
        
        dialog.add(new JScrollPane(list), BorderLayout.CENTER);
        dialog.add(selectButton, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    public double estimateFare(Cab c, String source, String destination) {
        double srcDist = LOCATION_DISTANCES.getOrDefault(source, 50.0);
        double dstDist = LOCATION_DISTANCES.getOrDefault(destination, 50.0);
        double travelDistance = Math.abs(dstDist - srcDist);
        if (travelDistance < 1.0) travelDistance = 1.0;
        double basePrice = (travelDistance * 15.0) + 50.0;
        
        double multiplier = switch (c.getCategory()) {
            case "Luxury" -> 2.0;
            case "Premium" -> 1.5;
            default -> 1.0;
        };
        return basePrice * multiplier;
    }

    public int estimateETA(String source, String destination) {
        double srcDist = LOCATION_DISTANCES.getOrDefault(source, 50.0);
        double dstDist = LOCATION_DISTANCES.getOrDefault(destination, 50.0);
        double travelDistance = Math.abs(dstDist - srcDist);
        if (travelDistance < 1.0) travelDistance = 1.0;
        int baseTime = (int) (travelDistance * 1.5);
        int eta = baseTime + new Random().nextInt(5);
        if (eta < 5) return 5;
        return eta;
    }
    
    public void refreshCabs() {
        populateCabCards();
    }
    
    public void resetTripDetails() {
        SwingUtilities.invokeLater(() -> {
            selectedSrc = DEFAULT_SOURCE;
            selectedDst = DEFAULT_DESTINATION;
            srcButton.setText(DEFAULT_SOURCE);
            dstButton.setText(DEFAULT_DESTINATION);
            selectedCab = null;
            populateCabCards();
        });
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
            g2d.setStroke(new BasicStroke(1.8f));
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
