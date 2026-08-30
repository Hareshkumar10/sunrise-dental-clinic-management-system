package sunrise.dental.clinic.ui.dialog;

import java.awt.Color;

/** Administrator account-request approval design. */
public class AccountApprovalDialog extends javax.swing.JDialog {
    public AccountApprovalDialog(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        configureWorkflow();
        setSize(new java.awt.Dimension(820, 560));
        setLocationRelativeTo(parent);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        headerPanel = new javax.swing.JPanel();
        titleLabel = new javax.swing.JLabel("Account Requests");
        subtitleLabel =
                new javax.swing.JLabel("Review identity and requested role before granting access");
        bodyPanel = new javax.swing.JPanel();
        scrollPane = new javax.swing.JScrollPane();
        requestsTable =
                new javax.swing.JTable(
                        new Object[][] {
                            {
                                "REQ-031",
                                "Dr. Malith Perera",
                                "Dentist",
                                "malith@example.com",
                                "Pending"
                            },
                            {
                                "REQ-032",
                                "Sanduni Silva",
                                "Receptionist",
                                "sanduni@example.com",
                                "Pending"
                            },
                            {"REQ-033", "Ravindu Dias", "Cashier", "ravindu@example.com", "Pending"}
                        },
                        new String[] {
                            "Request", "Staff member", "Requested role", "Email", "Status"
                        });
        detailLabel =
                new javax.swing.JLabel(
                        "Selected request: Verify staff identity and assign the least-privileged"
                                + " suitable role.");
        roleLabel = new javax.swing.JLabel("Approved role");
        roleComboBox =
                new javax.swing.JComboBox<>(
                        new String[] {"Dentist", "Receptionist", "Cashier", "Administrator"});
        closeButton = new javax.swing.JButton("Close");
        rejectButton = new javax.swing.JButton("Reject");
        approveButton = new javax.swing.JButton("Approve account");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Account Requests | Sunrise Dental Clinic");
        setMinimumSize(new java.awt.Dimension(760, 500));
        headerPanel.setBackground(new Color(16, 63, 70));
        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 24));
        titleLabel.setForeground(Color.WHITE);
        subtitleLabel.setForeground(new Color(214, 230, 228));
        javax.swing.GroupLayout h = new javax.swing.GroupLayout(headerPanel);
        headerPanel.setLayout(h);
        h.setHorizontalGroup(
                h.createSequentialGroup()
                        .addGap(26)
                        .addGroup(
                                h.createParallelGroup()
                                        .addComponent(titleLabel)
                                        .addComponent(subtitleLabel))
                        .addGap(0, 0, Short.MAX_VALUE));
        h.setVerticalGroup(
                h.createSequentialGroup()
                        .addGap(20)
                        .addComponent(titleLabel)
                        .addGap(5)
                        .addComponent(subtitleLabel)
                        .addGap(20));
        bodyPanel.setBackground(Color.WHITE);
        requestsTable.setRowHeight(34);
        requestsTable.setEnabled(false);
        scrollPane.setViewportView(requestsTable);
        detailLabel.setForeground(new Color(99, 111, 112));
        roleLabel.setFont(new java.awt.Font("Segoe UI", 1, 13));
        closeButton.addActionListener(e -> dispose());
        secondary(closeButton);
        secondary(rejectButton);
        primary(approveButton);
        javax.swing.GroupLayout b = new javax.swing.GroupLayout(bodyPanel);
        bodyPanel.setLayout(b);
        b.setHorizontalGroup(
                b.createSequentialGroup()
                        .addGap(24)
                        .addGroup(
                                b.createParallelGroup()
                                        .addComponent(scrollPane)
                                        .addComponent(detailLabel)
                                        .addGroup(
                                                b.createSequentialGroup()
                                                        .addComponent(roleLabel)
                                                        .addGap(12)
                                                        .addComponent(roleComboBox, 170, 170, 170)
                                                        .addGap(0, 0, Short.MAX_VALUE)
                                                        .addComponent(closeButton, 90, 90, 90)
                                                        .addGap(10)
                                                        .addComponent(rejectButton, 90, 90, 90)
                                                        .addGap(10)
                                                        .addComponent(
                                                                approveButton, 135, 135, 135)))
                        .addGap(24));
        b.setVerticalGroup(
                b.createSequentialGroup()
                        .addGap(22)
                        .addComponent(scrollPane, 245, 245, 245)
                        .addGap(15)
                        .addComponent(detailLabel)
                        .addGap(18)
                        .addGroup(
                                b.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(roleLabel)
                                        .addComponent(roleComboBox, 38, 38, 38)
                                        .addComponent(closeButton, 38, 38, 38)
                                        .addComponent(rejectButton, 38, 38, 38)
                                        .addComponent(approveButton, 38, 38, 38))
                        .addGap(22));
        javax.swing.GroupLayout l = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(l);
        l.setHorizontalGroup(
                l.createParallelGroup().addComponent(headerPanel).addComponent(bodyPanel));
        l.setVerticalGroup(
                l.createSequentialGroup().addComponent(headerPanel).addComponent(bodyPanel));
        pack();
    }

    // </editor-fold>//GEN-END:initComponents
    private void configureWorkflow() {
        requestsTable.setEnabled(true);
        requestsTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        approveButton.addActionListener(e -> reviewSelected(true));
        rejectButton.addActionListener(e -> reviewSelected(false));
        refreshRequests();
    }

    private void refreshRequests() {
        javax.swing.table.DefaultTableModel model =
                new javax.swing.table.DefaultTableModel(
                        new String[] {
                            "Request", "Staff member", "Requested role", "Email", "Status"
                        },
                        0) {
                    public boolean isCellEditable(int r, int c) {
                        return false;
                    }
                };
        for (sunrise.dental.clinic.service.AccountService.Account a :
                sunrise.dental.clinic.service.AccountService.getInstance().getPendingAccounts())
            model.addRow(
                    new Object[] {
                        a.getId(), a.getFullName(), a.getRole(), a.getEmail(), "Pending"
                    });
        requestsTable.setModel(model);
        detailLabel.setText(
                model.getRowCount() == 0
                        ? "No pending account requests."
                        : "Select a request, verify the identity, then approve or reject it.");
        approveButton.setEnabled(model.getRowCount() > 0);
        rejectButton.setEnabled(model.getRowCount() > 0);
    }

    private void reviewSelected(boolean approve) {
        int row = requestsTable.getSelectedRow();
        if (row < 0) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Select an account request first.",
                    "No request selected",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        String id = requestsTable.getValueAt(row, 0).toString();
        String name = requestsTable.getValueAt(row, 1).toString();
        try {
            if (approve) {
                String role = (String) roleComboBox.getSelectedItem();
                sunrise.dental.clinic.service.AccountService.getInstance().approve(id, role);
                javax.swing.JOptionPane.showMessageDialog(
                        this,
                        name + " is now active as " + role + ".",
                        "Account approved",
                        javax.swing.JOptionPane.INFORMATION_MESSAGE);
            } else {
                int choice =
                        javax.swing.JOptionPane.showConfirmDialog(
                                this,
                                "Reject the account request for " + name + "?",
                                "Reject request",
                                javax.swing.JOptionPane.YES_NO_OPTION);
                if (choice != javax.swing.JOptionPane.YES_OPTION) return;
                sunrise.dental.clinic.service.AccountService.getInstance().reject(id);
                javax.swing.JOptionPane.showMessageDialog(
                        this,
                        "The account request for " + name + " was rejected.",
                        "Request rejected",
                        javax.swing.JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (IllegalStateException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Account review failed",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }
        refreshRequests();
    }

    private void primary(javax.swing.JButton b) {
        b.setBackground(new Color(239, 124, 69));
        b.setForeground(Color.WHITE);
        b.setBorderPainted(false);
    }

    private void secondary(javax.swing.JButton b) {
        b.setBackground(Color.WHITE);
        b.setForeground(new Color(16, 63, 70));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton approveButton, closeButton, rejectButton;
    private javax.swing.JPanel bodyPanel, headerPanel;
    private javax.swing.JLabel detailLabel, roleLabel, subtitleLabel, titleLabel;
    private javax.swing.JTable requestsTable;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JComboBox<String> roleComboBox;
    // End of variables declaration//GEN-END:variables
}
