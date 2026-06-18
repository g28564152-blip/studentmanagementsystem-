package com.student.app.studentmanagementsystem.Admin;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {

    private static final Color BG        = new Color(15, 32, 65);
    private static final Color ACCENT    = new Color(41, 182, 246);
    private static final Color CARD      = new Color(25, 47, 90);
    private static final Color TEXT_MAIN = Color.WHITE;
    private static final Color TEXT_SUB  = new Color(180, 200, 230);

    private JTextField  usernameField;
    private JPasswordField passwordField;

    public LoginFrame() {
        setTitle("Student Management System – Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(480, 560);
        setLocationRelativeTo(null);
        setResizable(false);
        initUI();
    }

    private void initUI() {
        JPanel root = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setPaint(new GradientPaint(0, 0, BG, 0, getHeight(), new Color(8, 20, 45)));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        // ── Logo / Title area ──────────────────────────────────────────────────
        JPanel topPanel = new JPanel();
        topPanel.setOpaque(false);
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBorder(new EmptyBorder(40, 0, 20, 0));

        JLabel icon = new JLabel("🎓", SwingConstants.CENTER);
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 56));
        icon.setAlignmentX(CENTER_ALIGNMENT);

        JLabel title = new JLabel("Student Management", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(TEXT_MAIN);
        title.setAlignmentX(CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("System", SwingConstants.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        subtitle.setForeground(ACCENT);
        subtitle.setAlignmentX(CENTER_ALIGNMENT);

        topPanel.add(icon);
        topPanel.add(Box.createVerticalStrut(10));
        topPanel.add(title);
        topPanel.add(subtitle);

        // ── Card panel ────────────────────────────────────────────────────────
        JPanel card = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(CARD);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 24, 24);
            }
        };
        card.setOpaque(false);
        card.setLayout(new GridBagLayout());
        card.setBorder(new EmptyBorder(30, 40, 30, 40));

        GridBagConstraints gc = new GridBagConstraints();
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.gridwidth = GridBagConstraints.REMAINDER;
        gc.insets = new Insets(6, 0, 6, 0);

        // Username
        JLabel userLabel = styledLabel("Username");
        usernameField = styledField("admin");
        gc.gridy = 0; card.add(userLabel, gc);
        gc.gridy = 1; card.add(usernameField, gc);

        // Password
        JLabel passLabel = styledLabel("Password");
        passwordField = styledPassword();
        gc.gridy = 2; card.add(passLabel, gc);
        gc.gridy = 3; card.add(passwordField, gc);

        // Hint
        JLabel hint = new JLabel("Default: admin / admin123");
        hint.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        hint.setForeground(TEXT_SUB);
        hint.setHorizontalAlignment(SwingConstants.CENTER);
        gc.gridy = 4;
        gc.insets = new Insets(2, 0, 12, 0);
        card.add(hint, gc);

        // Login button
        JButton loginBtn = createButton("LOGIN", ACCENT, BG);
        loginBtn.addActionListener(e -> doLogin());
        gc.gridy = 5;
        gc.insets = new Insets(4, 0, 4, 0);
        card.add(loginBtn, gc);

        // ── Wrapper ───────────────────────────────────────────────────────────
        JPanel center = new JPanel(new GridBagLayout());
        center.setOpaque(false);
        center.setBorder(new EmptyBorder(0, 40, 40, 40));
        center.add(card, new GridBagConstraints());

        root.add(topPanel, BorderLayout.NORTH);
        root.add(center, BorderLayout.CENTER);

        JLabel footer = new JLabel("© 2026 Student Management System", SwingConstants.CENTER);
        footer.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        footer.setForeground(TEXT_SUB);
        footer.setBorder(new EmptyBorder(0, 0, 14, 0));
        root.add(footer, BorderLayout.SOUTH);

        setContentPane(root);

        getRootPane().setDefaultButton(loginBtn);
    }

    private void doLogin() {
        String user = usernameField.getText().trim();
        String pass = new String(passwordField.getPassword());
        if (user.equals("admin") && pass.equals("admin123")) {
            dispose();
            new DashboardFrame().setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this,
                "Invalid username or password.\nHint: admin / admin123",
                "Login Failed", JOptionPane.ERROR_MESSAGE);
            passwordField.setText("");
        }
    }

    // ── Helpers ────────────────────────────────────────────────────────────────
    private JLabel styledLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.BOLD, 13));
        l.setForeground(TEXT_SUB);
        return l;
    }

    private JTextField styledField(String placeholder) {
        JTextField f = new JTextField(placeholder);
        f.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        f.setForeground(TEXT_MAIN);
        f.setBackground(new Color(15, 32, 65));
        f.setCaretColor(ACCENT);
        f.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(ACCENT, 1, true),
            new EmptyBorder(8, 12, 8, 12)));
        f.setPreferredSize(new Dimension(320, 40));
        return f;
    }

    private JPasswordField styledPassword() {
        JPasswordField f = new JPasswordField();
        f.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        f.setForeground(TEXT_MAIN);
        f.setBackground(new Color(15, 32, 65));
        f.setCaretColor(ACCENT);
        f.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(ACCENT, 1, true),
            new EmptyBorder(8, 12, 8, 12)));
        f.setPreferredSize(new Dimension(320, 40));
        return f;
    }

    private JButton createButton(String text, Color bg, Color fg) {
        JButton b = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isRollover() ? bg.brighter() : bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                super.paintComponent(g);
            }
        };
        b.setFont(new Font("Segoe UI", Font.BOLD, 14));
        b.setForeground(fg);
        b.setContentAreaFilled(false);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(320, 44));
        return b;
    }
}
