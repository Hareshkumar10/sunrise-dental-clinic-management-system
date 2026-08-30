package sunrise.dental.clinic.ui.dialog;

import sunrise.dental.clinic.dao.AppointmentDao.DentistOption;
import sunrise.dental.clinic.dao.AppointmentDao.TreatmentOption;
import sunrise.dental.clinic.model.Appointment;
import sunrise.dental.clinic.model.Patient;
import sunrise.dental.clinic.service.AppointmentService;
import sunrise.dental.clinic.service.PatientService;
import sunrise.dental.clinic.ui.components.DatePickerField;
import sunrise.dental.clinic.ui.components.TimePickerField;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import javax.swing.JOptionPane;

/** Creates and reschedules appointments after checking dentist availability. */
public final class AppointmentDialog extends javax.swing.JDialog {
    private static final class PatientOption {
        private final long id;
        private final String text;
        PatientOption(long patientId, String displayText) { id = patientId; text = displayText; }
        long id() { return id; }
        String text() { return text; }
        @Override public String toString() { return text; }
    }

    private final AppointmentService appointmentService = new AppointmentService();
    private final PatientService patientService = new PatientService();
    private final Appointment existingAppointment;
    private boolean saved;

    public AppointmentDialog(java.awt.Frame parent, boolean modal) { this(parent, modal, null); }

    public AppointmentDialog(java.awt.Frame parent, boolean modal, Appointment appointment) {
        super(parent, modal); existingAppointment = appointment;
        initComponents(); configureDialog(); loadOptions();
    }

    public boolean isSaved() { return saved; }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        headerPanel = new javax.swing.JPanel(); titleLabel = new javax.swing.JLabel();
        subtitleLabel = new javax.swing.JLabel(); formPanel = new javax.swing.JPanel();
        patientLabel = new javax.swing.JLabel(); patientCombo = new javax.swing.JComboBox<>();
        selectionLabelPanel = new javax.swing.JPanel(); dentistLabel = new javax.swing.JLabel();
        treatmentLabel = new javax.swing.JLabel(); selectionFieldPanel = new javax.swing.JPanel();
        dentistCombo = new javax.swing.JComboBox<>(); treatmentCombo = new javax.swing.JComboBox<>();
        scheduleLabelPanel = new javax.swing.JPanel(); dateLabel = new javax.swing.JLabel();
        timeLabel = new javax.swing.JLabel(); scheduleFieldPanel = new javax.swing.JPanel();
        dateField = new DatePickerField(); timeField = new TimePickerField();
        reasonLabel = new javax.swing.JLabel(); reasonScrollPane = new javax.swing.JScrollPane();
        reasonArea = new javax.swing.JTextArea(); availabilityPanel = new javax.swing.JPanel();
        availabilityLabel = new javax.swing.JLabel(); checkButton = new javax.swing.JButton();
        footerPanel = new javax.swing.JPanel(); errorLabel = new javax.swing.JLabel();
        cancelButton = new javax.swing.JButton(); saveButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Appointment | Sunrise Dental Clinic"); setMinimumSize(new Dimension(720, 640));
        setResizable(false); headerPanel.setLayout(new java.awt.GridLayout(2, 1, 0, 5));
        titleLabel.setText("New appointment"); headerPanel.add(titleLabel);
        subtitleLabel.setText("Choose a patient, dentist, treatment and available time");
        headerPanel.add(subtitleLabel); getContentPane().add(headerPanel, java.awt.BorderLayout.NORTH);

