package sunrise.dental.clinic.ui.panel;

import java.awt.Color;

/** Help and About page design. */
public class HelpPanel extends javax.swing.JPanel {
    public HelpPanel() {
        initComponents();
        setPreferredSize(sunrise.dental.clinic.ui.theme.UiConstants.PAGE_SIZE);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        headerPanel = new javax.swing.JPanel();
        titleLabel = new javax.swing.JLabel("Help & About");
        subtitleLabel = new javax.swing.JLabel("Quick guidance for common clinic workflows");
        topicsPanel = new javax.swing.JPanel();
        topicsLabel = new javax.swing.JLabel("Help topics");
        topicsList =
                new javax.swing.JList<>(
                        new String[] {
                            "Getting started",
                            "Patient registration",
                            "Booking appointments",
                            "Clinical records",
                            "Billing and receipts",
                            "Reports",
                            "Account security",
                            "Safe logout"
                        });
        topicsScroll = new javax.swing.JScrollPane(topicsList);
        contentPanel = new javax.swing.JPanel();
        contentTitle = new javax.swing.JLabel("Getting started");
        contentArea =
                new javax.swing.JTextArea(
                        "Use the navigation menu to open the area required for your role.\n\n"
                                + "My Profile: Return to Dashboard and click your signed-in name to change your password.\n\n"
                            + "1. Search for an existing patient before registering a new record.\n"
                            + "2. Check dentist availability before saving an appointment.\n"
                            + "3. Record payments only against a valid invoice.\n"
                            + "4. Save clinical notes before completing a visit.\n"
                            + "5. Log out whenever leaving the workstation unattended.\n\n"
                            + "Sunrise Dental Clinic Management System\n"
                            + "Version 1.0 design preview");
        contentScroll = new javax.swing.JScrollPane(contentArea);
        contactButton = new javax.swing.JButton("Contact administrator");
        setBackground(new Color(242, 246, 245));
        setMinimumSize(new java.awt.Dimension(820, 600));
        headerPanel.setBackground(Color.WHITE);
        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 27));
        titleLabel.setForeground(new Color(16, 63, 70));
        subtitleLabel.setForeground(new Color(99, 111, 112));
        javax.swing.GroupLayout h = new javax.swing.GroupLayout(headerPanel);
        headerPanel.setLayout(h);
        h.setHorizontalGroup(
                h.createSequentialGroup()
                        .addGap(28)
                        .addGroup(
                                h.createParallelGroup()
                                        .addComponent(titleLabel)
                                        .addComponent(subtitleLabel))
                        .addGap(0, 0, Short.MAX_VALUE));
        h.setVerticalGroup(
                h.createSequentialGroup()
                        .addGap(20)
                        .addComponent(titleLabel)
                        .addGap(6)
                        .addComponent(subtitleLabel)
                        .addGap(20));
        topicsPanel.setBackground(Color.WHITE);
        topicsLabel.setFont(new java.awt.Font("Segoe UI", 1, 17));
        topicsLabel.setForeground(new Color(16, 63, 70));
        topicsList.setSelectionBackground(new Color(214, 230, 228));
        topicsList.setSelectionForeground(new Color(16, 63, 70));
        topicsList.setSelectedIndex(0);
        topicsScroll.setViewportView(topicsList);
        javax.swing.GroupLayout t = new javax.swing.GroupLayout(topicsPanel);
        topicsPanel.setLayout(t);
        t.setHorizontalGroup(
                t.createSequentialGroup()
                        .addGap(18)
                        .addGroup(
                                t.createParallelGroup()
                                        .addComponent(topicsLabel)
                                        .addComponent(topicsScroll, 205, 205, 205))
                        .addGap(18));
        t.setVerticalGroup(
                t.createSequentialGroup()
                        .addGap(20)
                        .addComponent(topicsLabel)
                        .addGap(14)
                        .addComponent(topicsScroll, 0, 360, Short.MAX_VALUE)
                        .addGap(20));
        contentPanel.setBackground(Color.WHITE);
        contentTitle.setFont(new java.awt.Font("Segoe UI", 1, 20));
        contentTitle.setForeground(new Color(16, 63, 70));
        contentArea.setEditable(false);
        contentArea.setLineWrap(true);
        contentArea.setWrapStyleWord(true);
        contentArea.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        contentScroll.setViewportView(contentArea);
        contactButton.setBackground(new Color(239, 124, 69));
        contactButton.setForeground(Color.WHITE);
        contactButton.setBorderPainted(false);
        javax.swing.GroupLayout c = new javax.swing.GroupLayout(contentPanel);
        contentPanel.setLayout(c);
        c.setHorizontalGroup(
                c.createSequentialGroup()
                        .addGap(22)
                        .addGroup(
                                c.createParallelGroup()
                                        .addComponent(contentTitle)
                                        .addComponent(contentScroll)
                                        .addGroup(
                                                javax.swing.GroupLayout.Alignment.TRAILING,
                                                c.createSequentialGroup()
                                                        .addGap(0, 0, Short.MAX_VALUE)
                                                        .addComponent(
                                                                contactButton, 155, 155, 155)))
                        .addGap(22));
        c.setVerticalGroup(
                c.createSequentialGroup()
                        .addGap(20)
                        .addComponent(contentTitle)
                        .addGap(14)
                        .addComponent(contentScroll, 0, 320, Short.MAX_VALUE)
                        .addGap(16)
                        .addComponent(contactButton, 38, 38, 38)
                        .addGap(20));
        javax.swing.GroupLayout l = new javax.swing.GroupLayout(this);
        setLayout(l);
        l.setHorizontalGroup(
                l.createParallelGroup()
                        .addComponent(headerPanel)
                        .addGroup(
                                l.createSequentialGroup()
                                        .addGap(26)
                                        .addComponent(topicsPanel)
                                        .addGap(18)
                                        .addComponent(
                                                contentPanel,
                                                0,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                Short.MAX_VALUE)
                                        .addGap(26)));
        l.setVerticalGroup(
                l.createSequentialGroup()
                        .addComponent(headerPanel, 94, 94, 94)
                        .addGap(22)
                        .addGroup(
                                l.createParallelGroup()
                                        .addComponent(
                                                topicsPanel,
                                                0,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                Short.MAX_VALUE)
                                        .addComponent(
                                                contentPanel,
                                                0,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                Short.MAX_VALUE))
                        .addGap(26));
    } // </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton contactButton;
    private javax.swing.JTextArea contentArea;
    private javax.swing.JLabel contentTitle, subtitleLabel, titleLabel, topicsLabel;
    private javax.swing.JList<String> topicsList;
    private javax.swing.JScrollPane contentScroll, topicsScroll;
    private javax.swing.JPanel contentPanel, headerPanel, topicsPanel;
    // End of variables declaration//GEN-END:variables
}
