package sunrise.dental.clinic.ui.dialog;

import java.awt.Color;

/** Reusable confirmation design for cancellation, logout, and status changes. */
public class ConfirmationDialog extends javax.swing.JDialog {
    private boolean confirmed;

    public ConfirmationDialog(
            java.awt.Frame parent, String title, String message, String confirmText) {
        super(parent, true);
        initComponents();
        titleLabel.setText(title);
        messageLabel.setText("<html><body style='width:320px'>" + message + "</body></html>");
        confirmButton.setText(confirmText);
        setSize(Math.max(getWidth(), 520), Math.max(getHeight(), 230));
        setLocationRelativeTo(parent);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        contentPanel = new javax.swing.JPanel();
        iconLabel = new javax.swing.JLabel("!");
        titleLabel = new javax.swing.JLabel("Confirm action");
        messageLabel = new javax.swing.JLabel("Are you sure you want to continue?");
        cancelButton = new javax.swing.JButton("Keep current");
        confirmButton = new javax.swing.JButton("Confirm");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Confirmation");
        setResizable(false);
        contentPanel.setBackground(Color.WHITE);
        iconLabel.setFont(new java.awt.Font("Segoe UI", 1, 28));
        iconLabel.setForeground(new Color(239, 124, 69));
        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 20));
        titleLabel.setForeground(new Color(16, 63, 70));
        messageLabel.setForeground(new Color(75, 86, 88));
        cancelButton.setBackground(Color.WHITE);
        confirmButton.setBackground(new Color(239, 124, 69));
        confirmButton.setForeground(Color.WHITE);
        confirmButton.setBorderPainted(false);
        cancelButton.addActionListener(e -> dispose());
        confirmButton.addActionListener(
                e -> {
                    confirmed = true;
                    dispose();
                });
        javax.swing.GroupLayout c = new javax.swing.GroupLayout(contentPanel);
        contentPanel.setLayout(c);
        c.setHorizontalGroup(
                c.createSequentialGroup()
                        .addGap(24)
                        .addComponent(iconLabel, 40, 40, 40)
                        .addGap(16)
                        .addGroup(
                                c.createParallelGroup()
                                        .addComponent(titleLabel)
                                        .addComponent(messageLabel)
                                        .addGroup(
                                                javax.swing.GroupLayout.Alignment.TRAILING,
                                                c.createSequentialGroup()
                                                        .addGap(0, 0, Short.MAX_VALUE)
                                                        .addComponent(cancelButton, 110, 110, 110)
                                                        .addGap(10)
                                                        .addComponent(
                                                                confirmButton, 105, 105, 105)))
                        .addGap(24));
        c.setVerticalGroup(
                c.createSequentialGroup()
                        .addGap(26)
                        .addGroup(
                                c.createParallelGroup()
                                        .addComponent(iconLabel)
                                        .addGroup(
                                                c.createSequentialGroup()
                                                        .addComponent(titleLabel)
                                                        .addGap(10)
                                                        .addComponent(messageLabel)))
                        .addGap(24)
                        .addGroup(
                                c.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(cancelButton, 38, 38, 38)
                                        .addComponent(confirmButton, 38, 38, 38))
                        .addGap(24));
        javax.swing.GroupLayout l = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(l);
        l.setHorizontalGroup(l.createParallelGroup().addComponent(contentPanel));
        l.setVerticalGroup(l.createParallelGroup().addComponent(contentPanel));
        pack();
    }

    // </editor-fold>//GEN-END:initComponents
    public boolean isConfirmed() {
        return confirmed;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton cancelButton, confirmButton;
    private javax.swing.JPanel contentPanel;
    private javax.swing.JLabel iconLabel, messageLabel, titleLabel;
    // End of variables declaration//GEN-END:variables
}
