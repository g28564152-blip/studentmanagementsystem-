package com.student.app.studentmanagementsystem.Admin;

import com.student.app.studentmanagementsystem.student.StudentPanel;
import com.student.app.studentmanagementsystem.staffs.StaffPanel;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DashboardFrame extends JFrame {

    private static final Color BG      = new Color(15, 32, 65);
    private static final Color SIDEBAR = new Color(10, 22, 48);
    private static final Color ACCENT  = new Color(41, 182, 246);
    private static final Color CARD1   = new Color(41, 182, 246);
    private static final Color CARD2   = new Color(76, 175, 80);
    private static final Color CARD3   = new Color(255, 152, 0);
    private static final Color CARD4   = new Color(156, 39, 176);
    private static final Color FG      = Color.WHITE;
    private static final Color FG_SUB  = new Color(180, 200, 230);

    // Declare at class level so ALL methods can access them
    private CardLayout cardLayout;
    private JPanel     mainContent;
    private JLabel     clockLabel;

    public DashboardFrame() {
        setTitle("Student Management System - Dashboard");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(900, 600));
        initUI();
        startClock();
    }

    private void initUI() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(BG);

        // 1. Create CardLayout and mainContent FIRST
        cardLayout  = new CardLayout();
        mainContent = new JPanel(cardLayout);
        mainContent.setBackground(BG);

        // 2. Add panels to mainContent
        mainContent.add(buildHome(),        "HOME");
        mainContent.add(new StudentPanel(), "STUDENTS");
        mainContent.add(new StaffPanel(),   "STAFF");
        mainContent.add(buildReports(),     "REPORTS");

        // 3. Build sidebar AFTER mainContent is ready
        JPanel sidebar = buildSidebar();

        root.add(sidebar,     BorderLayout.WEST);
        root.add(mainContent, BorderLayout.CENTER);
        setContentPane(root);
    }

    // ── Sidebar ───────────────────────────────────────────────────────────────
    private JPanel buildSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setBackground(SIDEBAR);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setPreferredSize(new Dimension(220, 0));

        // Brand header
        JPanel brand = new JPanel();
        brand.setBackground(new Color(6, 15, 35));
        brand.setLayout(new BoxLayout(brand, BoxLayout.Y_AXIS));
        brand.setMaximumSize(new Dimension(220, 90));
        brand.setAlignmentX(LEFT_ALIGNMENT);
        brand.setBorder(new EmptyBorder(18, 20, 18, 20));

        JLabel brandIcon = new JLabel("SMS", SwingConstants.CENTER);
        brandIcon.setFont(new Font("Segoe UI", Font.BOLD, 28));
        brandIcon.setForeground(ACCENT);
        brandIcon.setAlignmentX(CENTER_ALIGNMENT);

        JLabel brandName = new JLabel("SMS Portal", SwingConstants.CENTER);
        brandName.setFont(new Font("Segoe UI", Font.BOLD, 15));
        brandName.setForeground(FG);
        brandName.setAlignmentX(CENTER_ALIGNMENT);

        brand.add(brandIcon);
        brand.add(brandName);
        sidebar.add(brand);
        sidebar.add(Box.createVerticalStrut(10));

        // Nav buttons
        String[][] navItems = {
            {"Dashboard", "HOME"},
            {"Students",  "STUDENTS"},
            {"Staff",     "STAFF"},
            {"Reports",   "REPORTS"}
        };

        ButtonGroup group = new ButtonGroup();
        boolean firstSelected = false;
        for (String[] item : navItems) {
            JToggleButton btn = navButton(item[0], item[1]);
            group.add(btn);
            sidebar.add(btn);
            sidebar.add(Box.createVerticalStrut(4));
            if (!firstSelected) {
                btn.setSelected(true);
                firstSelected = true;
            }
        }

        sidebar.add(Box.createVerticalGlue());

        // Clock label
        clockLabel = new JLabel("", SwingConstants.CENTER);
        clockLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        clockLabel.setForeground(FG_SUB);
        clockLabel.setAlignmentX(CENTER_ALIGNMENT);
        clockLabel.setBorder(new EmptyBorder(0, 0, 6, 0));
        sidebar.add(clockLabel);

        // Logout button
        JButton logout = new JButton("Logout");
        logout.setFont(new Font("Segoe UI", Font.BOLD, 13));
        logout.setForeground(new Color(255, 100, 100));
        logout.setBackground(new Color(6, 15, 35));
        logout.setBorderPainted(false);
        logout.setFocusPainted(false);
        logout.setAlignmentX(LEFT_ALIGNMENT);
        logout.setMaximumSize(new Dimension(220, 44));
        logout.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        logout.addActionListener(e -> {
            int c = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to logout?", "Confirm",
                JOptionPane.YES_NO_OPTION);
            if (c == JOptionPane.YES_OPTION) {
                dispose();
                new LoginFrame().setVisible(true);
            }
        });
        sidebar.add(logout);
        sidebar.add(Box.createVerticalStrut(12));

        return sidebar;
    }

    private JToggleButton navButton(String label, String card) {
        JToggleButton btn = new JToggleButton(label) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                                    RenderingHints.VALUE_ANTIALIAS_ON);
                if (isSelected()) {
                    g2.setColor(new Color(41, 182, 246, 40));
                    g2.fillRoundRect(4, 0, getWidth() - 8, getHeight(), 10, 10);
                    g2.setColor(ACCENT);
                    g2.fillRoundRect(0, 8, 4, getHeight() - 16, 4, 4);
                } else if (getModel().isRollover()) {
                    g2.setColor(new Color(255, 255, 255, 12));
                    g2.fillRoundRect(4, 0, getWidth() - 8, getHeight(), 10, 10);
                }
                super.paintComponent(g);
            }
        };
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btn.setForeground(FG_SUB);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setAlignmentX(LEFT_ALIGNMENT);
        btn.setMaximumSize(new Dimension(220, 46));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(0, 18, 0, 0));

        // Use ItemListener — fires after selection state is set
        btn.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                btn.setForeground(ACCENT);
                // cardLayout and mainContent are guaranteed non-null here
                cardLayout.show(mainContent, card);
            } else {
                btn.setForeground(FG_SUB);
            }
        });

        return btn;
    }

    // ── Dashboard Home ────────────────────────────────────────────────────────
    private JPanel buildHome() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(BG);
        p.setBorder(new EmptyBorder(24, 28, 24, 28));

        JLabel title = new JLabel("Dashboard Overview");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(FG);
        title.setBorder(new EmptyBorder(0, 0, 20, 0));
        p.add(title, BorderLayout.NORTH);

        DataManager dm = DataManager.getInstance();

        JPanel cards = new JPanel(new GridLayout(1, 4, 16, 0));
        cards.setBackground(BG);
        cards.add(statCard("Total Students", String.valueOf(dm.getStudents().size()),  CARD1));
        cards.add(statCard("Total Staff",    String.valueOf(dm.getStaffList().size()), CARD2));
        cards.add(statCard("Courses",        "6",                                      CARD3));
        cards.add(statCard("Departments",    "4",                                      CARD4));

        JPanel recent = buildRecentPanel();

        JPanel center = new JPanel(new BorderLayout(0, 20));
        center.setBackground(BG);
        center.add(cards,  BorderLayout.NORTH);
        center.add(recent, BorderLayout.CENTER);
        p.add(center, BorderLayout.CENTER);
        return p;
    }

    private JPanel statCard(String label, String value, Color color) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                                    RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setPaint(new GradientPaint(
                    0, 0, color.darker().darker(),
                    getWidth(), getHeight(), color));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 18, 18);
            }
        };
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(20, 20, 20, 20));
        card.setOpaque(false);

        JLabel valLbl = new JLabel(value);
        valLbl.setFont(new Font("Segoe UI", Font.BOLD, 36));
        valLbl.setForeground(Color.WHITE);

        JLabel nameLbl = new JLabel(label);
        nameLbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        nameLbl.setForeground(new Color(255, 255, 255, 200));

        JPanel left = new JPanel();
        left.setOpaque(false);
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.add(valLbl);
        left.add(nameLbl);
        card.add(left, BorderLayout.CENTER);
        return card;
    }

    private JPanel buildRecentPanel() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(new Color(25, 47, 90));
        p.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(41, 182, 246, 60), 1, true),
            new EmptyBorder(16, 16, 16, 16)));

        JLabel head = new JLabel("Recent Students");
        head.setFont(new Font("Segoe UI", Font.BOLD, 16));
        head.setForeground(FG);
        head.setBorder(new EmptyBorder(0, 0, 12, 0));
        p.add(head, BorderLayout.NORTH);

        String[] cols = {"ID","First Name","Last Name","Email","Course","GPA"};
        Object[][] data = DataManager.getInstance().getStudents().stream()
            .limit(5)
            .map(s -> new Object[]{
                s.getStudentId(), s.getFirstName(), s.getLastName(),
                s.getEmail(), s.getCourse(), s.getGpa()})
            .toArray(Object[][]::new);

        JTable table = new JTable(data, cols);
        styleTable(table);

        JScrollPane sp = new JScrollPane(table);
        sp.getViewport().setBackground(new Color(20, 38, 75));
        sp.setBorder(BorderFactory.createEmptyBorder());
        p.add(sp, BorderLayout.CENTER);
        return p;
    }

    // ── Reports ───────────────────────────────────────────────────────────────
    private JPanel buildReports() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(BG);
        p.setBorder(new EmptyBorder(24, 28, 24, 28));

        JLabel title = new JLabel("Reports & Statistics");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(FG);
        title.setBorder(new EmptyBorder(0, 0, 20, 0));
        p.add(title, BorderLayout.NORTH);

        DataManager dm = DataManager.getInstance();

        JTextArea area = new JTextArea();
        area.setBackground(new Color(20, 38, 75));
        area.setForeground(FG);
        area.setFont(new Font("Monospaced", Font.PLAIN, 14));
        area.setEditable(false);
        area.setBorder(new EmptyBorder(16, 16, 16, 16));

        StringBuilder sb = new StringBuilder();
        sb.append("=====================================================\n");
        sb.append("      STUDENT MANAGEMENT SYSTEM - REPORT            \n");
        sb.append("=====================================================\n\n");
        sb.append(String.format("  Total Students : %d%n", dm.getStudents().size()));
        sb.append(String.format("  Total Staff    : %d%n", dm.getStaffList().size()));
        double avg = dm.getStudents().stream().mapToDouble(s -> s.getGpa()).average().orElse(0);
        sb.append(String.format("  Average GPA    : %.2f%n%n", avg));
        sb.append("  Students by Course:\n");
        dm.getStudents().stream()
            .collect(java.util.stream.Collectors.groupingBy(
                s -> s.getCourse(),
                java.util.stream.Collectors.counting()))
            .forEach((course, count) ->
                sb.append(String.format("    %-25s : %d%n", course, count)));
        sb.append("\n  Staff by Department:\n");
        dm.getStaffList().stream()
            .collect(java.util.stream.Collectors.groupingBy(
                s -> s.getDepartment(),
                java.util.stream.Collectors.counting()))
            .forEach((dept, count) ->
                sb.append(String.format("    %-25s : %d%n", dept, count)));
        sb.append("\n=====================================================\n");
        area.setText(sb.toString());

        JScrollPane sp = new JScrollPane(area);
        sp.setBorder(BorderFactory.createLineBorder(new Color(41, 182, 246, 80), 1));
        p.add(sp, BorderLayout.CENTER);
        return p;
    }

    // ── Shared table style ────────────────────────────────────────────────────
    public static void styleTable(JTable t) {
        t.setBackground(new Color(20, 38, 75));
        t.setForeground(Color.WHITE);
        t.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        t.setRowHeight(28);
        t.setGridColor(new Color(41, 182, 246, 40));
        t.setSelectionBackground(new Color(41, 182, 246, 100));
        t.setSelectionForeground(Color.WHITE);
        t.getTableHeader().setBackground(new Color(10, 22, 48));
        t.getTableHeader().setForeground(new Color(41, 182, 246));
        t.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        t.setShowHorizontalLines(true);
        t.setShowVerticalLines(false);
    }

    // ── Clock ─────────────────────────────────────────────────────────────────
    private void startClock() {
        Timer t = new Timer(1000, e ->
            clockLabel.setText(LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("HH:mm:ss"))));
        t.start();
    }
}