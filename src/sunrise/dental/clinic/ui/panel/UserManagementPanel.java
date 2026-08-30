package sunrise.dental.clinic.ui.panel;

import java.awt.*;

/** Administrator user-management page design. */
public class UserManagementPanel extends javax.swing.JPanel {
    private java.util.List<sunrise.dental.clinic.service.AccountService.Account> accounts =
            java.util.List.of();

    public UserManagementPanel() {
        initComponents();
        setPreferredSize(sunrise.dental.clinic.ui.theme.UiConstants.PAGE_SIZE);
        reviewButton.addActionListener(e -> openApprovalDialog());
        clearButton.addActionListener(
                e -> {
                    searchField.setText("");
                    roleComboBox.setSelectedIndex(0);
                    refreshAccountData();
                });
        searchField.addActionListener(e -> refreshAccountData());
        roleComboBox.addActionListener(
                e -> {
                    if (usersTable != null) refreshAccountData();
                });
        deleteButton.addActionListener(e -> changeActive(false));
        statusButton.addActionListener(e -> changeActive(true));
        resetButton.addActionListener(e -> resetPassword());
        editButton.addActionListener(e -> editAccount());
        setupButton.addActionListener(e -> openClinicSetup());
        addButton.addActionListener(
                e -> {
                    new sunrise.dental.clinic.ui.frame.AccountRequestFrame().setVisible(true);
                });
        usersTable.getSelectionModel().addListSelectionListener(e -> updateButtons());
        refreshAccountData();
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        headerPanel = new javax.swing.JPanel();
        titleLabel = new javax.swing.JLabel("User Management");
        subtitleLabel =
                new javax.swing.JLabel("Approve staff access and manage roles and account status");
        addButton = new javax.swing.JButton("+ Add user");
        setupButton = new javax.swing.JButton("Clinic setup");
        pendingPanel = new javax.swing.JPanel();
        pendingLabel = new javax.swing.JLabel("Pending account requests");
        pendingCount = new javax.swing.JLabel("3 awaiting review");
        reviewButton = new javax.swing.JButton("Review");
        usersPanel = new javax.swing.JPanel();
        usersLabel = new javax.swing.JLabel("Staff accounts");
        searchField = new javax.swing.JTextField();
        roleComboBox =
                new javax.swing.JComboBox<>(
                        new String[] {
                            "All roles", "Administrator", "Receptionist", "Dentist", "Cashier"
                        });
        clearButton = new javax.swing.JButton("Clear");
        scrollPane = new javax.swing.JScrollPane();
        usersTable =
                new javax.swing.JTable(
                        new Object[][] {},
                        new String[] {
                            "User ID", "Username", "Staff member", "Role", "Status", "Last login"
                        });
        editButton = new javax.swing.JButton("Edit");
        statusButton = new javax.swing.JButton("Activate");
        resetButton = new javax.swing.JButton("Reset password");
        deleteButton = new javax.swing.JButton("Disable");
        setBackground(new Color(242, 246, 245));
        setMinimumSize(new Dimension(820, 600));
        headerPanel.setBackground(Color.WHITE);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 27));
        titleLabel.setForeground(new Color(16, 63, 70));
        subtitleLabel.setForeground(new Color(99, 111, 112));
        primary(addButton);
        secondary(setupButton);
        javax.swing.GroupLayout h = new javax.swing.GroupLayout(headerPanel);
        headerPanel.setLayout(h);
        h.setHorizontalGroup(
                h.createSequentialGroup()
                        .addGap(28)
                        .addGroup(
                                h.createParallelGroup()
                                        .addComponent(titleLabel)
                                        .addComponent(subtitleLabel))
                         .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(setupButton, 125, 125, 125)
                        .addGap(10)
                        .addComponent(addButton, 120, 120, 120)
                        .addGap(28));
        h.setVerticalGroup(
                h.createSequentialGroup()
                        .addGap(20)
                        .addGroup(
                                h.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                        .addGroup(
                                                h.createSequentialGroup()
                                                        .addComponent(titleLabel)
                                                        .addGap(6)
                                                        .addComponent(subtitleLabel))
                                        .addComponent(setupButton, 40, 40, 40)
                                        .addComponent(addButton, 40, 40, 40))
                        .addGap(20));
        pendingPanel.setBackground(new Color(255, 247, 242));
        pendingPanel.setBorder(
                javax.swing.BorderFactory.createMatteBorder(0, 4, 0, 0, new Color(239, 124, 69)));
        pendingLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        pendingLabel.setForeground(new Color(16, 63, 70));
        pendingCount.setForeground(new Color(99, 111, 112));
        secondary(reviewButton);
        javax.swing.GroupLayout p = new javax.swing.GroupLayout(pendingPanel);
        pendingPanel.setLayout(p);
        p.setHorizontalGroup(
                p.createSequentialGroup()
                        .addGap(18)
                        .addGroup(
                                p.createParallelGroup()
                                        .addComponent(pendingLabel)
                                        .addComponent(pendingCount))
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(reviewButton, 125, 125, 125)
                        .addGap(18));
        p.setVerticalGroup(
                p.createSequentialGroup()
                        .addGap(15)
                        .addGroup(
                                p.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                        .addGroup(
                                                p.createSequentialGroup()
                                                        .addComponent(pendingLabel)
                                                        .addGap(5)
                                                        .addComponent(pendingCount))
                                        .addComponent(reviewButton, 36, 36, 36))
                        .addGap(15));
        usersPanel.setBackground(Color.WHITE);
        usersLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        usersLabel.setForeground(new Color(16, 63, 70));
        searchField.setToolTipText("Search username or staff name");
        usersTable.setRowHeight(34);
        usersTable.setEnabled(true);
        scrollPane.setViewportView(usersTable);
        primary(editButton);
        secondary(statusButton);
        secondary(resetButton);
        secondary(clearButton);
        secondary(deleteButton);
        javax.swing.GroupLayout u = new javax.swing.GroupLayout(usersPanel);
        usersPanel.setLayout(u);
        u.setHorizontalGroup(
                u.createSequentialGroup()
                        .addGap(22)
                        .addGroup(
                                u.createParallelGroup()
                                        .addComponent(usersLabel)
                                        .addGroup(
                                                u.createSequentialGroup()
                                                        .addComponent(
                                                                searchField,
                                                                0,
                                                                340,
                                                                Short.MAX_VALUE)
                                                        .addGap(10)
                                                        .addComponent(roleComboBox, 0, 170, 170)
                                                        .addGap(10)
                                                        .addComponent(clearButton, 85, 85, 85))
                                        .addComponent(scrollPane)
                                        .addGroup(
                                                javax.swing.GroupLayout.Alignment.TRAILING,
                                                u.createSequentialGroup()
                                                        .addGap(0, 0, Short.MAX_VALUE)
                                                        .addComponent(deleteButton, 120, 120, 120)
                                                        .addGap(10)
                                                        .addComponent(resetButton, 125, 125, 125)
                                                        .addGap(10)
                                                        .addComponent(statusButton, 115, 115, 115)
                                                        .addGap(10)
                                                        .addComponent(editButton, 115, 115, 115)))
                        .addGap(22));
        u.setVerticalGroup(
                u.createSequentialGroup()
                        .addGap(18)
                        .addComponent(usersLabel)
                        .addGap(14)
                        .addGroup(
                                u.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(searchField, 38, 38, 38)
                                        .addComponent(roleComboBox, 38, 38, 38)
                                        .addComponent(clearButton, 38, 38, 38))
                        .addGap(15)
                        .addComponent(scrollPane, 0, 185, Short.MAX_VALUE)
                        .addGap(14)
                        .addGroup(
                                u.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(deleteButton, 36, 36, 36)
                                        .addComponent(resetButton, 36, 36, 36)
                                        .addComponent(statusButton, 36, 36, 36)
                                        .addComponent(editButton, 36, 36, 36))
                        .addGap(18));
        javax.swing.GroupLayout l = new javax.swing.GroupLayout(this);
        setLayout(l);
        l.setHorizontalGroup(
                l.createParallelGroup()
                        .addComponent(headerPanel)
                        .addGroup(
                                l.createSequentialGroup()
                                        .addGap(26)
                                        .addGroup(
                                                l.createParallelGroup()
                                                        .addComponent(pendingPanel)
                                                        .addComponent(usersPanel))
                                        .addGap(26)));
        l.setVerticalGroup(
                l.createSequentialGroup()
                        .addComponent(headerPanel, 94, 94, 94)
                        .addGap(22)
                        .addComponent(pendingPanel)
                        .addGap(20)
                        .addComponent(
                                usersPanel,
                                0,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                Short.MAX_VALUE)
                        .addGap(26));
    } // </editor-fold>//GEN-END:initComponents

    private void primary(javax.swing.JButton b) {
        b.setBackground(new Color(239, 124, 69));
        b.setForeground(Color.WHITE);
        b.setBorderPainted(false);
    }

    private void secondary(javax.swing.JButton b) {
        b.setBackground(Color.WHITE);
        b.setForeground(new Color(16, 63, 70));
    }

    private void openApprovalDialog() {
        java.awt.Window owner = javax.swing.SwingUtilities.getWindowAncestor(this);
        new sunrise.dental.clinic.ui.dialog.AccountApprovalDialog((java.awt.Frame) owner, true)
                .setVisible(true);
        refreshAccountData();
    }

    private void openClinicSetup() {
        java.awt.Window window = javax.swing.SwingUtilities.getWindowAncestor(this);
        if (window instanceof sunrise.dental.clinic.ui.frame.MainFrame) {
            ((sunrise.dental.clinic.ui.frame.MainFrame) window).showClinicSetup();
        }
    }

    private void refreshAccountData() {
        java.util.List<sunrise.dental.clinic.service.AccountService.Account> pending =
                sunrise.dental.clinic.service.AccountService.getInstance().getPendingAccounts();
        pendingCount.setText(pending.isEmpty() ? "No pending requests"
                : pending.size() + " awaiting review");
        javax.swing.table.DefaultTableModel model =
                new javax.swing.table.DefaultTableModel(
                        new String[] {
                            "User ID", "Username", "Staff member", "Role", "Status", "Last login"
                        },
                        0) {
                    public boolean isCellEditable(int r, int c) {
                        return false;
                    }
                };
        String term = searchField.getText().trim().toLowerCase(java.util.Locale.ROOT),
                role = roleComboBox.getSelectedItem().toString();
        accounts = new java.util.ArrayList<>();
        for (sunrise.dental.clinic.service.AccountService.Account a :
                sunrise.dental.clinic.service.AccountService.getInstance().getAccounts())
            if ((term.isEmpty()
                            || a.getUsername().toLowerCase().contains(term)
                            || a.getFullName().toLowerCase().contains(term))
                    && ("All roles".equals(role) || role.equals(a.getRole()))) {
                accounts.add(a);
                model.addRow(
                        new Object[] {
                            a.getId(),
                            a.getUsername(),
                            a.getFullName(),
                            a.getRole(),
                            formatStatus(a.getStatus()),
                            "—"
                        });
            }
        usersTable.setModel(model);
        usersLabel.setText(accounts.isEmpty() ? "No staff accounts found"
                : accounts.size() + " staff account(s)");
        updateButtons();
    }

    private sunrise.dental.clinic.service.AccountService.Account selected() {
        int row = usersTable.getSelectedRow();
        if (row < 0) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Select a staff account first.",
                    "No account selected",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            return null;
        }
        return accounts.get(row);
    }

    private void changeActive(boolean active) {
        sunrise.dental.clinic.service.AccountService.Account a = selected();
        if (a == null) {
            return;
        }
        if (!sunrise.dental.clinic.ui.util.UiActions.confirm(
                this,
                active ? "Activate account?" : "Disable account?",
                active
                        ? "The staff member will regain application access."
                        : "The staff member will no longer be able to sign in.",
                active ? "Activate" : "Disable")) {
            return;
        }
        try {
            sunrise.dental.clinic.service.AccountService.getInstance().setAccountActive(a, active);
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    a.getUsername()
                            + " was "
                            + (active ? "activated" : "disabled")
                            + " successfully.",
                    "Account updated",
                    javax.swing.JOptionPane.INFORMATION_MESSAGE);
            refreshAccountData();
        } catch (IllegalStateException e) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Account not changed",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetPassword() {
        sunrise.dental.clinic.service.AccountService.Account a = selected();
        if (a == null) {
            return;
        }
        String password = "Welcome@123";
        if (!sunrise.dental.clinic.ui.util.UiActions.confirm(
                this,
                "Reset password?",
                "Set a temporary password for "
                        + a.getUsername()
                        + ". The temporary password is "
                        + password,
                "Reset password")) {
            return;
        }
        try {
            sunrise.dental.clinic.service.AccountService.getInstance().resetPassword(a, password);
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Temporary password: " + password,
                    "Password reset",
                    javax.swing.JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalStateException e) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Password not reset",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editAccount() {
        sunrise.dental.clinic.service.AccountService.Account a = selected();
        if (a == null) {
            return;
        }
        javax.swing.JTextField name = new javax.swing.JTextField(a.getFullName());
        javax.swing.JComboBox<String> role =
                new javax.swing.JComboBox<>(new String[] {"Receptionist", "Dentist", "Cashier"});
        role.setSelectedItem(a.getRole());
        if (javax.swing.JOptionPane.showConfirmDialog(
                        this,
                        new Object[] {"Staff name:", name, "Role:", role},
                        "Edit account",
                        javax.swing.JOptionPane.OK_CANCEL_OPTION)
                != javax.swing.JOptionPane.OK_OPTION) {
            return;
        }
        try {
            sunrise.dental.clinic.service.AccountService.getInstance()
                    .updateAccount(a, name.getText(), role.getSelectedItem().toString());
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    a.getUsername() + " was updated successfully.",
                    "Account updated",
                    javax.swing.JOptionPane.INFORMATION_MESSAGE);
            refreshAccountData();
        } catch (IllegalStateException e) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Account not updated",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateButtons() {
        boolean selected = usersTable != null && usersTable.getSelectedRow() >= 0;
        if (editButton != null) {
            editButton.setEnabled(selected);
            statusButton.setEnabled(selected);
            resetButton.setEnabled(selected);
            deleteButton.setEnabled(selected);
        }
    }

    private String formatStatus(sunrise.dental.clinic.service.AccountService.Status status) {
        String value = status.name().toLowerCase(java.util.Locale.ROOT);
        return Character.toUpperCase(value.charAt(0)) + value.substring(1);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addButton,
            setupButton,
            clearButton,
            deleteButton,
            editButton,
            resetButton,
            reviewButton,
            statusButton;
    private javax.swing.JPanel headerPanel, pendingPanel, usersPanel;
    private javax.swing.JLabel pendingCount, pendingLabel, subtitleLabel, titleLabel, usersLabel;
    private javax.swing.JComboBox<String> roleComboBox;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JTextField searchField;
    private javax.swing.JTable usersTable;
    // End of variables declaration//GEN-END:variables
}
