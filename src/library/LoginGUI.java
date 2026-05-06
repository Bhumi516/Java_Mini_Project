package library;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;

/**
 * Premium Login Interface for the Library Management System.
 * Fixed rendering and improved aesthetics.
 */
public class LoginGUI extends JFrame {
    private RoundedTextField txtUsername;
    private RoundedPasswordField txtPassword;
    private JButton btnLogin;
    private JLabel lblStatus;

    public LoginGUI() {
        setTitle("Admin Login - Library System");
        setUndecorated(true); 
        setSize(400, 550); // Slightly taller for better spacing
        setLocationRelativeTo(null);
        setShape(new RoundRectangle2D.Double(0, 0, 400, 550, 40, 40));

        // Main Panel with Gradient Background
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Deep Midnight Gradient
                GradientPaint gp = new GradientPaint(0, 0, new Color(15, 32, 39), 0, getHeight(), new Color(44, 83, 100));
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);
                
                // Decorative elements
                g2d.setColor(new Color(255, 255, 255, 5));
                g2d.fillOval(-100, -100, 300, 300);
                g2d.fillOval(getWidth() - 150, getHeight() - 150, 250, 250);
                
                g2d.dispose();
            }
        };
        mainPanel.setLayout(null);
        mainPanel.setOpaque(false);
        setContentPane(mainPanel);

        // Close Button
        JButton btnClose = new JButton("✕");
        btnClose.setBounds(350, 15, 35, 35);
        btnClose.setFont(new Font("Segoe UI", Font.BOLD, 20));
        btnClose.setForeground(new Color(255, 255, 255, 150));
        btnClose.setContentAreaFilled(false);
        btnClose.setBorderPainted(false);
        btnClose.setFocusPainted(false);
        btnClose.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnClose.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btnClose.setForeground(Color.WHITE); }
            public void mouseExited(MouseEvent e) { btnClose.setForeground(new Color(255, 255, 255, 150)); }
        });
        btnClose.addActionListener(e -> System.exit(0));
        mainPanel.add(btnClose);

        // Icon/Logo Placeholder
        JLabel lblLogo = new JLabel("🔑", SwingConstants.CENTER);
        lblLogo.setFont(new Font("Segoe UI", Font.PLAIN, 60));
        lblLogo.setBounds(0, 50, 400, 80);
        mainPanel.add(lblLogo);

        // Header
        JLabel lblHeader = new JLabel("ADMIN ACCESS", SwingConstants.CENTER);
        lblHeader.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblHeader.setForeground(Color.WHITE);
        lblHeader.setBounds(0, 130, 400, 40);
        mainPanel.add(lblHeader);

        JLabel lblSubHeader = new JLabel("Secure Library Management Login", SwingConstants.CENTER);
        lblSubHeader.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblSubHeader.setForeground(new Color(255, 255, 255, 120));
        lblSubHeader.setBounds(0, 165, 400, 20);
        mainPanel.add(lblSubHeader);

        // Input Fields
        int fieldWidth = 320;
        int fieldX = (400 - fieldWidth) / 2;

        addLabel(mainPanel, "USERNAME", fieldX, 210);
        txtUsername = new RoundedTextField(20);
        txtUsername.setBounds(fieldX, 235, fieldWidth, 45);
        mainPanel.add(txtUsername);

        addLabel(mainPanel, "PASSWORD", fieldX, 300);
        txtPassword = new RoundedPasswordField(20);
        txtPassword.setBounds(fieldX, 325, fieldWidth, 45);
        mainPanel.add(txtPassword);

        // Status Label
        lblStatus = new JLabel("", SwingConstants.CENTER);
        lblStatus.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblStatus.setForeground(new Color(255, 107, 107));
        lblStatus.setBounds(0, 385, 400, 20);
        mainPanel.add(lblStatus);

        // Login Button
        btnLogin = new JButton("SIGN IN");
        btnLogin.setBounds(fieldX, 420, fieldWidth, 50);
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setBackground(new Color(0, 150, 136)); // Teal
        btnLogin.setFocusPainted(false);
        btnLogin.setBorderPainted(false);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnLogin.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btnLogin.setBackground(new Color(0, 180, 160)); }
            public void mouseExited(MouseEvent e) { btnLogin.setBackground(new Color(0, 150, 136)); }
        });

        btnLogin.addActionListener(e -> handleLogin());
        mainPanel.add(btnLogin);

        // Library Status Badge
        Library library = new Library();
        int available = library.getAvailableBooks();
        
        JPanel statusBadge = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(255, 255, 255, 15));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                g2d.dispose();
            }
        };
        statusBadge.setOpaque(false);
        statusBadge.setBounds((400 - 180) / 2, 480, 180, 30);
        
        JLabel lblStatusText = new JLabel("● " + available + " Books Available Now");
        lblStatusText.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblStatusText.setForeground(new Color(100, 255, 180, 200));
        statusBadge.add(lblStatusText);
        mainPanel.add(statusBadge);

        // Footer
        JLabel lblFooter = new JLabel("© 2024 Library Management System", SwingConstants.CENTER);
        lblFooter.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        lblFooter.setForeground(new Color(255, 255, 255, 60));
        lblFooter.setBounds(0, 520, 400, 20);
        mainPanel.add(lblFooter);

        // Keyboard support
        txtPassword.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) { if (e.getKeyCode() == KeyEvent.VK_ENTER) handleLogin(); }
        });
    }

    private void addLabel(JPanel panel, String text, int x, int y) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lbl.setForeground(new Color(255, 255, 255, 160));
        lbl.setBounds(x + 5, y, 100, 20);
        panel.add(lbl);
    }

    private void handleLogin() {
        String user = txtUsername.getText();
        String pass = new String(txtPassword.getPassword());

        if ("admin".equals(user) && "admin123".equals(pass)) {
            lblStatus.setForeground(new Color(78, 205, 196));
            lblStatus.setText("Authentication successful!");
            btnLogin.setEnabled(false);
            
            Timer timer = new Timer(800, e -> {
                dispose();
                new MainGUI().setVisible(true);
            });
            timer.setRepeats(false);
            timer.start();
        } else {
            lblStatus.setText("Access Denied. Invalid credentials.");
            // Shake effect could be added
        }
    }

    // Custom Rounded Components to prevent ghosting and look premium
    static class RoundedTextField extends JTextField {
        public RoundedTextField(int size) {
            super(size);
            setOpaque(false);
            setForeground(Color.WHITE);
            setCaretColor(Color.WHITE);
            setFont(new Font("Segoe UI", Font.PLAIN, 15));
            setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setColor(new Color(255, 255, 255, 30));
            g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
            super.paintComponent(g);
            g2d.dispose();
        }
    }

    static class RoundedPasswordField extends JPasswordField {
        public RoundedPasswordField(int size) {
            super(size);
            setOpaque(false);
            setForeground(Color.WHITE);
            setCaretColor(Color.WHITE);
            setFont(new Font("Segoe UI", Font.PLAIN, 15));
            setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setColor(new Color(255, 255, 255, 30));
            g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
            super.paintComponent(g);
            g2d.dispose();
        }
    }
}
