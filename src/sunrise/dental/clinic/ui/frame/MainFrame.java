package sunrise.dental.clinic.ui.frame;

import sunrise.dental.clinic.service.DashboardService;
import sunrise.dental.clinic.service.DashboardService.DashboardData;
import sunrise.dental.clinic.service.DashboardService.ScheduleRow;
import sunrise.dental.clinic.ui.panel.AppointmentsPanel;
import sunrise.dental.clinic.ui.panel.AuditHistoryPanel;
import sunrise.dental.clinic.ui.panel.BillingPanel;
import sunrise.dental.clinic.ui.panel.ClinicalRecordPanel;
import sunrise.dental.clinic.ui.panel.ClinicSetupPanel;
import sunrise.dental.clinic.ui.panel.HelpPanel;
import sunrise.dental.clinic.ui.panel.PatientsPanel;
import sunrise.dental.clinic.ui.panel.ProfilePanel;
import sunrise.dental.clinic.ui.panel.ReportsPanel;
import sunrise.dental.clinic.ui.panel.UserManagementPanel;

import java.awt.CardLayout;
import java.awt.Color;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

import javax.swing.JOptionPane;
import javax.swing.SwingWorker;
import javax.swing.table.DefaultTableModel;

/** Main application dashboard design. */
public class MainFrame extends javax.swing.JFrame {

    private static final DateTimeFormatter DASHBOARD_DATE =
            DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy");
    private static final DateTimeFormatter APPOINTMENT_TIME =
            DateTimeFormatter.ofPattern("hh:mm a");

    private final DashboardService dashboardService = new DashboardService();

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(MainFrame.class.getName());

