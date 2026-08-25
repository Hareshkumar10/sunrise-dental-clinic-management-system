package sunrise.dental.clinic.ui;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;

import javax.swing.BorderFactory;

/** Modern centred welcome screen for the clinic application. */
public class HomeFrame extends javax.swing.JFrame {
    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(HomeFrame.class.getName());

    public HomeFrame() {
        initComponents();
        setIconImage(createClinicWindowIcon());
        setSize(sunrise.dental.clinic.ui.theme.UiConstants.MAIN_FRAME_SIZE);
        setLocationRelativeTo(null);
        getRootPane().setDefaultButton(staffLoginButton);
        javax.swing.Timer readinessTimer =
                new javax.swing.Timer(
                        1400,
                        evt -> {
                            loadingBar.setIndeterminate(false);
                            loadingBar.setValue(100);
                            readinessLabel.setText("Workspace ready");
                        });
        readinessTimer.setRepeats(false);
        readinessTimer.start();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        backgroundPanel = new javax.swing.JPanel();
        accentPanel = new javax.swing.JPanel();
        welcomeCard = new javax.swing.JPanel();
        logoLabel = new javax.swing.JLabel();
        eyebrowLabel = new javax.swing.JLabel();
        titleLabel = new javax.swing.JLabel();
        subtitleLabel = new javax.swing.JLabel();
        divider = new javax.swing.JSeparator();
        readinessLabel = new javax.swing.JLabel();
        loadingBar = new javax.swing.JProgressBar();
        staffLoginButton = new javax.swing.JButton();
        requestAccountButton = new javax.swing.JButton();
        approvalNoteLabel = new javax.swing.JLabel();
        footerLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sunrise Dental Clinic");
        setMinimumSize(sunrise.dental.clinic.ui.theme.UiConstants.MAIN_FRAME_SIZE);
        backgroundPanel.setBackground(new Color(12, 52, 58));
        accentPanel.setBackground(new Color(239, 124, 69));
        welcomeCard.setBackground(Color.WHITE);
        welcomeCard.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(213, 226, 224)),
                        BorderFactory.createEmptyBorder(32, 52, 32, 52)));
        logoLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        logoLabel.setIcon(new sunrise.dental.clinic.ui.components.ClinicLogoIcon(86));
        eyebrowLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        eyebrowLabel.setForeground(new Color(239, 124, 69));
        eyebrowLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        eyebrowLabel.setText("CLINIC MANAGEMENT SYSTEM");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 38));
        titleLabel.setForeground(new Color(16, 63, 70));
        titleLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titleLabel.setText("Sunrise Dental Clinic");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subtitleLabel.setForeground(new Color(91, 108, 110));
        subtitleLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        subtitleLabel.setText("Confident smiles begin with organised, secure care.");
        divider.setForeground(new Color(222, 231, 230));
        readinessLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        readinessLabel.setForeground(new Color(91, 108, 110));
        readinessLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        readinessLabel.setText("Preparing your secure workspace");
        loadingBar.setBackground(new Color(229, 237, 236));
        loadingBar.setForeground(new Color(239, 124, 69));
        loadingBar.setIndeterminate(true);
        loadingBar.setBorderPainted(false);
        configureButton(staffLoginButton, "Staff Login", true);
        staffLoginButton.addActionListener(evt -> staffLoginActionPerformed(evt));
        configureButton(requestAccountButton, "Request Account", false);
        requestAccountButton.addActionListener(evt -> requestAccountActionPerformed(evt));
        approvalNoteLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        approvalNoteLabel.setForeground(new Color(105, 119, 121));
        approvalNoteLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        approvalNoteLabel.setText(
                "New staff accounts require administrator approval before access is activated.");

        javax.swing.GroupLayout cardLayout = new javax.swing.GroupLayout(welcomeCard);
        welcomeCard.setLayout(cardLayout);
        cardLayout.setHorizontalGroup(
                cardLayout
                        .createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(logoLabel, 100, 100, 100)
                        .addComponent(eyebrowLabel, 0, 520, Short.MAX_VALUE)
                        .addComponent(titleLabel, 0, 520, Short.MAX_VALUE)
                        .addComponent(subtitleLabel, 0, 520, Short.MAX_VALUE)
                        .addComponent(divider, 0, 460, 460)
                        .addComponent(readinessLabel, 0, 360, 360)
                        .addComponent(loadingBar, 0, 310, 310)
                        .addGroup(
                                cardLayout
                                        .createSequentialGroup()
                                        .addComponent(staffLoginButton, 210, 210, 210)
                                        .addGap(16)
                                        .addComponent(requestAccountButton, 210, 210, 210))
                        .addComponent(approvalNoteLabel, 0, 520, Short.MAX_VALUE));
        cardLayout.setVerticalGroup(
                cardLayout
                        .createSequentialGroup()
                        .addComponent(logoLabel, 86, 86, 86)
                        .addGap(16)
                        .addComponent(eyebrowLabel)
                        .addGap(8)
                        .addComponent(titleLabel)
                        .addGap(10)
                        .addComponent(subtitleLabel)
                        .addGap(25)
                        .addComponent(divider, 1, 1, 1)
                        .addGap(20)
                        .addComponent(readinessLabel)
                        .addGap(8)
                        .addComponent(loadingBar, 5, 5, 5)
                        .addGap(26)
                        .addGroup(
                                cardLayout
                                        .createParallelGroup(
                                                javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(staffLoginButton, 46, 46, 46)
                                        .addComponent(requestAccountButton, 46, 46, 46))
                        .addGap(18)
                        .addComponent(approvalNoteLabel));
        footerLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        footerLabel.setForeground(new Color(181, 207, 204));
        footerLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        footerLabel.setText("Authorised clinic personnel only  •  Sunrise Dental Clinic");
        javax.swing.GroupLayout backgroundLayout = new javax.swing.GroupLayout(backgroundPanel);
        backgroundPanel.setLayout(backgroundLayout);
        backgroundLayout.setHorizontalGroup(
                backgroundLayout
                        .createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(
                                accentPanel,
                                0,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                Short.MAX_VALUE)
                        .addComponent(welcomeCard, 624, 624, 624)
                        .addComponent(footerLabel, 0, 700, 700));
        backgroundLayout.setVerticalGroup(
                backgroundLayout
                        .createSequentialGroup()
                        .addComponent(accentPanel, 6, 6, 6)
                        .addGap(0, 70, Short.MAX_VALUE)
                        .addComponent(
                                welcomeCard,
                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(28)
                        .addComponent(footerLabel)
                        .addGap(0, 54, Short.MAX_VALUE));
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup().addComponent(backgroundPanel));
        layout.setVerticalGroup(layout.createParallelGroup().addComponent(backgroundPanel));
        pack();
    } // </editor-fold>//GEN-END:initComponents

    private void configureButton(javax.swing.JButton button, String text, boolean primary) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setText(text);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setFocusPainted(false);
        if (primary) {
            button.setBackground(new Color(239, 124, 69));
            button.setForeground(Color.WHITE);
            button.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
        } else {
            button.setBackground(Color.WHITE);
            button.setForeground(new Color(16, 63, 70));
            button.setBorder(BorderFactory.createLineBorder(new Color(16, 63, 70), 1));
        }
    }

    private java.awt.Image createClinicWindowIcon() {
        int size = 32;
        java.awt.image.BufferedImage image =
                new java.awt.image.BufferedImage(
                        size, size, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D graphics = image.createGraphics();
        new sunrise.dental.clinic.ui.components.ClinicLogoIcon(size)
                .paintIcon(this, graphics, 0, 0);
        graphics.dispose();
        return image;
    }

    private void staffLoginActionPerformed(java.awt.event.ActionEvent evt) {
        new LoginFrame().setVisible(true);
        dispose();
    }

    private void requestAccountActionPerformed(java.awt.event.ActionEvent evt) {
        new AccountRequestFrame().setVisible(true);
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
        java.awt.EventQueue.invokeLater(() -> new HomeFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel accentPanel;
    private javax.swing.JLabel approvalNoteLabel;
    private javax.swing.JPanel backgroundPanel;
    private javax.swing.JSeparator divider;
    private javax.swing.JLabel eyebrowLabel;
    private javax.swing.JLabel footerLabel;
    private javax.swing.JProgressBar loadingBar;
    private javax.swing.JLabel logoLabel;
    private javax.swing.JButton requestAccountButton;
    private javax.swing.JLabel readinessLabel;
    private javax.swing.JButton staffLoginButton;
    private javax.swing.JLabel subtitleLabel;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JPanel welcomeCard;
    // End of variables declaration//GEN-END:variables
}
