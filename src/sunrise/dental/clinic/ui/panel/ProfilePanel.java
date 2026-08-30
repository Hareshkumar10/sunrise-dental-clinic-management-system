package sunrise.dental.clinic.ui.panel;

import sunrise.dental.clinic.service.AccountService;
import sunrise.dental.clinic.service.SessionContext;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/** Displays the signed-in account and provides a basic change-password form. */
public final class ProfilePanel extends JPanel {
    public ProfilePanel() {
        initComponents();
        fullNameField.setText(value(SessionContext.getFullName()));
        usernameField.setText(value(SessionContext.getUsername()));
        emailField.setText(value(SessionContext.getEmail()));
        roleField.setText(value(SessionContext.getRole()));
        clearButton.addActionListener(event -> clearPasswords());
        changeButton.addActionListener(event -> changePassword());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        titleLabel = new javax.swing.JLabel(); subtitleLabel = new javax.swing.JLabel(); formPanel = new javax.swing.JPanel();
        fullNameLabel = new javax.swing.JLabel(); fullNameField = new javax.swing.JTextField(); usernameLabel = new javax.swing.JLabel(); usernameField = new javax.swing.JTextField();
        emailLabel = new javax.swing.JLabel(); emailField = new javax.swing.JTextField(); roleLabel = new javax.swing.JLabel(); roleField = new javax.swing.JTextField();
        passwordHeading = new javax.swing.JLabel(); currentLabel = new javax.swing.JLabel(); currentPasswordField = new javax.swing.JPasswordField(); newLabel = new javax.swing.JLabel(); newPasswordField = new javax.swing.JPasswordField(); confirmLabel = new javax.swing.JLabel(); confirmPasswordField = new javax.swing.JPasswordField();
        noteLabel = new javax.swing.JLabel(); clearButton = new javax.swing.JButton(); changeButton = new javax.swing.JButton();
        setBackground(new Color(242, 246, 245)); setBorder(javax.swing.BorderFactory.createEmptyBorder(28, 32, 28, 32));
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26)); titleLabel.setForeground(new Color(16, 63, 70)); titleLabel.setText("My Profile");
        subtitleLabel.setForeground(new Color(90, 105, 106)); subtitleLabel.setText("View your account details and change your password");
        formPanel.setBackground(Color.WHITE); formPanel.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new Color(218,226,225)),javax.swing.BorderFactory.createEmptyBorder(22,28,22,28)));
        fullNameLabel.setText("Full name"); usernameLabel.setText("Username"); emailLabel.setText("Email"); roleLabel.setText("Role"); currentLabel.setText("Current password *"); newLabel.setText("New password *"); confirmLabel.setText("Confirm password *");
        fullNameField.setEditable(false); usernameField.setEditable(false); emailField.setEditable(false); roleField.setEditable(false);
        passwordHeading.setFont(new Font("Segoe UI",Font.BOLD,17)); passwordHeading.setText("Change password"); noteLabel.setForeground(new Color(90,105,106)); noteLabel.setText("Use at least 8 characters with upper case, lower case and a number."); clearButton.setText("Clear"); changeButton.setText("Change password");
        javax.swing.GroupLayout f=new javax.swing.GroupLayout(formPanel); formPanel.setLayout(f);
        f.setHorizontalGroup(f.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(f.createSequentialGroup().addGroup(f.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(fullNameLabel).addComponent(usernameLabel).addComponent(emailLabel).addComponent(roleLabel).addComponent(currentLabel).addComponent(newLabel).addComponent(confirmLabel)).addGap(18).addGroup(f.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(fullNameField,250,250,Short.MAX_VALUE).addComponent(usernameField).addComponent(emailField).addComponent(roleField).addComponent(currentPasswordField).addComponent(newPasswordField).addComponent(confirmPasswordField))).addComponent(passwordHeading).addComponent(noteLabel).addGroup(javax.swing.GroupLayout.Alignment.TRAILING,f.createSequentialGroup().addComponent(clearButton).addGap(8).addComponent(changeButton)));
        f.setVerticalGroup(f.createSequentialGroup().addGroup(f.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(fullNameLabel).addComponent(fullNameField,34,34,34)).addGap(8).addGroup(f.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(usernameLabel).addComponent(usernameField,34,34,34)).addGap(8).addGroup(f.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(emailLabel).addComponent(emailField,34,34,34)).addGap(8).addGroup(f.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(roleLabel).addComponent(roleField,34,34,34)).addGap(14).addComponent(passwordHeading).addGap(10).addGroup(f.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(currentLabel).addComponent(currentPasswordField,34,34,34)).addGap(8).addGroup(f.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(newLabel).addComponent(newPasswordField,34,34,34)).addGap(8).addGroup(f.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(confirmLabel).addComponent(confirmPasswordField,34,34,34)).addGap(10).addComponent(noteLabel).addGap(14).addGroup(f.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(clearButton).addComponent(changeButton)));
        javax.swing.GroupLayout layout=new javax.swing.GroupLayout(this); setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(titleLabel).addComponent(subtitleLabel).addGroup(layout.createSequentialGroup().addGap(190).addComponent(formPanel,420,420,420).addContainerGap(190,Short.MAX_VALUE)));
        layout.setVerticalGroup(layout.createSequentialGroup().addComponent(titleLabel).addGap(4).addComponent(subtitleLabel).addGap(45).addComponent(formPanel,450,450,450).addContainerGap(40,Short.MAX_VALUE));
    }// </editor-fold>//GEN-END:initComponents

    private void changePassword() {
        try {
            String current = new String(currentPasswordField.getPassword());
            String next = new String(newPasswordField.getPassword());
            String confirmation = new String(confirmPasswordField.getPassword());
            AccountService.getInstance().changeCurrentPassword(current, next, confirmation);
            JOptionPane.showMessageDialog(this, "Password changed successfully.",
                    "Password changed", JOptionPane.INFORMATION_MESSAGE);
            clearPasswords();
        } catch (IllegalArgumentException | IllegalStateException exception) {
            JOptionPane.showMessageDialog(this, exception.getMessage(),
                    "Password not changed", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearPasswords() {
        currentPasswordField.setText("");
        newPasswordField.setText("");
        confirmPasswordField.setText("");
        currentPasswordField.requestFocusInWindow();
    }

    private String value(String text) { return text == null ? "" : text; }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton changeButton, clearButton; private javax.swing.JLabel confirmLabel, currentLabel, emailLabel, fullNameLabel, newLabel, noteLabel, passwordHeading, roleLabel, subtitleLabel, titleLabel, usernameLabel; private javax.swing.JPasswordField confirmPasswordField, currentPasswordField, newPasswordField; private javax.swing.JTextField emailField, fullNameField, roleField, usernameField; private javax.swing.JPanel formPanel;
    // End of variables declaration//GEN-END:variables
}
