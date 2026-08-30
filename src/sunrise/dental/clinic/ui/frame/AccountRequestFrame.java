package sunrise.dental.clinic.ui.frame;

import java.awt.Color;

import javax.swing.JOptionPane;

/** Account-request design for new clinic staff members. */
public class AccountRequestFrame extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(AccountRequestFrame.class.getName());

    public AccountRequestFrame() {
        initComponents();
        setSize(sunrise.dental.clinic.ui.theme.UiConstants.MAIN_FRAME_SIZE);
        setLocationRelativeTo(null);
        getRootPane().setDefaultButton(requestButton);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        backgroundPanel = new javax.swing.JPanel();
        brandPanel = new javax.swing.JPanel();
        clinicLabel = new javax.swing.JLabel();
        titleLabel = new javax.swing.JLabel();
        messageLabel = new javax.swing.JLabel();
        noteLabel = new javax.swing.JLabel();
        formPanel = new javax.swing.JPanel();
        headingLabel = new javax.swing.JLabel();
        instructionLabel = new javax.swing.JLabel();
        fullNameLabel = new javax.swing.JLabel();
        fullNameField = new javax.swing.JTextField();
        usernameLabel = new javax.swing.JLabel();
        usernameField = new javax.swing.JTextField();
        emailLabel = new javax.swing.JLabel();
        emailField = new javax.swing.JTextField();
        roleLabel = new javax.swing.JLabel();
        roleComboBox = new javax.swing.JComboBox<>();
        passwordLabel = new javax.swing.JLabel();
        passwordField = new javax.swing.JPasswordField();
        confirmLabel = new javax.swing.JLabel();
        confirmPasswordField = new javax.swing.JPasswordField();
        requestButton = new javax.swing.JButton();
        backButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Request Account | Sunrise Dental Clinic");
        setMinimumSize(sunrise.dental.clinic.ui.theme.UiConstants.MAIN_FRAME_SIZE);
        setResizable(false);

        backgroundPanel.setBackground(new Color(244, 247, 246));
        brandPanel.setBackground(new Color(16, 63, 70));

        clinicLabel.setFont(new java.awt.Font("Segoe UI", 1, 25));
        clinicLabel.setForeground(Color.WHITE);
        clinicLabel.setText("Sunrise Dental Clinic");
        clinicLabel.setIcon(new sunrise.dental.clinic.ui.components.ClinicLogoIcon(46));
        clinicLabel.setIconTextGap(12);
        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 30));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setText("Join the care team");
        messageLabel.setFont(new java.awt.Font("Segoe UI", 0, 15));
        messageLabel.setForeground(new Color(214, 230, 228));
        messageLabel.setText("Request secure access to the clinic system.");
        noteLabel.setFont(new java.awt.Font("Segoe UI", 0, 13));
        noteLabel.setForeground(new Color(239, 194, 174));
        noteLabel.setText("All requests require administrator approval.");

        javax.swing.GroupLayout brandPanelLayout = new javax.swing.GroupLayout(brandPanel);
        brandPanel.setLayout(brandPanelLayout);
        brandPanelLayout.setHorizontalGroup(
                brandPanelLayout
                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(
                                brandPanelLayout
                                        .createSequentialGroup()
                                        .addGap(38, 38, 38)
                                        .addGroup(
                                                brandPanelLayout
                                                        .createParallelGroup(
                                                                javax.swing.GroupLayout.Alignment
                                                                        .LEADING)
                                                        .addComponent(clinicLabel)
                                                        .addComponent(titleLabel)
                                                        .addComponent(messageLabel)
                                                        .addComponent(noteLabel))
                                        .addContainerGap(34, Short.MAX_VALUE)));
        brandPanelLayout.setVerticalGroup(
                brandPanelLayout
                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(
                                brandPanelLayout
                                        .createSequentialGroup()
                                        .addGap(55, 55, 55)
                                        .addComponent(clinicLabel)
                                        .addGap(150, 150, 150)
                                        .addComponent(titleLabel)
                                        .addPreferredGap(
                                                javax.swing.LayoutStyle.ComponentPlacement
                                                        .UNRELATED)
                                        .addComponent(messageLabel)
                                        .addGap(22, 22, 22)
                                        .addComponent(noteLabel)
                                        .addContainerGap(250, Short.MAX_VALUE)));

        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 8, 8, 8));
        headingLabel.setFont(new java.awt.Font("Segoe UI", 1, 27));
        headingLabel.setForeground(new Color(16, 63, 70));
        headingLabel.setText("Request an account");
        instructionLabel.setFont(new java.awt.Font("Segoe UI", 0, 14));
        instructionLabel.setForeground(new Color(94, 105, 107));
        instructionLabel.setText("Complete your details for administrator review.");

        configureLabel(fullNameLabel, "Full name");
        configureLabel(usernameLabel, "Preferred username");
        configureLabel(emailLabel, "Email address");
        configureLabel(roleLabel, "Staff role");
        configureLabel(passwordLabel, "Password");
        configureLabel(confirmLabel, "Confirm password");
        configureField(fullNameField);
        configureField(usernameField);
        configureField(emailField);
        configureField(passwordField);
        configureField(confirmPasswordField);
        roleComboBox.setFont(new java.awt.Font("Segoe UI", 0, 14));
        roleComboBox.setModel(
                new javax.swing.DefaultComboBoxModel<>(
                        new String[] {"Select a role", "Receptionist", "Dentist", "Cashier"}));

        requestButton.setBackground(new Color(239, 124, 69));
        requestButton.setFont(new java.awt.Font("Segoe UI", 1, 14));
        requestButton.setForeground(Color.WHITE);
        requestButton.setText("Submit request");
        requestButton.setBorderPainted(false);
        requestButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        requestButton.addActionListener(evt -> requestButtonActionPerformed(evt));
        backButton.setBackground(Color.WHITE);
        backButton.setFont(new java.awt.Font("Segoe UI", 0, 13));
        backButton.setForeground(new Color(16, 63, 70));
        backButton.setText("Back to home");
        backButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        backButton.addActionListener(evt -> backButtonActionPerformed(evt));

        javax.swing.GroupLayout formPanelLayout = new javax.swing.GroupLayout(formPanel);
        formPanel.setLayout(formPanelLayout);
        formPanelLayout.setHorizontalGroup(
                formPanelLayout
                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(
                                formPanelLayout
                                        .createSequentialGroup()
                                        .addGap(40, 40, 40)
                                        .addGroup(
                                                formPanelLayout
                                                        .createParallelGroup(
                                                                javax.swing.GroupLayout.Alignment
                                                                        .LEADING,
                                                                false)
                                                        .addComponent(headingLabel)
                                                        .addComponent(instructionLabel)
                                                        .addGroup(
                                                                formPanelLayout
                                                                        .createSequentialGroup()
                                                                        .addGroup(
                                                                                formPanelLayout
                                                                                        .createParallelGroup(
                                                                                                javax
                                                                                                        .swing
                                                                                                        .GroupLayout
                                                                                                        .Alignment
                                                                                                        .LEADING,
                                                                                                false)
                                                                                        .addComponent(
                                                                                                fullNameLabel)
                                                                                        .addComponent(
                                                                                                fullNameField,
                                                                                                javax
                                                                                                        .swing
                                                                                                        .GroupLayout
                                                                                                        .PREFERRED_SIZE,
                                                                                                205,
                                                                                                javax
                                                                                                        .swing
                                                                                                        .GroupLayout
                                                                                                        .PREFERRED_SIZE)
                                                                                        .addComponent(
                                                                                                emailLabel)
                                                                                        .addComponent(
                                                                                                emailField)
                                                                                        .addComponent(
                                                                                                passwordLabel)
                                                                                        .addComponent(
                                                                                                passwordField))
                                                                        .addGap(18, 18, 18)
                                                                        .addGroup(
                                                                                formPanelLayout
                                                                                        .createParallelGroup(
                                                                                                javax
                                                                                                        .swing
                                                                                                        .GroupLayout
                                                                                                        .Alignment
                                                                                                        .LEADING,
                                                                                                false)
                                                                                        .addComponent(
                                                                                                usernameLabel)
                                                                                        .addComponent(
                                                                                                usernameField,
                                                                                                javax
                                                                                                        .swing
                                                                                                        .GroupLayout
                                                                                                        .PREFERRED_SIZE,
                                                                                                205,
                                                                                                javax
                                                                                                        .swing
                                                                                                        .GroupLayout
                                                                                                        .PREFERRED_SIZE)
                                                                                        .addComponent(
                                                                                                roleLabel)
                                                                                        .addComponent(
                                                                                                roleComboBox,
                                                                                                0,
                                                                                                javax
                                                                                                        .swing
                                                                                                        .GroupLayout
                                                                                                        .DEFAULT_SIZE,
                                                                                                Short
                                                                                                        .MAX_VALUE)
                                                                                        .addComponent(
                                                                                                confirmLabel)
                                                                                        .addComponent(
                                                                                                confirmPasswordField)))
                                                        .addComponent(
                                                                requestButton,
                                                                javax.swing.GroupLayout
                                                                        .DEFAULT_SIZE,
                                                                javax.swing.GroupLayout
                                                                        .DEFAULT_SIZE,
                                                                Short.MAX_VALUE)
                                                        .addComponent(
                                                                backButton,
                                                                javax.swing.GroupLayout
                                                                        .DEFAULT_SIZE,
                                                                javax.swing.GroupLayout
                                                                        .DEFAULT_SIZE,
                                                                Short.MAX_VALUE))
                                        .addContainerGap(40, Short.MAX_VALUE)));
        formPanelLayout.setVerticalGroup(
                formPanelLayout
                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(
                                formPanelLayout
                                        .createSequentialGroup()
                                        .addGap(38, 38, 38)
                                        .addComponent(headingLabel)
                                        .addPreferredGap(
                                                javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(instructionLabel)
                                        .addGap(27, 27, 27)
                                        .addGroup(
                                                formPanelLayout
                                                        .createParallelGroup(
                                                                javax.swing.GroupLayout.Alignment
                                                                        .BASELINE)
                                                        .addComponent(fullNameLabel)
                                                        .addComponent(usernameLabel))
                                        .addPreferredGap(
                                                javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(
                                                formPanelLayout
                                                        .createParallelGroup(
                                                                javax.swing.GroupLayout.Alignment
                                                                        .BASELINE)
                                                        .addComponent(
                                                                fullNameField,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE,
                                                                36,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE)
                                                        .addComponent(
                                                                usernameField,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE,
                                                                36,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE))
                                        .addGap(18, 18, 18)
                                        .addGroup(
                                                formPanelLayout
                                                        .createParallelGroup(
                                                                javax.swing.GroupLayout.Alignment
                                                                        .BASELINE)
                                                        .addComponent(emailLabel)
                                                        .addComponent(roleLabel))
                                        .addPreferredGap(
                                                javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(
                                                formPanelLayout
                                                        .createParallelGroup(
                                                                javax.swing.GroupLayout.Alignment
                                                                        .BASELINE)
                                                        .addComponent(
                                                                emailField,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE,
                                                                36,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE)
                                                        .addComponent(
                                                                roleComboBox,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE,
                                                                36,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE))
                                        .addGap(18, 18, 18)
                                        .addGroup(
                                                formPanelLayout
                                                        .createParallelGroup(
                                                                javax.swing.GroupLayout.Alignment
                                                                        .BASELINE)
                                                        .addComponent(passwordLabel)
                                                        .addComponent(confirmLabel))
                                        .addPreferredGap(
                                                javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(
                                                formPanelLayout
                                                        .createParallelGroup(
                                                                javax.swing.GroupLayout.Alignment
                                                                        .BASELINE)
                                                        .addComponent(
                                                                passwordField,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE,
                                                                36,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE)
                                                        .addComponent(
                                                                confirmPasswordField,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE,
                                                                36,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE))
                                        .addGap(28, 28, 28)
                                        .addComponent(
                                                requestButton,
                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                40,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(
                                                javax.swing.LayoutStyle.ComponentPlacement
                                                        .UNRELATED)
                                        .addComponent(
                                                backButton,
                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                34,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addContainerGap(43, Short.MAX_VALUE)));

        javax.swing.GroupLayout backgroundPanelLayout =
                new javax.swing.GroupLayout(backgroundPanel);
        backgroundPanel.setLayout(backgroundPanelLayout);
        backgroundPanelLayout.setHorizontalGroup(
                backgroundPanelLayout
                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(
                                backgroundPanelLayout
                                        .createSequentialGroup()
                                        .addComponent(
                                                brandPanel,
                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                365,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(0, 0, 0)
                                        .addComponent(
                                                formPanel,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                Short.MAX_VALUE)));
        backgroundPanelLayout.setVerticalGroup(
                backgroundPanelLayout
                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(
                                brandPanel,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                Short.MAX_VALUE)
                        .addComponent(
                                formPanel,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                Short.MAX_VALUE));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(
                                backgroundPanel,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                Short.MAX_VALUE));
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(
                                backgroundPanel,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                Short.MAX_VALUE));
        pack();
    } // </editor-fold>//GEN-END:initComponents

    private void configureLabel(javax.swing.JLabel label, String text) {
        label.setFont(new java.awt.Font("Segoe UI", 1, 13));
        label.setForeground(new Color(45, 59, 61));
        label.setText(text);
    }

    private void configureField(javax.swing.JTextField field) {
        field.setFont(new java.awt.Font("Segoe UI", 0, 14));
    }

    private void requestButtonActionPerformed(java.awt.event.ActionEvent evt) {
        String fullName = fullNameField.getText().trim();
        String username = usernameField.getText().trim();
        String email = emailField.getText().trim();
        String role = (String) roleComboBox.getSelectedItem();
        char[] password = passwordField.getPassword();
        char[] confirmation = confirmPasswordField.getPassword();
        if (fullName.isEmpty()
                || username.isEmpty()
                || email.isEmpty()
                || roleComboBox.getSelectedIndex() == 0
                || password.length == 0
                || confirmation.length == 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Complete every field and select a staff role.",
                    "Missing details",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!java.util.Arrays.equals(password, confirmation)) {
            JOptionPane.showMessageDialog(
                    this,
                    "The passwords do not match.",
                    "Password mismatch",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        String error =
                sunrise.dental.clinic.service.AccountService.getInstance()
                        .requestAccount(fullName, username, email, new String(password), role);
        java.util.Arrays.fill(password, '\0');
        java.util.Arrays.fill(confirmation, '\0');
        if (error != null) {
            JOptionPane.showMessageDialog(
                    this, error, "Request not submitted", JOptionPane.WARNING_MESSAGE);
            return;
        }
        JOptionPane.showMessageDialog(
                this,
                "Your request is pending. You can log in only after an administrator approves it.",
                "Request submitted",
                JOptionPane.INFORMATION_MESSAGE);
        new LoginFrame().setVisible(true);
        dispose();
    }

    private void backButtonActionPerformed(java.awt.event.ActionEvent evt) {
        new HomeFrame().setVisible(true);
        dispose();
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info :
                    javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        java.awt.EventQueue.invokeLater(() -> new AccountRequestFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton backButton;
    private javax.swing.JPanel backgroundPanel;
    private javax.swing.JPanel brandPanel;
    private javax.swing.JLabel clinicLabel;
    private javax.swing.JPasswordField confirmPasswordField;
    private javax.swing.JLabel confirmLabel;
    private javax.swing.JTextField emailField;
    private javax.swing.JLabel emailLabel;
    private javax.swing.JPanel formPanel;
    private javax.swing.JTextField fullNameField;
    private javax.swing.JLabel fullNameLabel;
    private javax.swing.JLabel headingLabel;
    private javax.swing.JLabel instructionLabel;
    private javax.swing.JLabel messageLabel;
    private javax.swing.JLabel noteLabel;
    private javax.swing.JPasswordField passwordField;
    private javax.swing.JLabel passwordLabel;
    private javax.swing.JButton requestButton;
    private javax.swing.JComboBox<String> roleComboBox;
    private javax.swing.JLabel roleLabel;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JTextField usernameField;
    private javax.swing.JLabel usernameLabel;
    // End of variables declaration//GEN-END:variables
}
