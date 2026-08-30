package sunrise.dental.clinic.ui.frame;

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
        applyDesignStyles();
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
        setMinimumSize(new java.awt.Dimension(1120, 720));

        backgroundPanel.setBackground(new java.awt.Color(12, 52, 58));
        backgroundPanel.setMinimumSize(new java.awt.Dimension(1120, 720));
        backgroundPanel.setPreferredSize(new java.awt.Dimension(1120, 720));
        backgroundPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        accentPanel.setBackground(new java.awt.Color(239, 124, 69));
        backgroundPanel.add(accentPanel,
                new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1120, 6));

        welcomeCard.setBackground(new java.awt.Color(255, 255, 255));
        welcomeCard.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        logoLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        welcomeCard.add(logoLabel,
                new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 35, 100, 86));

        eyebrowLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        eyebrowLabel.setText("CLINIC MANAGEMENT SYSTEM");
        welcomeCard.add(eyebrowLabel,
                new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 125, 520, 20));

        titleLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titleLabel.setText("Sunrise Dental Clinic");
        welcomeCard.add(titleLabel,
                new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 155, 520, 50));

        subtitleLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        subtitleLabel.setText("Confident smiles begin with organised, secure care.");
        welcomeCard.add(subtitleLabel,
                new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 215, 520, 25));

        welcomeCard.add(divider,
                new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 260, 460, 2));

        readinessLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        readinessLabel.setText("Preparing your secure workspace");
        welcomeCard.add(readinessLabel,
                new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 280, 360, 20));

        loadingBar.setIndeterminate(true);
        welcomeCard.add(loadingBar,
                new org.netbeans.lib.awtextra.AbsoluteConstraints(165, 310, 310, 5));

        staffLoginButton.setText("Staff Login");
        staffLoginButton.addActionListener(this::staffLoginActionPerformed);
        welcomeCard.add(staffLoginButton,
                new org.netbeans.lib.awtextra.AbsoluteConstraints(95, 345, 210, 46));

        requestAccountButton.setText("Request Account");
        requestAccountButton.addActionListener(this::requestAccountActionPerformed);
        welcomeCard.add(requestAccountButton,
                new org.netbeans.lib.awtextra.AbsoluteConstraints(321, 345, 210, 46));

        approvalNoteLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        approvalNoteLabel.setText("New staff accounts require administrator approval before access is activated.");
        welcomeCard.add(approvalNoteLabel,
                new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 410, 520, 20));
        backgroundPanel.add(welcomeCard,
                new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 100, 640, 460));

        footerLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        footerLabel.setText("Authorised clinic personnel only  •  Sunrise Dental Clinic");
        backgroundPanel.add(footerLabel,
                new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 600, 700, 25));

        getContentPane().setLayout(new java.awt.BorderLayout());
        getContentPane().add(backgroundPanel, java.awt.BorderLayout.CENTER);
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void applyDesignStyles() {
        welcomeCard.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(213, 226, 224)),
                        BorderFactory.createEmptyBorder(32, 52, 32, 52)));
        logoLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        logoLabel.setIcon(new sunrise.dental.clinic.ui.components.ClinicLogoIcon(86));
        styleLabel(eyebrowLabel, Font.BOLD, 12, new Color(239, 124, 69));
        styleLabel(titleLabel, Font.BOLD, 38, new Color(16, 63, 70));
        styleLabel(subtitleLabel, Font.PLAIN, 16, new Color(91, 108, 110));
        styleLabel(readinessLabel, Font.PLAIN, 12, new Color(91, 108, 110));
        styleLabel(approvalNoteLabel, Font.PLAIN, 12, new Color(105, 119, 121));
        styleLabel(footerLabel, Font.PLAIN, 12, new Color(181, 207, 204));
        divider.setForeground(new Color(222, 231, 230));
        loadingBar.setBackground(new Color(229, 237, 236));
        loadingBar.setForeground(new Color(239, 124, 69));
        loadingBar.setBorderPainted(false);
        configureButton(staffLoginButton, "Staff Login", true);
        configureButton(requestAccountButton, "Request Account", false);
    }

    private void styleLabel(javax.swing.JLabel label, int style, int size, Color colour) {
        label.setFont(new Font("Segoe UI", style, size));
        label.setForeground(colour);
        label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    }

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
    private javax.swing.JLabel readinessLabel;
    private javax.swing.JButton requestAccountButton;
    private javax.swing.JButton staffLoginButton;
    private javax.swing.JLabel subtitleLabel;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JPanel welcomeCard;
    // End of variables declaration//GEN-END:variables
}
