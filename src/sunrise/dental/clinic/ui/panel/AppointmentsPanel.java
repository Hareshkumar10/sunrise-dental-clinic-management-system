package sunrise.dental.clinic.ui.panel;

import sunrise.dental.clinic.dao.AppointmentDao.DentistOption;
import sunrise.dental.clinic.model.Appointment;
import sunrise.dental.clinic.service.AppointmentService;
import sunrise.dental.clinic.ui.components.DatePickerField;
import sunrise.dental.clinic.ui.dialog.AppointmentDialog;

import java.awt.Color;
import java.awt.Frame;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.SwingWorker;
import javax.swing.table.DefaultTableModel;

/** Appointment scheduling and daily-list design. */
public class AppointmentsPanel extends javax.swing.JPanel {

    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("hh:mm a");
    private final AppointmentService appointmentService = new AppointmentService();
    private final boolean canManageAppointments = canManageAppointments();
    private final List<DentistOption> filterDentists = new ArrayList<>();
    private List<Appointment> displayedAppointments = new ArrayList<>();

    public AppointmentsPanel() {
        initComponents();
        setPreferredSize(sunrise.dental.clinic.ui.theme.UiConstants.PAGE_SIZE);
        addButton.setVisible(canManageAppointments);
        checkInButton.setVisible(canManageAppointments);
        rescheduleButton.setVisible(canManageAppointments);
        cancelButton.setVisible(canManageAppointments);
        statusButton.setVisible(canUpdateVisitStatus());
        dateField.setDate(LocalDate.now());
        addButton.addActionListener(e -> openAppointmentDialog(null));
        rescheduleButton.addActionListener(
                e -> {
                    Appointment appointment = selectedAppointment();
                    if (appointment != null) openAppointmentDialog(appointment);
                });
        clearButton.addActionListener(e -> clearFilters());
        cancelButton.addActionListener(e -> cancelSelected());
        checkInButton.addActionListener(e -> checkInSelected());
        applyButton.addActionListener(e -> applyFilters());
        printButton.addActionListener(e -> printSchedule());
        detailsButton.addActionListener(e -> showDetails());
        statusButton.addActionListener(e -> changeVisitStatus());
        appointmentsTable.getSelectionModel().addListSelectionListener(e -> updateActionState());
        loadDentistsAndSchedule();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        headerPanel = new javax.swing.JPanel();
        titleLabel = new javax.swing.JLabel();
        subtitleLabel = new javax.swing.JLabel();
        addButton = new javax.swing.JButton();
        filtersPanel = new javax.swing.JPanel();
        dateLabel = new javax.swing.JLabel();
        dateField = new DatePickerField();
        dentistLabel = new javax.swing.JLabel();
        dentistComboBox = new javax.swing.JComboBox<>();
        statusLabel = new javax.swing.JLabel();
        statusComboBox = new javax.swing.JComboBox<>();
        applyButton = new javax.swing.JButton();
        clearButton = new javax.swing.JButton();
        schedulePanel = new javax.swing.JPanel();
        scheduleTitleLabel = new javax.swing.JLabel();
        countLabel = new javax.swing.JLabel();
        tableScrollPane = new javax.swing.JScrollPane();
        appointmentsTable = new javax.swing.JTable();
        checkInButton = new javax.swing.JButton();
        rescheduleButton = new javax.swing.JButton();
        cancelButton = new javax.swing.JButton();
        printButton = new javax.swing.JButton();
        detailsButton = new javax.swing.JButton();
        statusButton = new javax.swing.JButton();

        setBackground(new Color(242, 246, 245));
        setMinimumSize(new java.awt.Dimension(820, 600));
        headerPanel.setBackground(Color.WHITE);
        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 27));
        titleLabel.setForeground(new Color(16, 63, 70));
        titleLabel.setText("Appointments");
        subtitleLabel.setForeground(new Color(99, 111, 112));
        subtitleLabel.setText("Manage bookings and monitor the daily clinic schedule");
        stylePrimary(addButton, "+ New appointment");
        javax.swing.GroupLayout h = new javax.swing.GroupLayout(headerPanel);
        headerPanel.setLayout(h);
        h.setHorizontalGroup(
                h.createSequentialGroup()
                        .addGap(28)
                        .addGroup(
                                h.createParallelGroup()
                                        .addComponent(titleLabel)
                                        .addComponent(subtitleLabel))
                        .addPreferredGap(
                                javax.swing.LayoutStyle.ComponentPlacement.RELATED,
                                250,
                                Short.MAX_VALUE)
                        .addComponent(addButton, 165, 165, 165)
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
                                        .addComponent(addButton, 40, 40, 40))
                        .addGap(20));

        filtersPanel.setBackground(Color.WHITE);
        configureLabel(dateLabel, "Schedule date");
        configureLabel(dentistLabel, "Dentist");
        configureLabel(statusLabel, "Status");
        dentistComboBox.setModel(
                new javax.swing.DefaultComboBoxModel<>(new String[] {"All dentists"}));
        statusComboBox.setModel(
                new javax.swing.DefaultComboBoxModel<>(
                        new String[] {
                            "All statuses",
                            "Scheduled",
                            "Confirmed",
                            "Checked in",
                            "Completed",
                            "Cancelled"
                        }));
        stylePrimary(applyButton, "Apply filters");
        styleSecondary(clearButton, "Clear");
        javax.swing.GroupLayout f = new javax.swing.GroupLayout(filtersPanel);
        filtersPanel.setLayout(f);
        f.setHorizontalGroup(
                f.createSequentialGroup()
                        .addGap(22)
                        .addGroup(
                                f.createParallelGroup()
                                        .addComponent(dateLabel)
                                        .addComponent(dateField, 150, 150, 150))
                        .addGap(14)
                        .addGroup(
                                f.createParallelGroup()
                                        .addComponent(dentistLabel)
                                        .addComponent(dentistComboBox, 0, 180, Short.MAX_VALUE))
                        .addGap(14)
                        .addGroup(
                                f.createParallelGroup()
                                        .addComponent(statusLabel)
                                        .addComponent(statusComboBox, 0, 170, Short.MAX_VALUE))
                        .addGap(14)
                        .addComponent(clearButton, 82, 82, 82)
                        .addGap(10)
                        .addComponent(applyButton, 112, 112, 112)
                        .addGap(22));
        f.setVerticalGroup(
                f.createSequentialGroup()
                        .addGap(18)
                        .addGroup(
                                f.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(dateLabel)
                                        .addComponent(dentistLabel)
                                        .addComponent(statusLabel))
                        .addGap(6)
                        .addGroup(
                                f.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(dateField, 38, 38, 38)
                                        .addComponent(dentistComboBox, 38, 38, 38)
                                        .addComponent(statusComboBox, 38, 38, 38)
                                        .addComponent(clearButton, 38, 38, 38)
                                        .addComponent(applyButton, 38, 38, 38))
                        .addGap(18));

        schedulePanel.setBackground(Color.WHITE);
        scheduleTitleLabel.setFont(new java.awt.Font("Segoe UI", 1, 18));
        scheduleTitleLabel.setForeground(new Color(16, 63, 70));
        scheduleTitleLabel.setText("Daily schedule");
        countLabel.setForeground(new Color(99, 111, 112));
        countLabel.setText("12 appointments");
        appointmentsTable.setModel(
                new javax.swing.table.DefaultTableModel(
                        new Object[][] {},
                        new String[] {
                            "Appointment", "Time", "Patient", "Dentist", "Treatment", "Status"
                        }) {
                    public boolean isCellEditable(int r, int c) {
                        return false;
                    }
                });
        appointmentsTable.setRowHeight(34);
        appointmentsTable.setSelectionBackground(new Color(214, 230, 228));
        tableScrollPane.setViewportView(appointmentsTable);
        stylePrimary(checkInButton, "Check in");
        styleSecondary(rescheduleButton, "Reschedule");
        styleSecondary(cancelButton, "Cancel");
        styleSecondary(printButton, "Print schedule");
        styleSecondary(detailsButton, "View details");
        styleSecondary(statusButton, "Set status");
        rescheduleButton.setToolTipText("Update or reschedule the selected appointment");
        cancelButton.setToolTipText(
                "Cancel/delete the selected appointment while retaining audit history");
        javax.swing.GroupLayout s = new javax.swing.GroupLayout(schedulePanel);
        schedulePanel.setLayout(s);
        s.setHorizontalGroup(
                s.createSequentialGroup()
                        .addGap(22)
                        .addGroup(
                                s.createParallelGroup()
                                        .addComponent(tableScrollPane)
                                        .addGroup(
                                                s.createSequentialGroup()
                                                        .addComponent(scheduleTitleLabel)
                                                        .addGap(12)
                                                        .addComponent(countLabel)
                                                        .addGap(0, 0, Short.MAX_VALUE))
                                        .addGroup(
                                                javax.swing.GroupLayout.Alignment.TRAILING,
                                                s.createSequentialGroup()
                                                         .addGap(0, 0, Short.MAX_VALUE)
                                                         .addComponent(detailsButton, 105, 105, 105)
                                                         .addGap(10)
                                                         .addComponent(statusButton, 100, 100, 100)
                                                         .addGap(10)
                                                         .addComponent(printButton, 120, 120, 120)
                                                        .addGap(10)
                                                        .addComponent(cancelButton, 95, 95, 95)
                                                        .addGap(10)
                                                        .addComponent(
                                                                rescheduleButton, 110, 110, 110)
                                                        .addGap(10)
                                                        .addComponent(
                                                                checkInButton, 100, 100, 100)))
                        .addGap(22));
        s.setVerticalGroup(
                s.createSequentialGroup()
                        .addGap(19)
                        .addGroup(
                                s.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(scheduleTitleLabel)
                                        .addComponent(countLabel))
                        .addGap(15)
                        .addComponent(tableScrollPane, 0, 220, Short.MAX_VALUE)
                        .addGap(14)
                        .addGroup(
                                s.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                         .addComponent(printButton, 36, 36, 36)
                                        .addComponent(detailsButton, 36, 36, 36)
                                        .addComponent(statusButton, 36, 36, 36)
                                        .addComponent(cancelButton, 36, 36, 36)
                                        .addComponent(rescheduleButton, 36, 36, 36)
                                        .addComponent(checkInButton, 36, 36, 36))
                        .addGap(18));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup()
                        .addComponent(headerPanel)
                        .addGroup(
                                layout.createSequentialGroup()
                                        .addGap(26)
                                        .addGroup(
                                                layout.createParallelGroup()
                                                        .addComponent(filtersPanel)
                                                        .addComponent(schedulePanel))
                                        .addGap(26)));
        layout.setVerticalGroup(
                layout.createSequentialGroup()
                        .addComponent(headerPanel, 94, 94, 94)
                        .addGap(22)
                        .addComponent(filtersPanel)
                        .addGap(20)
                        .addComponent(
                                schedulePanel,
                                0,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                Short.MAX_VALUE)
                        .addGap(26));
    } // </editor-fold>//GEN-END:initComponents

    private void configureLabel(javax.swing.JLabel l, String t) {
        l.setFont(new java.awt.Font("Segoe UI", 1, 13));
        l.setForeground(new Color(45, 59, 61));
        l.setText(t);
    }

    private void stylePrimary(javax.swing.JButton b, String t) {
        b.setBackground(new Color(239, 124, 69));
        b.setForeground(Color.WHITE);
        b.setFont(new java.awt.Font("Segoe UI", 1, 13));
        b.setText(t);
        b.setBorderPainted(false);
    }

    private void styleSecondary(javax.swing.JButton b, String t) {
        b.setBackground(Color.WHITE);
        b.setForeground(new Color(16, 63, 70));
        b.setText(t);
    }

    private void loadDentistsAndSchedule() {
        try {
            filterDentists.clear();
            filterDentists.addAll(appointmentService.getDentists());
            dentistComboBox.removeAllItems();
            dentistComboBox.addItem("All dentists");
            for (DentistOption dentist : filterDentists) dentistComboBox.addItem(dentist.name());
            applyFilters();
        } catch (SQLException exception) {
            showDatabaseError("Appointment options could not be loaded.");
        }
    }

    private void applyFilters() {
        try {
            LocalDate date = dateField.getDate();
            if (date == null) {
                throw new IllegalArgumentException("Select a schedule date.");
            }
            dateField.setBorder(javax.swing.UIManager.getBorder("TextField.border"));
            long dentistId =
                    dentistComboBox.getSelectedIndex() <= 0
                            ? 0
                            : filterDentists.get(dentistComboBox.getSelectedIndex() - 1).id();
            String status =
                    statusComboBox.getSelectedIndex() == 0
                            ? ""
                            : statusComboBox
                                    .getSelectedItem()
                                    .toString()
                                    .toUpperCase()
                                    .replace(' ', '_');
            loadAppointments(date, dentistId, status);
        } catch (IllegalArgumentException exception) {
            dateField.setBorder(
                    javax.swing.BorderFactory.createLineBorder(new Color(196, 55, 55), 2));
            JOptionPane.showMessageDialog(
                    this,
                    exception.getMessage(),
                    "Invalid date",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    private void loadAppointments(LocalDate date, long dentistId, String status) {
        setLoading(true);
        new SwingWorker<List<Appointment>, Void>() {
            @Override
            protected List<Appointment> doInBackground() throws SQLException {
                return appointmentService.findSchedule(date, dentistId, status);
            }

            @Override
            protected void done() {
                try {
                    displayedAppointments = get();
                    refreshTable();
                } catch (Exception exception) {
                    showDatabaseError("Appointments could not be loaded.");
                } finally {
                    setLoading(false);
                }
            }
        }.execute();
    }

    private void refreshTable() {
        DefaultTableModel model = (DefaultTableModel) appointmentsTable.getModel();
        model.setRowCount(0);
        for (Appointment appointment : displayedAppointments) {
            model.addRow(
                    new Object[] {
                        appointment.appointmentNumber(),
                        TIME.format(appointment.scheduledStart()),
                        appointment.patientName(),
                        appointment.dentistName(),
                        appointment.treatmentName(),
                        displayStatus(appointment.status())
                    });
        }
        countLabel.setText(displayedAppointments.isEmpty() ? "No appointments found"
                : displayedAppointments.size()
                        + (displayedAppointments.size() == 1 ? " appointment" : " appointments"));
        updateActionState();
    }

    private Appointment selectedAppointment() {
        int row = appointmentsTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Select an appointment first.",
                    "No appointment selected",
                    JOptionPane.WARNING_MESSAGE);
            return null;
        }
        return displayedAppointments.get(row);
    }

    private void openAppointmentDialog(Appointment appointment) {
        if (!canManageAppointments) {
            showAccessDenied();
            return;
        }
        java.awt.Window owner = javax.swing.SwingUtilities.getWindowAncestor(this);
        AppointmentDialog dialog = new AppointmentDialog((Frame) owner, true, appointment);
        dialog.setVisible(true);
        if (dialog.isSaved()) applyFilters();
    }

    private void checkInSelected() {
        if (!canManageAppointments) {
            showAccessDenied();
            return;
        }
        Appointment appointment = selectedAppointment();
        if (appointment == null) return;
        try {
            appointmentService.checkIn(appointment);
            JOptionPane.showMessageDialog(
                    this,
                    appointment.appointmentNumber() + " was checked in successfully.",
                    "Check-in successful",
                    JOptionPane.INFORMATION_MESSAGE);
            applyFilters();
        } catch (SQLException | IllegalArgumentException | IllegalStateException exception) {
            JOptionPane.showMessageDialog(
                    this, exception.getMessage(), "Status not changed", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cancelSelected() {
        if (!canManageAppointments) {
            showAccessDenied();
            return;
        }
        Appointment appointment = selectedAppointment();
        if (appointment == null) return;
        String reason =
                JOptionPane.showInputDialog(
                        this,
                        "Reason for cancellation:",
                        "Cancel appointment",
                        JOptionPane.QUESTION_MESSAGE);
        if (reason == null) return;
        if (!sunrise.dental.clinic.ui.util.UiActions.confirm(
                this,
                "Cancel appointment?",
                "The booking will remain in history with a Cancelled status.",
                "Cancel appointment")) return;
        try {
            appointmentService.cancel(appointment, reason);
            JOptionPane.showMessageDialog(
                    this,
                    appointment.appointmentNumber() + " was cancelled successfully.",
                    "Appointment cancelled",
                    JOptionPane.INFORMATION_MESSAGE);
            applyFilters();
        } catch (SQLException | IllegalArgumentException | IllegalStateException exception) {
            JOptionPane.showMessageDialog(
                    this,
                    exception.getMessage(),
                    "Appointment not cancelled",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFilters() {
        dateField.setDate(LocalDate.now());
        dentistComboBox.setSelectedIndex(0);
        statusComboBox.setSelectedIndex(0);
        applyFilters();
    }

    private void showDetails() {
        Appointment appointment = selectedAppointment();
        if (appointment == null) return;
        String details = "Appointment: " + appointment.appointmentNumber()
                + "\nPatient: " + appointment.patientName()
                + " (" + appointment.patientNumber() + ")"
                + "\nDentist: " + appointment.dentistName()
                + "\nTreatment: " + appointment.treatmentName()
                + "\nStart: " + appointment.scheduledStart()
                + "\nEnd: " + appointment.scheduledEnd()
                + "\nStatus: " + displayStatus(appointment.status())
                + "\nReason: " + (appointment.reason() == null ? "—" : appointment.reason());
        JOptionPane.showMessageDialog(this, details, "Appointment details",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void changeVisitStatus() {
        Appointment appointment = selectedAppointment();
        if (appointment == null) return;
        String[] choices = {"Completed", "No show"};
        String choice = (String) JOptionPane.showInputDialog(this,
                "Select the new visit status:", "Change appointment status",
                JOptionPane.QUESTION_MESSAGE, null, choices, choices[0]);
        if (choice == null) return;
        if (!sunrise.dental.clinic.ui.util.UiActions.confirm(this,
                "Change appointment status?",
                appointment.appointmentNumber() + " will be marked as " + choice + ".",
                "Change status")) return;
        try {
            appointmentService.changeVisitStatus(appointment,
                    "No show".equals(choice) ? "NO_SHOW" : "COMPLETED");
            JOptionPane.showMessageDialog(this, "Appointment status changed successfully.",
                    "Status changed", JOptionPane.INFORMATION_MESSAGE);
            applyFilters();
        } catch (SQLException | IllegalArgumentException | IllegalStateException exception) {
            JOptionPane.showMessageDialog(this, exception.getMessage(),
                    "Status not changed", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void printSchedule() {
        try {
            appointmentsTable.print();
        } catch (java.awt.print.PrinterException exception) {
            JOptionPane.showMessageDialog(
                    this,
                    "The schedule could not be printed.",
                    "Print error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void setLoading(boolean loading) {
        applyButton.setEnabled(!loading);
        countLabel.setText(loading ? "Loading..." : countLabel.getText());
    }

    private void updateActionState() {
        boolean selected = appointmentsTable != null && appointmentsTable.getSelectedRow() >= 0;
        if (checkInButton != null) {
            checkInButton.setEnabled(selected && canManageAppointments);
            rescheduleButton.setEnabled(selected && canManageAppointments);
            cancelButton.setEnabled(selected && canManageAppointments);
            detailsButton.setEnabled(selected);
            statusButton.setEnabled(selected && canUpdateVisitStatus());
        }
    }

    private boolean canManageAppointments() {
        String role = sunrise.dental.clinic.service.SessionContext.getRole();
        return "Administrator".equalsIgnoreCase(role) || "Receptionist".equalsIgnoreCase(role);
    }

    private boolean canUpdateVisitStatus() {
        String role = sunrise.dental.clinic.service.SessionContext.getRole();
        return "Administrator".equalsIgnoreCase(role)
                || "Receptionist".equalsIgnoreCase(role)
                || "Dentist".equalsIgnoreCase(role);
    }

    private void showAccessDenied() {
        JOptionPane.showMessageDialog(
                this,
                "Your role can view appointments but cannot change them.",
                "Access denied",
                JOptionPane.WARNING_MESSAGE);
    }

    private String displayStatus(String status) {
        String text = status.toLowerCase().replace('_', ' ');
        return Character.toUpperCase(text.charAt(0)) + text.substring(1);
    }

    private void showDatabaseError(String message) {
        JOptionPane.showMessageDialog(
                this,
                message + " Check the database connection.",
                "Appointments unavailable",
                JOptionPane.ERROR_MESSAGE);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addButton,
            applyButton,
            cancelButton,
            checkInButton,
             clearButton,
            detailsButton,
             printButton,
            rescheduleButton,
            statusButton;
    private javax.swing.JTable appointmentsTable;
    private javax.swing.JLabel countLabel,
            dateLabel,
            dentistLabel,
            scheduleTitleLabel,
            statusLabel,
            subtitleLabel,
            titleLabel;
    private DatePickerField dateField;
    private javax.swing.JComboBox<String> dentistComboBox, statusComboBox;
    private javax.swing.JPanel filtersPanel, headerPanel, schedulePanel;
    private javax.swing.JScrollPane tableScrollPane;
    // End of variables declaration//GEN-END:variables
}
