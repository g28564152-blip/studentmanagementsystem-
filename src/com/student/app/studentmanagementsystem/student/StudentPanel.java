package com.student.app.studentmanagementsystem.student;

import com.student.app.studentmanagementsystem.Admin.DataManager;
import com.student.app.studentmanagementsystem.Admin.DashboardFrame;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class StudentPanel extends JPanel {

    private static final Color BG      = new Color(15, 32, 65);
    private static final Color CARD    = new Color(25, 47, 90);
    private static final Color ACCENT  = new Color(41, 182, 246);
    private static final Color GREEN   = new Color(76, 175, 80);
    private static final Color RED     = new Color(244, 67, 54);
    private static final Color ORANGE  = new Color(255, 152, 0);
    private static final Color FG      = Color.WHITE;
    private static final Color FG_SUB  = new Color(180, 200, 230);

    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField searchField;

    private static final String[] COURSES = {
        "Computer Science","Mathematics","Physics","Engineering","Biology","Chemistry","Literature","Business"
    };
    private static final String[] GENDERS = {"Male","Female","Other"};

    public StudentPanel() {
        setBackground(BG);
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(24, 28, 24, 28));
        initUI();
        refreshTable(DataManager.getInstance().getStudents());
    }

    private void initUI() {
        // Header row
        JPanel header = new JPanel(new BorderLayout(12, 0));
        header.setBackground(BG);
        header.setBorder(new EmptyBorder(0, 0, 16, 0));

        JLabel title = new JLabel("👨‍🎓  Student Management");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(FG);

        // Search
        searchField = styledField("");
        searchField.setPreferredSize(new Dimension(260, 36));
        searchField.putClientProperty("placeholder", "Search students...");
        JButton searchBtn = actionButton("🔍 Search", ACCENT, new Color(10,22,48));
        searchBtn.addActionListener(e -> doSearch());
        searchField.addActionListener(e -> doSearch());

        JPanel searchBox = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        searchBox.setBackground(BG);
        searchBox.add(searchField);
        searchBox.add(searchBtn);
        JButton clearBtn = actionButton("Clear", FG_SUB, new Color(10,22,48));
        clearBtn.addActionListener(e -> {
            searchField.setText("");
            refreshTable(DataManager.getInstance().getStudents());
        });
        searchBox.add(clearBtn);

        header.add(title,     BorderLayout.WEST);
        header.add(searchBox, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // Table
        String[] cols = {"ID","First Name","Last Name","Email","Phone","Course","GPA"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        DashboardFrame.styleTable(table);
        table.getColumnModel().getColumn(0).setPreferredWidth(70);
        table.getColumnModel().getColumn(3).setPreferredWidth(180);
        table.getColumnModel().getColumn(5).setPreferredWidth(150);
        table.getColumnModel().getColumn(6).setPreferredWidth(50);

        JScrollPane sp = new JScrollPane(table);
        sp.getViewport().setBackground(new Color(20,38,75));
        sp.setBackground(CARD);
        sp.setBorder(BorderFactory.createLineBorder(new Color(41,182,246,60),1));

        // Buttons
        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btnRow.setBackground(BG);
        btnRow.setBorder(new EmptyBorder(14, 0, 0, 0));

        JButton addBtn  = actionButton("➕ Add Student",    GREEN, Color.WHITE);
        JButton editBtn = actionButton("✏️ Edit Student",   ORANGE, Color.WHITE);
        JButton delBtn  = actionButton("🗑️ Delete",         RED,    Color.WHITE);
        JButton viewBtn = actionButton("👁️ View Details",   ACCENT, new Color(10,22,48));

        addBtn.addActionListener(e  -> showStudentDialog(null));
        editBtn.addActionListener(e -> editSelected());
        delBtn.addActionListener(e  -> deleteSelected());
        viewBtn.addActionListener(e -> viewSelected());

        btnRow.add(addBtn);
        btnRow.add(editBtn);
        btnRow.add(delBtn);
        btnRow.add(viewBtn);

        JPanel center = new JPanel(new BorderLayout());
        center.setBackground(BG);
        center.add(sp,     BorderLayout.CENTER);
        center.add(btnRow, BorderLayout.SOUTH);
        add(center, BorderLayout.CENTER);
    }

    // ── CRUD ──────────────────────────────────────────────────────────────────
    private void doSearch() {
        String q = searchField.getText().trim();
        if (q.isEmpty()) refreshTable(DataManager.getInstance().getStudents());
        else refreshTable(DataManager.getInstance().searchStudents(q));
    }

    private void refreshTable(List<Student> list) {
        tableModel.setRowCount(0);
        for (Student s : list) tableModel.addRow(s.toTableRow());
    }

    private void editSelected() {
        int row = table.getSelectedRow();
        if (row < 0) { msg("Select a student to edit."); return; }
        String id = (String) tableModel.getValueAt(row, 0);
        showStudentDialog(DataManager.getInstance().findStudentById(id));
    }

    private void deleteSelected() {
        int row = table.getSelectedRow();
        if (row < 0) { msg("Select a student to delete."); return; }
        String id   = (String) tableModel.getValueAt(row, 0);
        String name = tableModel.getValueAt(row,1) + " " + tableModel.getValueAt(row,2);
        int c = JOptionPane.showConfirmDialog(this,
            "Delete student " + name + "?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (c == JOptionPane.YES_OPTION) {
            DataManager.getInstance().deleteStudent(id);
            refreshTable(DataManager.getInstance().getStudents());
        }
    }

    private void viewSelected() {
        int row = table.getSelectedRow();
        if (row < 0) { msg("Select a student to view."); return; }
        String id = (String) tableModel.getValueAt(row, 0);
        Student s = DataManager.getInstance().findStudentById(id);
        if (s == null) return;
        String info = String.format(
            "Student ID   : %s%nName         : %s%nEmail        : %s%nPhone        : %s%nCourse       : %s%nGender       : %s%nDate of Birth: %s%nAddress      : %s%nGPA          : %.2f",
            s.getStudentId(), s.getFullName(), s.getEmail(), s.getPhone(),
            s.getCourse(), s.getGender(), s.getDob(), s.getAddress(), s.getGpa());
        JTextArea ta = new JTextArea(info);
        ta.setEditable(false);
        ta.setFont(new Font("Monospaced", Font.PLAIN, 13));
        ta.setBackground(CARD);
        ta.setForeground(FG);
        ta.setBorder(new EmptyBorder(12,12,12,12));
        JOptionPane.showMessageDialog(this, ta, "Student Details – " + s.getFullName(), JOptionPane.INFORMATION_MESSAGE);
    }

    // ── Add / Edit Dialog ─────────────────────────────────────────────────────
    private void showStudentDialog(Student existing) {
        boolean isEdit = existing != null;
        JDialog dlg = new JDialog((Frame) SwingUtilities.getWindowAncestor(this),
            isEdit ? "Edit Student" : "Add Student", true);
        dlg.setSize(500, 580);
        dlg.setLocationRelativeTo(this);
        dlg.getContentPane().setBackground(CARD);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(CARD);
        form.setBorder(new EmptyBorder(20, 24, 16, 24));

        GridBagConstraints gc = new GridBagConstraints();
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.insets = new Insets(5, 4, 5, 4);
        gc.weightx = 1;

        JTextField fFirstName = dlgField(isEdit ? existing.getFirstName() : "");
        JTextField fLastName  = dlgField(isEdit ? existing.getLastName()  : "");
        JTextField fEmail     = dlgField(isEdit ? existing.getEmail()     : "");
        JTextField fPhone     = dlgField(isEdit ? existing.getPhone()     : "");
        JTextField fDob       = dlgField(isEdit ? existing.getDob()       : "YYYY-MM-DD");
        JTextField fAddress   = dlgField(isEdit ? existing.getAddress()   : "");
        JTextField fGpa       = dlgField(isEdit ? String.valueOf(existing.getGpa()) : "");

        JComboBox<String> cbCourse = new JComboBox<>(COURSES);
        JComboBox<String> cbGender = new JComboBox<>(GENDERS);
        styleCombo(cbCourse);
        styleCombo(cbGender);
        if (isEdit) {
            cbCourse.setSelectedItem(existing.getCourse());
            cbGender.setSelectedItem(existing.getGender());
        }

        String[][] rows = {
            {"First Name",""},{"Last Name",""}, {"Email",""},
            {"Phone",""},{"Date of Birth","YYYY-MM-DD"},{"Address",""},{"GPA",""}
        };
        Component[] comps = {fFirstName, fLastName, fEmail, fPhone, fDob, fAddress, fGpa};

        for (int i = 0; i < comps.length; i++) {
            gc.gridy = i*2;    gc.gridx = 0; form.add(dlgLabel(rows[i][0]), gc);
            gc.gridy = i*2+1;               form.add(comps[i], gc);
        }
        int n = comps.length;
        gc.gridy = n*2;   form.add(dlgLabel("Course"), gc);
        gc.gridy = n*2+1; form.add(cbCourse, gc);
        gc.gridy = n*2+2; form.add(dlgLabel("Gender"), gc);
        gc.gridy = n*2+3; form.add(cbGender, gc);

        JButton saveBtn = actionButton(isEdit ? "💾 Update" : "💾 Save", GREEN, Color.WHITE);
        saveBtn.addActionListener(e -> {
            try {
                String fn = fFirstName.getText().trim(), ln = fLastName.getText().trim();
                if (fn.isEmpty() || ln.isEmpty()) throw new Exception("First and last name are required.");
                double gpa = Double.parseDouble(fGpa.getText().trim());
                if (gpa < 0 || gpa > 4.0) throw new Exception("GPA must be 0.0 – 4.0");

                if (isEdit) {
                    Student updated = new Student(existing.getStudentId(), fn, ln,
                        fEmail.getText().trim(), fPhone.getText().trim(),
                        (String) cbCourse.getSelectedItem(),
                        (String) cbGender.getSelectedItem(),
                        fDob.getText().trim(), fAddress.getText().trim(), gpa);
                    DataManager.getInstance().updateStudent(existing.getStudentId(), updated);
                } else {
                    String newId = DataManager.getInstance().generateStudentId();
                    Student s = new Student(newId, fn, ln,
                        fEmail.getText().trim(), fPhone.getText().trim(),
                        (String) cbCourse.getSelectedItem(),
                        (String) cbGender.getSelectedItem(),
                        fDob.getText().trim(), fAddress.getText().trim(), gpa);
                    DataManager.getInstance().addStudent(s);
                }
                refreshTable(DataManager.getInstance().getStudents());
                dlg.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dlg,"Enter a valid GPA (e.g. 3.5)","Error",JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dlg, ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton cancelBtn = actionButton("Cancel", FG_SUB, new Color(10,22,48));
        cancelBtn.addActionListener(e -> dlg.dispose());

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        btnRow.setBackground(CARD);
        btnRow.setBorder(new EmptyBorder(8,16,16,16));
        btnRow.add(cancelBtn);
        btnRow.add(saveBtn);

        JScrollPane scrollForm = new JScrollPane(form);
        scrollForm.setBackground(CARD);
        scrollForm.getViewport().setBackground(CARD);
        scrollForm.setBorder(BorderFactory.createEmptyBorder());

        dlg.setLayout(new BorderLayout());
        dlg.add(scrollForm, BorderLayout.CENTER);
        dlg.add(btnRow, BorderLayout.SOUTH);
        dlg.setVisible(true);
    }

    // ── Helpers ───────────────────────────────────────────────────────────────
    private void msg(String s) {
        JOptionPane.showMessageDialog(this, s, "Info", JOptionPane.INFORMATION_MESSAGE);
    }

    private JTextField styledField(String text) {
        JTextField f = new JTextField(text);
        f.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        f.setForeground(FG); f.setBackground(new Color(15,32,65)); f.setCaretColor(ACCENT);
        f.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(ACCENT,1,true), new EmptyBorder(6,10,6,10)));
        return f;
    }

    private JTextField dlgField(String text) {
        JTextField f = styledField(text);
        f.setPreferredSize(new Dimension(400, 34));
        return f;
    }

    private JLabel dlgLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.BOLD, 12));
        l.setForeground(FG_SUB);
        return l;
    }

    private void styleCombo(JComboBox<String> cb) {
        cb.setBackground(new Color(15,32,65));
        cb.setForeground(FG);
        cb.setFont(new Font("Segoe UI", Font.PLAIN, 13));
    }

    static JButton actionButton(String text, Color bg, Color fg) {
        JButton b = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isRollover() ? bg.brighter() : bg);
                g2.fillRoundRect(0,0,getWidth(),getHeight(),10,10);
                super.paintComponent(g);
            }
        };
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setForeground(fg);
        b.setContentAreaFilled(false); b.setBorderPainted(false); b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(b.getPreferredSize().width + 24, 34));
        return b;
    }
}
