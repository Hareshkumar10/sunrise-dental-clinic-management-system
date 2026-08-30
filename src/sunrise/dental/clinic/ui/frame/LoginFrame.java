package sunrise.dental.clinic.ui.frame;

import java.awt.Color;

import javax.swing.JOptionPane;

/** Staff sign-in screen for the Sunrise Dental Clinic desktop application. */
public class LoginFrame extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(LoginFrame.class.getName());

    public LoginFrame() {
        initComponents();
        setSize(sunrise.dental.clinic.ui.theme.UiConstants.MAIN_FRAME_SIZE);
        setLocationRelativeTo(null);
        getRootPane().setDefaultButton(loginButton);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        backgroundPanel = new javax.swing.JPanel();
        brandPanel = new javax.swing.JPanel();
        clinicLabel = new javax.swing.JLabel();
        welcomeLabel = new javax.swing.JLabel();
        messageLabel = new javax.swing.JLabel();
        formPanel = new javax.swing.JPanel();
        signInLabel = new javax.swing.JLabel();
        instructionLabel = new javax.swing.JLabel();
        usernameLabel = new javax.swing.JLabel();
        usernameField = new javax.swing.JTextField();
        passwordLabel = new javax.swing.JLabel();
        passwordField = new javax.swing.JPasswordField();
        showPasswordCheckBox = new javax.swing.JCheckBox();
        loginButton = new javax.swing.JButton();
        backButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Staff Login | Sunrise Dental Clinic");
        setMinimumSize(sunrise.dental.clinic.ui.theme.UiConstants.MAIN_FRAME_SIZE);
        setResizable(false);

        backgroundPanel.setBackground(new Color(244, 247, 246));

        brandPanel.setBackground(new Color(16, 63, 70));

        clinicLabel.setFont(new java.awt.Font("Segoe UI", 1, 26));
        clinicLabel.setForeground(Color.WHITE);
        clinicLabel.setText("Sunrise Dental Clinic");
        clinicLabel.setIcon(new sunrise.dental.clinic.ui.components.ClinicLogoIcon(46));
        clinicLabel.setIconTextGap(12);

        welcomeLabel.setFont(new java.awt.Font("Segoe UI", 1, 30));
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setText("Welcome back");

        messageLabel.setFont(new java.awt.Font("Segoe UI", 0, 15));
        messageLabel.setForeground(new Color(214, 230, 228));
        messageLabel.setText("Secure access for authorised clinic staff.");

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
                                                        .addComponent(welcomeLabel)
                                                        .addComponent(messageLabel))
                                        .addContainerGap(34, Short.MAX_VALUE)));
        brandPanelLayout.setVerticalGroup(
                brandPanelLayout
                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(
                                brandPanelLayout
                                        .createSequentialGroup()
                                        .addGap(52, 52, 52)
                                        .addComponent(clinicLabel)
                                        .addGap(116, 116, 116)
                                        .addComponent(welcomeLabel)
                                        .addPreferredGap(
                                                javax.swing.LayoutStyle.ComponentPlacement
                                                        .UNRELATED)
                                        .addComponent(messageLabel)
                                        .addContainerGap(164, Short.MAX_VALUE)));

        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 8, 8, 8));

        signInLabel.setFont(new java.awt.Font("Segoe UI", 1, 28));
        signInLabel.setForeground(new Color(16, 63, 70));
        signInLabel.setText("Staff login");

        instructionLabel.setFont(new java.awt.Font("Segoe UI", 0, 14));
        instructionLabel.setForeground(new Color(94, 105, 107));
        instructionLabel.setText("Enter your account details to continue.");

        usernameLabel.setFont(new java.awt.Font("Segoe UI", 1, 13));
        usernameLabel.setForeground(new Color(45, 59, 61));
        usernameLabel.setText("Username");

        usernameField.setFont(new java.awt.Font("Segoe UI", 0, 14));
        usernameField.setToolTipText("Enter your staff username");

        passwordLabel.setFont(new java.awt.Font("Segoe UI", 1, 13));
        passwordLabel.setForeground(new Color(45, 59, 61));
        passwordLabel.setText("Password");

        passwordField.setFont(new java.awt.Font("Segoe UI", 0, 14));
        passwordField.setToolTipText("Enter your password");

        showPasswordCheckBox.setBackground(Color.WHITE);
        showPasswordCheckBox.setFont(new java.awt.Font("Segoe UI", 0, 12));
        showPasswordCheckBox.setForeground(new Color(75, 86, 88));
        showPasswordCheckBox.setText("Show password");
        showPasswordCheckBox.addActionListener(evt -> showPasswordCheckBoxActionPerformed(evt));

        loginButton.setBackground(new Color(239, 124, 69));
        loginButton.setFont(new java.awt.Font("Segoe UI", 1, 14));
        loginButton.setForeground(Color.WHITE);
        loginButton.setText("Log in");
        loginButton.setBorderPainted(false);
        loginButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        loginButton.addActionListener(evt -> loginButtonActionPerformed(evt));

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
                                        .addGap(35, 35, 35)
                                        .addGroup(
                                                formPanelLayout
                                                        .createParallelGroup(
                                                                javax.swing.GroupLayout.Alignment
                                                                        .LEADING,
                                                                false)
                                                        .addComponent(signInLabel)
                                                        .addComponent(instructionLabel)
                                                        .addComponent(usernameLabel)
                                                        .addComponent(usernameField)
                                                        .addComponent(passwordLabel)
                                                        .addComponent(passwordField)
                                                        .addComponent(showPasswordCheckBox)
                                                        .addComponent(
                                                                loginButton,
                                                                javax.swing.GroupLayout
                                                                        .DEFAULT_SIZE,
                                                                280,
                                                                Short.MAX_VALUE)
                                                        .addComponent(
                                                                backButton,
                                                                javax.swing.GroupLayout
                                                                        .DEFAULT_SIZE,
                                                                javax.swing.GroupLayout
                                                                        .DEFAULT_SIZE,
                                                                Short.MAX_VALUE))
                                        .addContainerGap(37, Short.MAX_VALUE)));
        formPanelLayout.setVerticalGroup(
                formPanelLayout
                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(
                                formPanelLayout
                                        .createSequentialGroup()
                                        .addGap(46, 46, 46)
                                        .addComponent(signInLabel)
                                        .addPreferredGap(
                                                javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(instructionLabel)
                                        .addGap(30, 30, 30)
                                        .addComponent(usernameLabel)
                                        .addPreferredGap(
                                                javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(
                                                usernameField,
                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                36,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(passwordLabel)
                                        .addPreferredGap(
                                                javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(
                                                passwordField,
                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                36,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(
                                                javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(showPasswordCheckBox)
                                        .addGap(18, 18, 18)
                                        .addComponent(
                                                loginButton,
                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                39,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(
                                                javax.swing.LayoutStyle.ComponentPlacement
                                                        .UNRELATED)
                                        .addComponent(
                                                backButton,
                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                34,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addContainerGap(44, Short.MAX_VALUE)));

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
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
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

    private void showPasswordCheckBoxActionPerformed(java.awt.event.ActionEvent evt) {
        passwordField.setEchoChar(showPasswordCheckBox.isSelected() ? (char) 0 : '\u2022');
    }

    private void loginButtonActionPerformed(java.awt.event.ActionEvent evt) {
        String username = usernameField.getText().trim();
        char[] password = passwordField.getPassword();

        if (username.isEmpty() || password.length == 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter both your username and password.",
                    "Missing login details",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String passwordText = new String(password);
        java.util.Arrays.fill(password, '\0');
        sunrise.dental.clinic.service.AccountService.LoginResult result =
                sunrise.dental.clinic.service.AccountService.getInstance()
                        .login(username, passwordText);
        if (!result.isSuccessful()) {
            JOptionPane.showMessageDialog(
                    this, result.getMessage(), "Login unsuccessful", JOptionPane.WARNING_MESSAGE);
            passwordField.setText("");
            return;
        }
        sunrise.dental.clinic.service.SessionContext.start(result.getAccount());
        JOptionPane.showMessageDialog(
                this,
                "Login successful. Welcome, " + result.getAccount().getFullName() + ".",
                "Login successful",
                JOptionPane.INFORMATION_MESSAGE);
        MainFrame mainFrame = new MainFrame();
        mainFrame.setVisible(true);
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

        java.awt.EventQueue.invokeLater(() -> new LoginFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel backgroundPanel;
    private javax.swing.JButton backButton;
    private javax.swing.JPanel brandPanel;
    private javax.swing.JLabel clinicLabel;
    private javax.swing.JPanel formPanel;
    private javax.swing.JLabel instructionLabel;
    private javax.swing.JButton loginButton;
    private javax.swing.JLabel messageLabel;
    private javax.swing.JPasswordField passwordField;
    private javax.swing.JLabel passwordLabel;
    private javax.swing.JCheckBox showPasswordCheckBox;
    private javax.swing.JLabel signInLabel;
    private javax.swing.JTextField usernameField;
    private javax.swing.JLabel usernameLabel;
    private javax.swing.JLabel welcomeLabel;
    // End of variables declaration//GEN-END:variables
}