        formPanel.setLayout(new java.awt.GridLayout(9, 1, 0, 7));
        patientLabel.setText("Patient *"); formPanel.add(patientLabel); formPanel.add(patientCombo);
        selectionLabelPanel.setLayout(new java.awt.GridLayout(1, 2, 12, 0));
        dentistLabel.setText("Dentist *"); selectionLabelPanel.add(dentistLabel);
        treatmentLabel.setText("Treatment *"); selectionLabelPanel.add(treatmentLabel);
        formPanel.add(selectionLabelPanel); selectionFieldPanel.setLayout(new java.awt.GridLayout(1, 2, 12, 0));
        selectionFieldPanel.add(dentistCombo); selectionFieldPanel.add(treatmentCombo); formPanel.add(selectionFieldPanel);
        scheduleLabelPanel.setLayout(new java.awt.GridLayout(1, 2, 12, 0));
        dateLabel.setText("Appointment date *"); scheduleLabelPanel.add(dateLabel);
        timeLabel.setText("Start time *"); scheduleLabelPanel.add(timeLabel); formPanel.add(scheduleLabelPanel);
        scheduleFieldPanel.setLayout(new java.awt.GridLayout(1, 2, 12, 0));
        scheduleFieldPanel.add(dateField); scheduleFieldPanel.add(timeField); formPanel.add(scheduleFieldPanel);
        reasonLabel.setText("Reason / notes"); formPanel.add(reasonLabel); reasonArea.setRows(3);
        reasonArea.setLineWrap(true); reasonArea.setWrapStyleWord(true); reasonScrollPane.setViewportView(reasonArea);
        formPanel.add(reasonScrollPane); availabilityPanel.setLayout(new java.awt.BorderLayout(10, 0));
        availabilityLabel.setText("Select the details, then check availability.");
        availabilityPanel.add(availabilityLabel, java.awt.BorderLayout.CENTER);
        checkButton.setText("Check availability"); availabilityPanel.add(checkButton, java.awt.BorderLayout.EAST);
        formPanel.add(availabilityPanel); getContentPane().add(formPanel, java.awt.BorderLayout.CENTER);

        footerPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 10, 12));
        errorLabel.setText(" "); footerPanel.add(errorLabel); cancelButton.setText("Cancel");
        footerPanel.add(cancelButton); saveButton.setText("Save appointment"); footerPanel.add(saveButton);
        getContentPane().add(footerPanel, java.awt.BorderLayout.SOUTH); pack();
    }// </editor-fold>//GEN-END:initComponents

    private void configureDialog() {
        boolean editing = existingAppointment != null;
        String action = editing ? "Reschedule appointment" : "New appointment";
        setTitle(action + " | Sunrise Dental Clinic"); setSize(720, 640); setMinimumSize(getSize());
        headerPanel.setBackground(new Color(16, 63, 70));
        headerPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 25, 18, 25));
        titleLabel.setText(action); titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE); subtitleLabel.setForeground(new Color(214, 230, 228));
        formPanel.setBackground(Color.WHITE); formPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 25, 18, 25));
        availabilityPanel.setBackground(new Color(244, 247, 246));
        availabilityPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));
        availabilityLabel.setForeground(new Color(16, 63, 70)); errorLabel.setForeground(new Color(178, 50, 50));
        styleLabels(); cancelButton.setPreferredSize(new Dimension(100, 38));
        saveButton.setText(editing ? "Update appointment" : "Save appointment");
        saveButton.setPreferredSize(new Dimension(155, 38)); saveButton.setBackground(new Color(239, 124, 69));
        saveButton.setForeground(Color.WHITE); saveButton.setBorderPainted(false);
        cancelButton.addActionListener(event -> dispose()); checkButton.addActionListener(event -> checkAvailability());
        saveButton.addActionListener(event -> saveAppointment()); getRootPane().setDefaultButton(saveButton);
        setLocationRelativeTo(getOwner());
    }

    private void styleLabels() {
        for (javax.swing.JLabel label : new javax.swing.JLabel[] {patientLabel, dentistLabel,
                treatmentLabel, dateLabel, timeLabel, reasonLabel}) {
            label.setFont(new Font("Segoe UI", Font.BOLD, 13)); label.setForeground(new Color(45, 59, 61));
        }
    }

    private void loadOptions() {
        saveButton.setEnabled(false);
        try {
            List<Patient> patients = patientService.findActivePatients("");
            for (Patient patient : patients) patientCombo.addItem(new PatientOption(patient.id(),
                    patient.patientNumber() + " — " + patient.fullName()));
            for (DentistOption dentist : appointmentService.getDentists()) dentistCombo.addItem(dentist);
            for (TreatmentOption treatment : appointmentService.getTreatments()) treatmentCombo.addItem(treatment);
            if (existingAppointment == null) dateField.setDate(LocalDate.now().plusDays(1));
            else populateExisting();
            saveButton.setEnabled(patientCombo.getItemCount() > 0 && dentistCombo.getItemCount() > 0
                    && treatmentCombo.getItemCount() > 0);
            if (!saveButton.isEnabled()) errorLabel.setText("Active patient, dentist and treatment records are required.");
        } catch (SQLException exception) { errorLabel.setText("Appointment options could not be loaded from the database."); }
    }

    private void populateExisting() {
        selectPatient(existingAppointment.patientId()); selectDentist(existingAppointment.dentistId());
        selectTreatment(existingAppointment.treatmentId());
        dateField.setDate(existingAppointment.scheduledStart().toLocalDate());
        timeField.setTime(existingAppointment.scheduledStart().toLocalTime());
        reasonArea.setText(existingAppointment.reason() == null ? "" : existingAppointment.reason());
    }

    private void checkAvailability() {
        try {
            Appointment appointment = formAppointment();
            boolean available = appointmentService.isAvailable(appointment.dentistId(),
                    appointment.scheduledStart(), appointment.scheduledEnd(), appointment.id());
            availabilityLabel.setText(available ? "Available — this time can be booked."
                    : "Unavailable — choose another dentist or time.");
            availabilityLabel.setForeground(available ? new Color(34, 120, 78) : new Color(178, 50, 50));
        } catch (IllegalArgumentException | SQLException exception) {
            availabilityLabel.setText(exception.getMessage()); availabilityLabel.setForeground(new Color(178, 50, 50));
        }
    }

    private void saveAppointment() {
        errorLabel.setText(" "); saveButton.setEnabled(false);
        try {
            Appointment result = appointmentService.save(formAppointment()); saved = true;
            JOptionPane.showMessageDialog(this, result.appointmentNumber() + " was saved successfully.",
                    "Appointment saved", JOptionPane.INFORMATION_MESSAGE); dispose();
        } catch (IllegalArgumentException | SQLException exception) { errorLabel.setText(exception.getMessage());
        } finally { saveButton.setEnabled(true); }
    }

    private Appointment formAppointment() {
        PatientOption patient = (PatientOption) patientCombo.getSelectedItem();
        DentistOption dentist = (DentistOption) dentistCombo.getSelectedItem();
        TreatmentOption treatment = (TreatmentOption) treatmentCombo.getSelectedItem();
        if (patient == null) throw new IllegalArgumentException("Select a patient.");
        if (dentist == null) throw new IllegalArgumentException("Select a dentist.");
        if (treatment == null) throw new IllegalArgumentException("Select a treatment.");
        if (dateField.getDate() == null) throw new IllegalArgumentException("Select an appointment date.");
        LocalDateTime start = LocalDateTime.of(dateField.getDate(), timeField.getTime());
        return new Appointment(existingAppointment == null ? 0 : existingAppointment.id(),
                existingAppointment == null ? null : existingAppointment.appointmentNumber(),
                patient.id(), null, patient.text(), dentist.id(), dentist.name(), treatment.id(), treatment.name(),
                start, start.plusMinutes(treatment.estimatedMinutes()),
                existingAppointment == null ? "SCHEDULED" : existingAppointment.status(), reasonArea.getText());
    }

    private void selectPatient(long id) { for (int i=0;i<patientCombo.getItemCount();i++)
        if (patientCombo.getItemAt(i).id()==id) patientCombo.setSelectedIndex(i); }
    private void selectDentist(long id) { for (int i=0;i<dentistCombo.getItemCount();i++)
        if (dentistCombo.getItemAt(i).id()==id) dentistCombo.setSelectedIndex(i); }
    private void selectTreatment(Long id) { if (id==null) return; for (int i=0;i<treatmentCombo.getItemCount();i++)
        if (treatmentCombo.getItemAt(i).id()==id) treatmentCombo.setSelectedIndex(i); }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton cancelButton, checkButton, saveButton;
    private javax.swing.JComboBox<PatientOption> patientCombo; private javax.swing.JComboBox<DentistOption> dentistCombo;
    private javax.swing.JComboBox<TreatmentOption> treatmentCombo; private DatePickerField dateField;
    private TimePickerField timeField; private javax.swing.JTextArea reasonArea; private javax.swing.JScrollPane reasonScrollPane;
    private javax.swing.JPanel headerPanel, formPanel, selectionLabelPanel, selectionFieldPanel,
            scheduleLabelPanel, scheduleFieldPanel, availabilityPanel, footerPanel;
    private javax.swing.JLabel titleLabel, subtitleLabel, patientLabel, dentistLabel, treatmentLabel,
            dateLabel, timeLabel, reasonLabel, availabilityLabel, errorLabel;
    // End of variables declaration//GEN-END:variables
}
