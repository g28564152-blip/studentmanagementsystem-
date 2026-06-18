package com.student.app.studentmanagementsystem.staffs;

import com.student.app.studentmanagementsystem.Admin.DataManager;
import com.student.app.studentmanagementsystem.Admin.DashboardFrame;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StaffPanel extends JPanel {

    private static final Color BG     = new Color(15, 32, 65);
    private static final Color CARD   = new Color(25, 47, 90);
    private static final Color ACCENT = new Color(41, 182, 246);
    private static final Color GREEN  = new Color(76, 175, 80);
    private static final Color RED    = new Color(244, 67, 54);
    private static final Color ORANGE = new Color(255, 152, 0);
    private static final Color FG     = Color.WHITE;
    private static final Color FG_SUB = new Color(180, 200, 230);

    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField searchField;

    private static final String[] DEPARTMENTS = {
        "Computer Science", "Mathematics", "Physics", "Engineering",
        "Biology", "Administration", "Library", "Finance"
    };
    private static final String[] ROLES = {
        "Professor", "Associate Professor", "Lecturer",
        "Registrar", "Administrator", "Lab Technician", "Librarian"
    };
    private static final String[] GENDERS = {"Male", "Female", "Other"};

    public StaffPanel() {
        setBackground(BG);
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(24, 28, 24, 28));
        initUI();
        refreshTable(DataManager.getInstance().getStaffList());
    }

    private void initUI() {

        // ── Header ────────────────────────────────────────────────────────────
        JPanel header = new JPanel(new BorderLayout(12, 0));
        header.setBackground(BG);
        header.setBorder(new EmptyBorder(0, 0, 16, 0));

        JLabel title = new JLabel("Staff Management");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(FG);

        searchField = new JTextField();
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        searchField.setForeground(FG);
        searchField.setBackground(new Color(15, 32, 65));
        searchField.setCaretColor(ACCENT);
        searchField.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(ACCENT, 1, true),
                new EmptyBorder(6, 10, 6, 10)));
        searchField.setPreferredSize(new Dimension(240, 36));

        JButton searchBtn = makeButton("Search", ACCENT, new Color(10, 22, 48));
        JButton clearBtn  = makeButton("Clear",  FG_SUB, new Color(10, 22, 48));

        searchBtn.addActionListener(e -> doSearch());
        searchField.addActionListener(e -> doSearch());
        clearBtn.addActionListener(e -> {
            searchField.setText("");
            refreshTable(DataManager.getInstance().getStaffList());
        });

        JPanel searchBox = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        searchBox.setBackground(BG);
        searchBox.add(searchField);
        searchBox.add(searchBtn);
        searchBox.add(clearBtn);

        header.add(title,     BorderLayout.WEST);
        header.add(searchBox, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // ── Table ─────────────────────────────────────────────────────────────
        String[] cols = {"ID", "First Name", "Last Name", "Email",
                         "Phone", "Department", "Role", "Salary"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };

        table = new JTable(tableModel);
        DashboardFrame.styleTable(table);
        table.getColumnModel().getColumn(3).setPreferredWidth(160);
        table.getColumnModel().getColumn(5).setPreferredWidth(130);
        table.getColumnModel().getColumn(7).setPreferredWidth(80);

        JScrollPane sp = new JScrollPane(table);
        sp.getViewport().setBackground(new Color(20, 38, 75));
        sp.setBorder(BorderFactory.createLineBorder(
                new Color(41, 182, 246, 60), 1));

        // ── Action Buttons ────────────────────────────────────────────────────
        JButton addBtn  = makeButton("Add Staff",    GREEN,  Color.WHITE);
        JButton editBtn = makeButton("Edit Staff",   ORANGE, Color.WHITE);
        JButton delBtn  = makeButton("Delete",       RED,    Color.WHITE);
        JButton viewBtn = makeButton("View Details", ACCENT, new Color(10, 22, 48));

        addBtn.addActionListener(e  -> showStaffDialog(null));
        editBtn.addActionListener(e -> editSelected());
        delBtn.addActionListener(e  -> deleteSelected());
        viewBtn.addActionListener(e -> viewSelected());

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btnRow.setBackground(BG);
        btnRow.setBorder(new EmptyBorder(14, 0, 0, 0));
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

    // ── Button Factory ────────────────────────────────────────────────────────
    private JButton makeButton(String text, Color bg, Color fg) {
        JButton b = new JButton(text);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setForeground(fg);
        b.setBackground(bg);
        b.setOpaque(true);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(130, 34));
        return b;
    }

    // ── CRUD Operations ───────────────────────────────────────────────────────
    private void doSearch() {
        String q = searchField.getText().trim();
        if (q.isEmpty()) {
            refreshTable(DataManager.getInstance().getStaffList());
        } else {
            refreshTable(DataManager.getInstance().searchStaff(q));
        }
    }

    private void refreshTable(List<Staff> list) {
        tableModel.setRowCount(0);
        for (Staff s : list) {
            tableModel.addRow(s.toTableRow());
        }
    }

    private void editSelected() {
        int row = table.getSelectedRow();
        if (row < 0) { msg("Please select a staff member to edit."); return; }
        String id = (String) tableModel.getValueAt(row, 0);
        showStaffDialog(DataManager.getInstance().findStaffById(id));
    }

    private void deleteSelected() {
        int row = table.getSelectedRow();
        if (row < 0) { msg("Please select a staff member to delete."); return; }
        String id   = (String) tableModel.getValueAt(row, 0);
        String name = tableModel.getValueAt(row, 1) + " "
                    + tableModel.getValueAt(row, 2);
        int choice = JOptionPane.showConfirmDialog(this,
                "Delete staff member: " + name + "?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            DataManager.getInstance().deleteStaff(id);
            refreshTable(DataManager.getInstance().getStaffList());
        }
    }

    private void viewSelected() {
        int row = table.getSelectedRow();
        if (row < 0) { msg("Please select a staff member to view."); return; }
        String id = (String) tableModel.getValueAt(row, 0);
        Staff s = DataManager.getInstance().findStaffById(id);
        if (s == null) return;

        String info = String.format(
            "Staff ID     : %s\nName         : %s\nEmail        : %s\n"
          + "Phone        : %s\nDepartment   : %s\nRole         : %s\n"
          + "Gender       : %s\nSalary       : $%.2f",
            s.getStaffId(), s.getFullName(), s.getEmail(),
            s.getPhone(), s.getDepartment(), s.getRole(),
            s.getGender(), s.getSalary());

        JTextArea ta = new JTextArea(info);
        ta.setEditable(false);
        ta.setFont(new Font("Monospaced", Font.PLAIN, 13));
        ta.setBackground(CARD);
        ta.setForeground(FG);
        ta.setBorder(new EmptyBorder(12, 12, 12, 12));
        JOptionPane.showMessageDialog(this, ta,
            "Staff Details - " + s.getFullName(),
            JOptionPane.INFORMATION_MESSAGE);
    }

    // ── Add / Edit Dialog ─────────────────────────────────────────────────────
    private void showStaffDialog(Staff existing) {
        boolean isEdit = (existing != null);

        JDialog dlg = new JDialog(
            (Frame) SwingUtilities.getWindowAncestor(this),
            isEdit ? "Edit Staff" : "Add Staff", true);
        dlg.setSize(460, 520);
        dlg.setLocationRelativeTo(this);
        dlg.getContentPane().setBackground(CARD);
        dlg.setLayout(new BorderLayout());

        // ── Form ──────────────────────────────────────────────────────────────
        JPanel form = new JPanel(new GridLayout(0, 2, 10, 8));
        form.setBackground(CARD);
        form.setBorder(new EmptyBorder(20, 24, 10, 24));

        JTextField fFirst  = dlgField(isEdit ? existing.getFirstName() : "");
        JTextField fLast   = dlgField(isEdit ? existing.getLastName()  : "");
        JTextField fEmail  = dlgField(isEdit ? existing.getEmail()     : "");
        JTextField fPhone  = dlgField(isEdit ? existing.getPhone()     : "");
        JTextField fSalary = dlgField(isEdit
            ? String.valueOf((int) existing.getSalary()) : "");

        JComboBox<String> cbDept   = dlgCombo(DEPARTMENTS);
        JComboBox<String> cbRole   = dlgCombo(ROLES);
        JComboBox<String> cbGender = dlgCombo(GENDERS);

        if (isEdit) {
            cbDept.setSelectedItem(existing.getDepartment());
            cbRole.setSelectedItem(existing.getRole());
            cbGender.setSelectedItem(existing.getGender());
        }

        form.add(dlgLabel("First Name"));  form.add(fFirst);
        form.add(dlgLabel("Last Name"));   form.add(fLast);
        form.add(dlgLabel("Email"));       form.add(fEmail);
        form.add(dlgLabel("Phone"));       form.add(fPhone);
        form.add(dlgLabel("Salary"));      form.add(fSalary);
        form.add(dlgLabel("Department"));  form.add(cbDept);
        form.add(dlgLabel("Role"));        form.add(cbRole);
        form.add(dlgLabel("Gender"));      form.add(cbGender);

        // ── Dialog Buttons ────────────────────────────────────────────────────
        JButton saveBtn   = makeButton(isEdit ? "Update" : "Save",
                                       GREEN, Color.WHITE);
        JButton cancelBtn = makeButton("Cancel", new Color(100, 100, 120), FG);

        saveBtn.addActionListener(e -> {
            try {
                String fn = fFirst.getText().trim();
                String ln = fLast.getText().trim();
                if (fn.isEmpty() || ln.isEmpty()) {
                    throw new Exception("First and last name are required.");
                }
                double salary = Double.parseDouble(fSalary.getText().trim());
                if (salary < 0) {
                    throw new Exception("Salary must be 0 or more.");
                }

                String dept   = (String) cbDept.getSelectedItem();
                String role   = (String) cbRole.getSelectedItem();
                String gender = (String) cbGender.getSelectedItem();

                if (isEdit) {
                    Staff updated = new Staff(
                        existing.getStaffId(), fn, ln,
                        fEmail.getText().trim(), fPhone.getText().trim(),
                        dept, role, gender, salary);
                    DataManager.getInstance()
                        .updateStaff(existing.getStaffId(), updated);
                } else {
                    String newId = DataManager.getInstance().generateStaffId();
                    Staff s = new Staff(newId, fn, ln,
                        fEmail.getText().trim(), fPhone.getText().trim(),
                        dept, role, gender, salary);
                    DataManager.getInstance().addStaff(s);
                }
                refreshTable(DataManager.getInstance().getStaffList());
                dlg.dispose();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dlg,
                    "Please enter a valid salary number (e.g. 55000).",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dlg,
                    ex.getMessage(), "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelBtn.addActionListener(e -> dlg.dispose());

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        btnRow.setBackground(CARD);
        btnRow.setBorder(new EmptyBorder(8, 16, 16, 16));
        btnRow.add(cancelBtn);
        btnRow.add(saveBtn);

        dlg.add(form,   BorderLayout.CENTER);
        dlg.add(btnRow, BorderLayout.SOUTH);
        dlg.setVisible(true);
    }

    // ── Form Helpers ──────────────────────────────────────────────────────────
    private JLabel dlgLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.BOLD, 12));
        l.setForeground(FG_SUB);
        return l;
    }

    private JTextField dlgField(String text) {
        JTextField f = new JTextField(text);
        f.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        f.setForeground(FG);
        f.setBackground(new Color(15, 32, 65));
        f.setCaretColor(ACCENT);
        f.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(ACCENT, 1, true),
            new EmptyBorder(5, 8, 5, 8)));
        return f;
    }

    private JComboBox<String> dlgCombo(String[] items) {
        JComboBox<String> cb = new JComboBox<>(items);
        cb.setBackground(new Color(15, 32, 65));
        cb.setForeground(FG);
        cb.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        return cb;
    }

    private void msg(String text) {
        JOptionPane.showMessageDialog(this, text, "Info",
            JOptionPane.INFORMATION_MESSAGE);
    }
}