    public MainFrame() {
        initComponents();
        configurePageNavigation();
        String sessionRole = sunrise.dental.clinic.service.SessionContext.getRole();
        applyRole(sessionRole == null ? "Staff" : sessionRole);
        setSize(sunrise.dental.clinic.ui.theme.UiConstants.MAIN_FRAME_SIZE);
        setLocationRelativeTo(null);
        refreshDashboard();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        rootPanel = new javax.swing.JPanel();
        sidebarPanel = new javax.swing.JPanel();
        brandLabel = new javax.swing.JLabel();
        portalLabel = new javax.swing.JLabel();
        dashboardButton = new javax.swing.JButton();
        patientsButton = new javax.swing.JButton();
        appointmentsButton = new javax.swing.JButton();
        clinicalButton = new javax.swing.JButton();
        billingButton = new javax.swing.JButton();
        reportsButton = new javax.swing.JButton();
        usersButton = new javax.swing.JButton();
        auditButton = new javax.swing.JButton();
        helpButton = new javax.swing.JButton();
        backButton = new javax.swing.JButton();
        logoutButton = new javax.swing.JButton();
        exitButton = new javax.swing.JButton();
        contentPanel = new javax.swing.JPanel();
        headerPanel = new javax.swing.JPanel();
        pageTitleLabel = new javax.swing.JLabel();
        dateLabel = new javax.swing.JLabel();
        userLabel = new javax.swing.JLabel();
        summaryPanel = new javax.swing.JPanel();
        appointmentsCard = new javax.swing.JPanel();
        appointmentsValueLabel = new javax.swing.JLabel();
        appointmentsCaptionLabel = new javax.swing.JLabel();
        patientsCard = new javax.swing.JPanel();
        patientsValueLabel = new javax.swing.JLabel();
        patientsCaptionLabel = new javax.swing.JLabel();
        pendingCard = new javax.swing.JPanel();
        pendingValueLabel = new javax.swing.JLabel();
        pendingCaptionLabel = new javax.swing.JLabel();
        revenueCard = new javax.swing.JPanel();
        revenueValueLabel = new javax.swing.JLabel();
        revenueCaptionLabel = new javax.swing.JLabel();
        schedulePanel = new javax.swing.JPanel();
        scheduleTitleLabel = new javax.swing.JLabel();
        scheduleHintLabel = new javax.swing.JLabel();
        newAppointmentButton = new javax.swing.JButton();
        tableScrollPane = new javax.swing.JScrollPane();
        appointmentsTable = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Dashboard | Sunrise Dental Clinic");
        setMinimumSize(sunrise.dental.clinic.ui.theme.UiConstants.MAIN_FRAME_SIZE);

        rootPanel.setBackground(new Color(242, 246, 245));
        sidebarPanel.setBackground(new Color(16, 63, 70));
        brandLabel.setFont(new java.awt.Font("Segoe UI", 1, 21));
        brandLabel.setForeground(Color.WHITE);
        brandLabel.setText("Sunrise Dental");
        brandLabel.setIcon(new sunrise.dental.clinic.ui.components.ClinicLogoIcon(38));
        brandLabel.setIconTextGap(10);
        portalLabel.setFont(new java.awt.Font("Segoe UI", 0, 12));
        portalLabel.setForeground(new Color(183, 211, 208));
        portalLabel.setText("CLINIC MANAGEMENT");

        configureNavigationButton(dashboardButton, "Dashboard", true);
        configureNavigationButton(patientsButton, "Patients", false);
        configureNavigationButton(appointmentsButton, "Appointments", false);
        configureNavigationButton(clinicalButton, "Clinical Records", false);
        configureNavigationButton(billingButton, "Billing & Payments", false);
        configureNavigationButton(reportsButton, "Reports", false);
        configureNavigationButton(usersButton, "User Management", false);
        configureNavigationButton(auditButton, "Audit History", false);
        configureNavigationButton(helpButton, "Help & About", false);
        configureNavigationButton(backButton, "Back", false);
        configureNavigationButton(logoutButton, "Log out", false);
        configureNavigationButton(exitButton, "Exit", false);
        logoutButton.addActionListener(evt -> logoutButtonActionPerformed(evt));

        javax.swing.GroupLayout sidebarPanelLayout = new javax.swing.GroupLayout(sidebarPanel);
        sidebarPanel.setLayout(sidebarPanelLayout);
        sidebarPanelLayout.setHorizontalGroup(
                sidebarPanelLayout
                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(
                                sidebarPanelLayout
                                        .createSequentialGroup()
                                        .addGap(24, 24, 24)
                                        .addGroup(
                                                sidebarPanelLayout
                                                        .createParallelGroup(
                                                                javax.swing.GroupLayout.Alignment
                                                                        .LEADING)
                                                        .addComponent(brandLabel)
                                                        .addComponent(portalLabel)
                                                        .addComponent(
                                                                dashboardButton,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE,
                                                                190,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE)
                                                        .addComponent(
                                                                patientsButton,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE,
                                                                190,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE)
                                                        .addComponent(
                                                                appointmentsButton,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE,
                                                                190,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE)
                                                        .addComponent(
                                                                clinicalButton,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE,
                                                                190,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE)
                                                        .addComponent(
                                                                billingButton,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE,
                                                                190,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE)
                                                        .addComponent(
                                                                reportsButton,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE,
                                                                190,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE)
                                                        .addComponent(
                                                                usersButton,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE,
                                                                190,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE)
                                                        .addComponent(
                                                                auditButton,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE,
                                                                190,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE)
                                                        .addComponent(
                                                                helpButton,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE,
                                                                190,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE)
                                                        .addComponent(
                                                                logoutButton,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE,
                                                                190,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE)
                                                        .addGroup(
                                                                sidebarPanelLayout
                                                                        .createSequentialGroup()
                                                                        .addComponent(
                                                                                backButton,
                                                                                javax.swing
                                                                                        .GroupLayout
                                                                                        .PREFERRED_SIZE,
                                                                                90,
                                                                                javax.swing
                                                                                        .GroupLayout
                                                                                        .PREFERRED_SIZE)
                                                                        .addGap(10, 10, 10)
                                                                        .addComponent(
                                                                                exitButton,
                                                                                javax.swing
                                                                                        .GroupLayout
                                                                                        .PREFERRED_SIZE,
                                                                                90,
                                                                                javax.swing
                                                                                        .GroupLayout
                                                                                        .PREFERRED_SIZE)))
                                        .addContainerGap(24, Short.MAX_VALUE)));
        sidebarPanelLayout.setVerticalGroup(
                sidebarPanelLayout
                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(
                                sidebarPanelLayout
                                        .createSequentialGroup()
                                        .addGap(31, 31, 31)
                                        .addComponent(brandLabel)
                                        .addPreferredGap(
                                                javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(portalLabel)
                                        .addGap(46, 46, 46)
                                        .addComponent(
                                                dashboardButton,
                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                42,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(10, 10, 10)
                                        .addComponent(
                                                patientsButton,
                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                42,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(10, 10, 10)
                                        .addComponent(
                                                appointmentsButton,
                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                42,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(10, 10, 10)
                                        .addComponent(
                                                clinicalButton,
                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                42,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(10, 10, 10)
                                        .addComponent(
                                                billingButton,
                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                42,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(10, 10, 10)
                                        .addComponent(
                                                reportsButton,
                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                42,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(10, 10, 10)
                                        .addComponent(
                                                usersButton,
                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                42,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(10, 10, 10)
                                        .addComponent(
                                                auditButton,
                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                42,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(
                                                javax.swing.LayoutStyle.ComponentPlacement.RELATED,
                                                8,
                                                Short.MAX_VALUE)
                                        .addComponent(
                                                helpButton,
                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                42,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(10, 10, 10)
                                        .addComponent(
                                                logoutButton,
                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                42,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(10, 10, 10)
                                        .addGroup(
                                                sidebarPanelLayout
                                                        .createParallelGroup(
                                                                javax.swing.GroupLayout.Alignment
                                                                        .BASELINE)
                                                        .addComponent(
                                                                backButton,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE,
                                                                38,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE)
                                                        .addComponent(
                                                                exitButton,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE,
                                                                38,
                                                                javax.swing.GroupLayout
                                                                        .PREFERRED_SIZE))
                                        .addGap(14, 14, 14)));

        contentPanel.setBackground(new Color(242, 246, 245));
        headerPanel.setBackground(Color.WHITE);
        pageTitleLabel.setFont(new java.awt.Font("Segoe UI", 1, 27));
        pageTitleLabel.setForeground(new Color(16, 63, 70));
        pageTitleLabel.setText("Dashboard");
        dateLabel.setFont(new java.awt.Font("Segoe UI", 0, 13));
        dateLabel.setForeground(new Color(99, 111, 112));
        dateLabel.setText("Clinic overview and today's schedule");
        userLabel.setFont(new java.awt.Font("Segoe UI", 1, 13));
        userLabel.setForeground(new Color(45, 59, 61));
        userLabel.setText("Administrator");

        javax.swing.GroupLayout headerPanelLayout = new javax.swing.GroupLayout(headerPanel);
        headerPanel.setLayout(headerPanelLayout);
        headerPanelLayout.setHorizontalGroup(
                headerPanelLayout
                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(
                                headerPanelLayout
                                        .createSequentialGroup()
                                        .addGap(28, 28, 28)
                                        .addGroup(
                                                headerPanelLayout
                                                        .createParallelGroup(
                                                                javax.swing.GroupLayout.Alignment
                                                                        .LEADING)
                                                        .addComponent(pageTitleLabel)
                                                        .addComponent(dateLabel))
                                        .addPreferredGap(
                                                javax.swing.LayoutStyle.ComponentPlacement.RELATED,
                                                530,
                                                Short.MAX_VALUE)
                                        .addComponent(userLabel)
                                        .addGap(28, 28, 28)));
        headerPanelLayout.setVerticalGroup(
                headerPanelLayout
                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(
                                headerPanelLayout
                                        .createSequentialGroup()
                                        .addGap(20, 20, 20)
                                        .addGroup(
                                                headerPanelLayout
                                                        .createParallelGroup(
                                                                javax.swing.GroupLayout.Alignment
                                                                        .CENTER)
                                                        .addGroup(
                                                                headerPanelLayout
                                                                        .createSequentialGroup()
                                                                        .addComponent(
                                                                                pageTitleLabel)
                                                                        .addPreferredGap(
                                                                                javax.swing
                                                                                        .LayoutStyle
                                                                                        .ComponentPlacement
                                                                                        .RELATED)
                                                                        .addComponent(dateLabel))
                                                        .addComponent(userLabel))
                                        .addContainerGap(20, Short.MAX_VALUE)));

        summaryPanel.setOpaque(false);
        configureCard(
                appointmentsCard,
                appointmentsValueLabel,
                appointmentsCaptionLabel,
                "12",
                "Today's appointments");
        configureCard(
                patientsCard,
                patientsValueLabel,
                patientsCaptionLabel,
                "248",
                "Registered patients");
        configureCard(pendingCard, pendingValueLabel, pendingCaptionLabel, "5", "Pending payments");
        configureCard(
                revenueCard,
                revenueValueLabel,
                revenueCaptionLabel,
                "LKR 84,500",
                "Today's revenue");
        javax.swing.GroupLayout summaryPanelLayout = new javax.swing.GroupLayout(summaryPanel);
        summaryPanel.setLayout(summaryPanelLayout);
        summaryPanelLayout.setHorizontalGroup(
                summaryPanelLayout
                        .createSequentialGroup()
                        .addComponent(
                                appointmentsCard,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                190,
                                Short.MAX_VALUE)
                        .addGap(16)
                        .addComponent(
                                patientsCard,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                190,
                                Short.MAX_VALUE)
                        .addGap(16)
                        .addComponent(
                                pendingCard,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                190,
                                Short.MAX_VALUE)
                        .addGap(16)
                        .addComponent(
                                revenueCard,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                190,
                                Short.MAX_VALUE));
        summaryPanelLayout.setVerticalGroup(
                summaryPanelLayout
                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(
                                appointmentsCard,
                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                116,
                                javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(
                                patientsCard,
                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                116,
                                javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(
                                pendingCard,
                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                116,
                                javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(
                                revenueCard,
                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                116,
                                javax.swing.GroupLayout.PREFERRED_SIZE));

        schedulePanel.setBackground(Color.WHITE);
        scheduleTitleLabel.setFont(new java.awt.Font("Segoe UI", 1, 19));
        scheduleTitleLabel.setForeground(new Color(16, 63, 70));
        scheduleTitleLabel.setText("Today's appointments");
        scheduleHintLabel.setForeground(new Color(99, 111, 112));
        scheduleHintLabel.setText("Upcoming visits scheduled for the clinic");
        newAppointmentButton.setBackground(new Color(239, 124, 69));
        newAppointmentButton.setFont(new java.awt.Font("Segoe UI", 1, 13));
        newAppointmentButton.setForeground(Color.WHITE);
        newAppointmentButton.setText("+ New appointment");
        newAppointmentButton.setBorderPainted(false);
        appointmentsTable.setFont(new java.awt.Font("Segoe UI", 0, 13));
        appointmentsTable.setModel(
                new javax.swing.table.DefaultTableModel(
                        new Object[][] {},
                        new String[] {
                            "Time", "Appointment", "Patient", "Dentist", "Treatment", "Status"
                        }) {
                    final boolean[] canEdit =
                            new boolean[] {false, false, false, false, false, false};

                    public boolean isCellEditable(int rowIndex, int columnIndex) {
                        return canEdit[columnIndex];
                    }
                });
        appointmentsTable.setRowHeight(34);
        appointmentsTable.setSelectionBackground(new Color(214, 230, 228));
        appointmentsTable.setSelectionForeground(new Color(16, 63, 70));
        tableScrollPane.setViewportView(appointmentsTable);

        javax.swing.GroupLayout schedulePanelLayout = new javax.swing.GroupLayout(schedulePanel);
        schedulePanel.setLayout(schedulePanelLayout);
        schedulePanelLayout.setHorizontalGroup(
                schedulePanelLayout
                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(
                                schedulePanelLayout
                                        .createSequentialGroup()
                                        .addGap(22, 22, 22)
                                        .addGroup(
                                                schedulePanelLayout
                                                        .createParallelGroup(
                                                                javax.swing.GroupLayout.Alignment
                                                                        .LEADING)
                                                        .addComponent(tableScrollPane)
                                                        .addGroup(
                                                                schedulePanelLayout
                                                                        .createSequentialGroup()
                                                                        .addGroup(
                                                                                schedulePanelLayout
                                                                                        .createParallelGroup(
                                                                                                javax
                                                                                                        .swing
                                                                                                        .GroupLayout
                                                                                                        .Alignment
                                                                                                        .LEADING)
                                                                                        .addComponent(
                                                                                                scheduleTitleLabel)
                                                                                        .addComponent(
                                                                                                scheduleHintLabel))
                                                                        .addPreferredGap(
                                                                                javax.swing
                                                                                        .LayoutStyle
                                                                                        .ComponentPlacement
                                                                                        .RELATED,
                                                                                javax.swing
                                                                                        .GroupLayout
                                                                                        .DEFAULT_SIZE,
                                                                                Short.MAX_VALUE)
                                                                        .addComponent(
                                                                                newAppointmentButton,
                                                                                javax.swing
                                                                                        .GroupLayout
                                                                                        .PREFERRED_SIZE,
                                                                                158,
                                                                                javax.swing
                                                                                        .GroupLayout
                                                                                        .PREFERRED_SIZE)))
                                        .addGap(22, 22, 22)));
        schedulePanelLayout.setVerticalGroup(
                schedulePanelLayout
                        .createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(
                                schedulePanelLayout
                                        .createParallelGroup(
                                                javax.swing.GroupLayout.Alignment.CENTER)
                                        .addGroup(
                                                schedulePanelLayout
                                                        .createSequentialGroup()
                                                        .addComponent(scheduleTitleLabel)
                                                        .addPreferredGap(
                                                                javax.swing.LayoutStyle
                                                                        .ComponentPlacement.RELATED)
                                                        .addComponent(scheduleHintLabel))
                                        .addComponent(
                                                newAppointmentButton,
                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                38,
                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(
                                tableScrollPane,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                250,
                                Short.MAX_VALUE)
                        .addGap(22, 22, 22));

        javax.swing.GroupLayout contentPanelLayout = new javax.swing.GroupLayout(contentPanel);
        contentPanel.setLayout(contentPanelLayout);
        contentPanelLayout.setHorizontalGroup(
                contentPanelLayout
                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(
                                headerPanel,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                Short.MAX_VALUE)
                        .addGroup(
                                contentPanelLayout
                                        .createSequentialGroup()
                                        .addGap(26, 26, 26)
                                        .addGroup(
                                                contentPanelLayout
                                                        .createParallelGroup(
                                                                javax.swing.GroupLayout.Alignment
                                                                        .LEADING)
                                                        .addComponent(
                                                                summaryPanel,
                                                                javax.swing.GroupLayout
                                                                        .DEFAULT_SIZE,
                                                                javax.swing.GroupLayout
                                                                        .DEFAULT_SIZE,
                                                                Short.MAX_VALUE)
                                                        .addComponent(
                                                                schedulePanel,
                                                                javax.swing.GroupLayout
                                                                        .DEFAULT_SIZE,
                                                                javax.swing.GroupLayout
                                                                        .DEFAULT_SIZE,
                                                                Short.MAX_VALUE))
                                        .addGap(26, 26, 26)));
        contentPanelLayout.setVerticalGroup(
                contentPanelLayout
                        .createSequentialGroup()
                        .addComponent(
                                headerPanel,
                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                94,
                                javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(24, 24, 24)
                        .addComponent(
                                summaryPanel,
                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                116,
                                javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(22, 22, 22)
                        .addComponent(
                                schedulePanel,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                Short.MAX_VALUE)
                        .addGap(26, 26, 26));

        javax.swing.GroupLayout rootPanelLayout = new javax.swing.GroupLayout(rootPanel);
        rootPanel.setLayout(rootPanelLayout);
        rootPanelLayout.setHorizontalGroup(
                rootPanelLayout
                        .createSequentialGroup()
                        .addComponent(
                                sidebarPanel,
                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                238,
                                javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(
                                contentPanel,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                Short.MAX_VALUE));
        rootPanelLayout.setVerticalGroup(
                rootPanelLayout
                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(
                                sidebarPanel,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                Short.MAX_VALUE)
                        .addComponent(
                                contentPanel,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                Short.MAX_VALUE));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(
                                rootPanel,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                Short.MAX_VALUE));
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(
                                rootPanel,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                Short.MAX_VALUE));
        pack();
    } // </editor-fold>//GEN-END:initComponents

    private void configureNavigationButton(
            javax.swing.JButton button, String text, boolean selected) {
        button.setBackground(selected ? new Color(239, 124, 69) : new Color(16, 63, 70));
        button.setFont(new java.awt.Font("Segoe UI", selected ? 1 : 0, 14));
        button.setForeground(Color.WHITE);
        button.setText(text);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        button.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    }

    private void configureCard(
            javax.swing.JPanel card,
            javax.swing.JLabel value,
            javax.swing.JLabel caption,
            String number,
            String text) {
        card.setBackground(Color.WHITE);
        card.setBorder(
                javax.swing.BorderFactory.createMatteBorder(0, 4, 0, 0, new Color(239, 124, 69)));
        value.setFont(new java.awt.Font("Segoe UI", 1, 24));
        value.setForeground(new Color(16, 63, 70));
        value.setText(number);
        caption.setFont(new java.awt.Font("Segoe UI", 0, 13));
        caption.setForeground(new Color(99, 111, 112));
        caption.setText(text);
        javax.swing.GroupLayout cardLayout = new javax.swing.GroupLayout(card);
        card.setLayout(cardLayout);
        cardLayout.setHorizontalGroup(
                cardLayout
                        .createSequentialGroup()
                        .addGap(18)
                        .addGroup(
                                cardLayout
                                        .createParallelGroup(
                                                javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(value)
                                        .addComponent(caption))
                        .addContainerGap(12, Short.MAX_VALUE));
        cardLayout.setVerticalGroup(
                cardLayout
                        .createSequentialGroup()
                        .addGap(24)
                        .addComponent(value)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(caption)
                        .addContainerGap(22, Short.MAX_VALUE));
    }

    private void logoutButtonActionPerformed(java.awt.event.ActionEvent evt) {
        sunrise.dental.clinic.ui.dialog.ConfirmationDialog dialog =
                new sunrise.dental.clinic.ui.dialog.ConfirmationDialog(
                        this,
                        "Log out?",
                        "Your current session will end and unsaved changes may be lost.",
                        "Log out");
        dialog.setVisible(true);
        if (dialog.isConfirmed()) {
            sunrise.dental.clinic.service.AuditService.getInstance()
                    .record("LOGOUT", "USER_SESSION", null, "User logged out successfully");
            sunrise.dental.clinic.service.SessionContext.clear();
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "You have logged out successfully.",
                    "Logout successful",
                    javax.swing.JOptionPane.INFORMATION_MESSAGE);
            new LoginFrame().setVisible(true);
            dispose();
        }
    }

    private void configurePageNavigation() {
        javax.swing.JPanel dashboardPanel = new javax.swing.JPanel();
        dashboardPanel.setBackground(new Color(242, 246, 245));
        javax.swing.GroupLayout dashboardLayout = new javax.swing.GroupLayout(dashboardPanel);
        dashboardPanel.setLayout(dashboardLayout);
        dashboardLayout.setHorizontalGroup(
                dashboardLayout
                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(
                                headerPanel,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                Short.MAX_VALUE)
                        .addGroup(
                                dashboardLayout
                                        .createSequentialGroup()
                                        .addGap(26)
                                        .addGroup(
                                                dashboardLayout
                                                        .createParallelGroup(
                                                                javax.swing.GroupLayout.Alignment
                                                                        .LEADING)
                                                        .addComponent(
                                                                summaryPanel,
                                                                javax.swing.GroupLayout
                                                                        .DEFAULT_SIZE,
                                                                javax.swing.GroupLayout
                                                                        .DEFAULT_SIZE,
                                                                Short.MAX_VALUE)
                                                        .addComponent(
                                                                schedulePanel,
                                                                javax.swing.GroupLayout
                                                                        .DEFAULT_SIZE,
                                                                javax.swing.GroupLayout
                                                                        .DEFAULT_SIZE,
                                                                Short.MAX_VALUE))
                                        .addGap(26)));
        dashboardLayout.setVerticalGroup(
                dashboardLayout
                        .createSequentialGroup()
                        .addComponent(headerPanel, 94, 94, 94)
                        .addGap(24)
                        .addComponent(summaryPanel, 116, 116, 116)
                        .addGap(22)
                        .addComponent(
                                schedulePanel,
                                0,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                Short.MAX_VALUE)
                        .addGap(26));

        contentPanel.removeAll();
        contentPanel.setLayout(new CardLayout());
        contentPanel.add(dashboardPanel, "dashboard");
        String role = sunrise.dental.clinic.service.SessionContext.getRole();
        boolean administrator = "Administrator".equalsIgnoreCase(role);
        boolean receptionist = "Receptionist".equalsIgnoreCase(role);
        boolean dentist = "Dentist".equalsIgnoreCase(role);
        boolean cashier = "Cashier".equalsIgnoreCase(role);

        if (administrator || receptionist || dentist) {
            contentPanel.add(new PatientsPanel(), "patients");
            contentPanel.add(new AppointmentsPanel(), "appointments");
        }
        if (administrator || dentist) {
            contentPanel.add(new ClinicalRecordPanel(), "clinical");
        }
        if (administrator || receptionist || cashier) {
            contentPanel.add(new BillingPanel(), "billing");
        }
        if (administrator) {
            contentPanel.add(new ReportsPanel(), "reports");
            contentPanel.add(new UserManagementPanel(), "users");
            contentPanel.add(new ClinicSetupPanel(), "setup");
            auditHistoryPanel = new AuditHistoryPanel();
            contentPanel.add(auditHistoryPanel, "audit");
        }
        contentPanel.add(new HelpPanel(), "help");
        contentPanel.add(new ProfilePanel(), "profile");

        dashboardButton.addActionListener(
                evt -> {
                    showPage("dashboard");
                    refreshDashboard();
                });
        patientsButton.addActionListener(evt -> showPage("patients"));
        appointmentsButton.addActionListener(evt -> showPage("appointments"));
        clinicalButton.addActionListener(evt -> showPage("clinical"));
        billingButton.addActionListener(evt -> showPage("billing"));
        reportsButton.addActionListener(evt -> showPage("reports"));
        usersButton.addActionListener(evt -> showPage("users"));
        auditButton.addActionListener(
                evt -> {
                    if (auditHistoryPanel == null) {
                        return;
                    }
                    showPage("audit");
                    auditHistoryPanel.refresh();
                });
        helpButton.addActionListener(evt -> showPage("help"));
        userLabel.setToolTipText("Click to open My Profile");
        userLabel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        userLabel.addMouseListener(
                new java.awt.event.MouseAdapter() {
                    @Override
                    public void mouseClicked(java.awt.event.MouseEvent event) {
                        showPage("profile");
                    }
                });
        backButton.addActionListener(evt -> showPage("dashboard"));
        exitButton.addActionListener(evt -> exitApplication());
        newAppointmentButton.addActionListener(evt -> openDashboardAppointmentDialog());
    }

    public final void applyRole(String role) {
        boolean administrator = "Administrator".equalsIgnoreCase(role);
        boolean receptionist = "Receptionist".equalsIgnoreCase(role);
        boolean dentist = "Dentist".equalsIgnoreCase(role);
        boolean cashier = "Cashier".equalsIgnoreCase(role);

        patientsButton.setVisible(administrator || receptionist || dentist);
        appointmentsButton.setVisible(administrator || receptionist || dentist);
        clinicalButton.setVisible(administrator || dentist);
        billingButton.setVisible(administrator || receptionist || cashier);
        reportsButton.setVisible(administrator);
        usersButton.setVisible(administrator);
        auditButton.setVisible(administrator);

        newAppointmentButton.setVisible(administrator || receptionist);
        appointmentsButton.setText(dentist ? "My Schedule" : "Appointments");

        String fullName = sunrise.dental.clinic.service.SessionContext.getFullName();
        String sessionName =
                fullName == null || fullName.isBlank() ? role : fullName + " (" + role + ")";
        userLabel.setText("●  " + sessionName + "  |  Active session");
        userLabel.setToolTipText("Signed in with " + role + " permissions");
    }

    private void showPage(String page) {
        ((CardLayout) contentPanel.getLayout()).show(contentPanel, page);
    }

    public void showDashboard() {
        showPage("dashboard");
        refreshDashboard();
    }

    public void showClinicSetup() {
        if (!"Administrator".equalsIgnoreCase(
                sunrise.dental.clinic.service.SessionContext.getRole())) {
            JOptionPane.showMessageDialog(
                    this,
                    "Only an administrator can open clinic setup.",
                    "Access denied",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        showPage("setup");
    }

    private void openDashboardAppointmentDialog() {
        sunrise.dental.clinic.ui.dialog.AppointmentDialog dialog =
                new sunrise.dental.clinic.ui.dialog.AppointmentDialog(this, true);
        dialog.setVisible(true);
        if (dialog.isSaved()) {
            refreshDashboard();
        }
    }

    private void refreshDashboard() {
        LocalDate dashboardDate = LocalDate.now();
        setDashboardLoading(dashboardDate);

        new SwingWorker<DashboardData, Void>() {
            @Override
            protected DashboardData doInBackground() throws Exception {
                return dashboardService.load(dashboardDate);
            }

            @Override
            protected void done() {
                try {
                    displayDashboard(get());
                } catch (Exception exception) {
                    displayDashboardError();
                    JOptionPane.showMessageDialog(
                            MainFrame.this,
                            "Dashboard data could not be loaded. Check the database connection.",
                            "Dashboard unavailable",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }

    private void setDashboardLoading(LocalDate date) {
        dateLabel.setText("Loading clinic overview for " + DASHBOARD_DATE.format(date) + "...");
        appointmentsValueLabel.setText("...");
        patientsValueLabel.setText("...");
        pendingValueLabel.setText("...");
        revenueValueLabel.setText("...");
        scheduleHintLabel.setText("Loading today's appointments...");
        newAppointmentButton.setEnabled(false);
    }

    private void displayDashboard(DashboardData dashboard) {
        dateLabel.setText("Clinic overview for " + DASHBOARD_DATE.format(dashboard.date()));
        appointmentsValueLabel.setText(Long.toString(dashboard.summary().appointmentCount()));
        patientsValueLabel.setText(Long.toString(dashboard.summary().patientCount()));
        pendingValueLabel.setText(Long.toString(dashboard.summary().pendingPaymentCount()));
        revenueValueLabel.setText(formatCurrency(dashboard.summary().revenue()));
        updateScheduleTable(dashboard.schedule());
        scheduleHintLabel.setText(
                dashboard.schedule().isEmpty()
                        ? "No appointments scheduled for today"
                        : dashboard.schedule().size() + " visits scheduled for today");
        newAppointmentButton.setEnabled(true);
    }

    private void updateScheduleTable(List<ScheduleRow> schedule) {
        DefaultTableModel model = (DefaultTableModel) appointmentsTable.getModel();
        model.setRowCount(0);

        for (ScheduleRow appointment : schedule) {
            model.addRow(
                    new Object[] {
                        APPOINTMENT_TIME.format(appointment.scheduledStart()),
                        appointment.appointmentNumber(),
                        appointment.patientName(),
                        appointment.dentistName(),
                        appointment.treatmentName(),
                        displayStatus(appointment.status())
                    });
        }
    }

    private void displayDashboardError() {
        appointmentsValueLabel.setText("—");
        patientsValueLabel.setText("—");
        pendingValueLabel.setText("—");
        revenueValueLabel.setText("—");
        scheduleHintLabel.setText("Dashboard data is currently unavailable");
        ((DefaultTableModel) appointmentsTable.getModel()).setRowCount(0);
        newAppointmentButton.setEnabled(true);
    }

    private String formatCurrency(BigDecimal amount) {
        NumberFormat formatter = NumberFormat.getNumberInstance(Locale.US);
        formatter.setMinimumFractionDigits(2);
        formatter.setMaximumFractionDigits(2);
        return "LKR " + formatter.format(amount);
    }

    private String displayStatus(String status) {
        String text = status.toLowerCase(Locale.ROOT).replace('_', ' ');
        return Character.toUpperCase(text.charAt(0)) + text.substring(1);
    }

    private void exitApplication() {
        sunrise.dental.clinic.ui.dialog.ConfirmationDialog dialog =
                new sunrise.dental.clinic.ui.dialog.ConfirmationDialog(
                        this,
                        "Exit application?",
                        "Save any current work before closing the clinic application.",
                        "Exit");
        dialog.setVisible(true);
        if (dialog.isConfirmed()) dispose();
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
        java.awt.EventQueue.invokeLater(() -> new MainFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton appointmentsButton;
    private javax.swing.JButton auditButton;
    private javax.swing.JPanel appointmentsCard;
    private javax.swing.JLabel appointmentsCaptionLabel;
    private javax.swing.JTable appointmentsTable;
    private javax.swing.JLabel appointmentsValueLabel;
    private javax.swing.JButton billingButton;
    private javax.swing.JButton backButton;
    private javax.swing.JLabel brandLabel;
    private javax.swing.JButton clinicalButton;
    private javax.swing.JPanel contentPanel;
    private javax.swing.JButton dashboardButton;
    private javax.swing.JLabel dateLabel;
    private javax.swing.JButton exitButton;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JButton helpButton;
    private javax.swing.JButton logoutButton;
    private javax.swing.JButton newAppointmentButton;
    private javax.swing.JLabel pageTitleLabel;
    private javax.swing.JButton patientsButton;
    private javax.swing.JPanel patientsCard;
    private javax.swing.JLabel patientsCaptionLabel;
    private javax.swing.JLabel patientsValueLabel;
    private javax.swing.JPanel pendingCard;
    private javax.swing.JLabel pendingCaptionLabel;
    private javax.swing.JLabel pendingValueLabel;
    private javax.swing.JLabel portalLabel;
    private javax.swing.JButton reportsButton;
    private javax.swing.JPanel revenueCard;
    private javax.swing.JLabel revenueCaptionLabel;
    private javax.swing.JLabel revenueValueLabel;
    private javax.swing.JPanel rootPanel;
    private javax.swing.JLabel scheduleHintLabel;
    private javax.swing.JPanel schedulePanel;
    private javax.swing.JLabel scheduleTitleLabel;
    private javax.swing.JPanel sidebarPanel;
    private javax.swing.JPanel summaryPanel;
    private javax.swing.JScrollPane tableScrollPane;
    private javax.swing.JLabel userLabel;
    private javax.swing.JButton usersButton;
    // End of variables declaration//GEN-END:variables

    private AuditHistoryPanel auditHistoryPanel;
}
