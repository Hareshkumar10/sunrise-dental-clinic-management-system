package sunrise.dental.clinic.ui.dialog;

import sunrise.dental.clinic.dao.AppointmentDao.DentistOption;
import sunrise.dental.clinic.dao.AppointmentDao.TreatmentOption;
import sunrise.dental.clinic.model.Appointment;
import sunrise.dental.clinic.model.Patient;
import sunrise.dental.clinic.service.AppointmentService;
import sunrise.dental.clinic.service.PatientService;
import sunrise.dental.clinic.ui.components.DatePickerField;
import sunrise.dental.clinic.ui.components.TimePickerField;

import java.awt.*;
import java.sql.SQLException;
import java.time.*;
import java.util.List;

import javax.swing.*;

/** Creates and reschedules appointments after checking dentist availability. */
public final class AppointmentDialog extends JDialog {

    private static class PatientOption {
        private final long id;
        private final String text;

        PatientOption(long id, String text) {
            this.id = id;
            this.text = text;
        }

        public long id() { return id; }
        public String text() { return text; }

        @Override
        public String toString() {
            return text;
        }
    }

    private final AppointmentService appointmentService = new AppointmentService();
    private final PatientService patientService = new PatientService();
    private final Appointment existingAppointment;
    private final JComboBox<PatientOption> patientCombo = new JComboBox<>();
    private final JComboBox<DentistOption> dentistCombo = new JComboBox<>();
    private final JComboBox<TreatmentOption> treatmentCombo = new JComboBox<>();
    private final DatePickerField dateField = new DatePickerField();
    private final TimePickerField timeField = new TimePickerField();
    private final JTextArea reasonArea = new JTextArea(4, 20);
    private final JLabel availabilityLabel =
            new JLabel("Select the details, then check availability.");
    private final JLabel errorLabel = new JLabel(" ");
    private final JButton saveButton = new JButton();
    private boolean saved;

    public AppointmentDialog(Frame parent, boolean modal) {
        this(parent, modal, null);
    }

    public AppointmentDialog(Frame parent, boolean modal, Appointment appointment) {
        super(parent, modal);
        existingAppointment = appointment;
        buildInterface();
        loadOptions();
    }

    public boolean isSaved() {
        return saved;
    }

    private void buildInterface() {
        boolean editing = existingAppointment != null;
        setTitle(
                (editing ? "Reschedule appointment" : "New appointment")
                        + " | Sunrise Dental Clinic");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setMinimumSize(new Dimension(720, 640));
        setSize(720, 640);
        setLayout(new BorderLayout());
        add(header(editing ? "Reschedule appointment" : "New appointment"), BorderLayout.NORTH);
        add(form(), BorderLayout.CENTER);
        add(footer(), BorderLayout.SOUTH);
        getRootPane().setDefaultButton(saveButton);
        setLocationRelativeTo(getOwner());
    }

    private JPanel header(String title) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(16, 63, 70));
        panel.setBorder(BorderFactory.createEmptyBorder(18, 25, 18, 25));
        JLabel heading = new JLabel(title);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 24));
        heading.setForeground(Color.WHITE);
        heading.setAlignmentX(LEFT_ALIGNMENT);
        JLabel subtitle = new JLabel("Choose a patient, dentist, treatment and available time");
        subtitle.setForeground(new Color(214, 230, 228));
        subtitle.setAlignmentX(LEFT_ALIGNMENT);
        panel.add(heading);
        panel.add(Box.createVerticalStrut(5));
        panel.add(subtitle);
        return panel;
    }

    private JPanel form() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(18, 25, 18, 25));
        addWide(panel, 0, "Patient *", patientCombo);
        addPair(panel, 2, "Dentist *", dentistCombo, "Treatment *", treatmentCombo);
        addPair(panel, 4, "Appointment date *", dateField, "Start time *", timeField);

        GridBagConstraints label = constraints(0, 6);
        label.gridwidth = 2;
        panel.add(label("Reason / notes"), label);
        reasonArea.setLineWrap(true);
        reasonArea.setWrapStyleWord(true);
        GridBagConstraints reason = constraints(0, 7);
        reason.gridwidth = 2;
        reason.weightx = 1;
        reason.weighty = 1;
        reason.fill = GridBagConstraints.BOTH;
        panel.add(new JScrollPane(reasonArea), reason);

        JPanel availability = new JPanel(new BorderLayout(10, 0));
        availability.setBackground(new Color(244, 247, 246));
        availability.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        availabilityLabel.setForeground(new Color(16, 63, 70));
        JButton checkButton = new JButton("Check availability");
        checkButton.addActionListener(event -> checkAvailability());
        availability.add(availabilityLabel, BorderLayout.CENTER);
        availability.add(checkButton, BorderLayout.EAST);
        GridBagConstraints availabilityConstraints = constraints(0, 8);
        availabilityConstraints.gridwidth = 2;
        availabilityConstraints.weightx = 1;
        availabilityConstraints.fill = GridBagConstraints.HORIZONTAL;
        panel.add(availability, availabilityConstraints);
        return panel;
    }

    private JPanel footer() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 25, 15, 25));
        errorLabel.setForeground(new Color(178, 50, 50));
        GridBagConstraints error = constraints(0, 0);
        error.weightx = 1;
        error.fill = GridBagConstraints.HORIZONTAL;
        panel.add(errorLabel, error);
        JButton cancelButton = new JButton("Cancel");
        cancelButton.setPreferredSize(new Dimension(100, 38));
        cancelButton.addActionListener(event -> dispose());
        panel.add(cancelButton, constraints(1, 0));
        saveButton.setText(existingAppointment == null ? "Save appointment" : "Update appointment");
        saveButton.setPreferredSize(new Dimension(155, 38));
        saveButton.setBackground(new Color(239, 124, 69));
        saveButton.setForeground(Color.WHITE);
        saveButton.setBorderPainted(false);
        saveButton.addActionListener(event -> saveAppointment());
        panel.add(saveButton, constraints(2, 0));
        return panel;
    }

    private void loadOptions() {
        saveButton.setEnabled(false);
        try {
            List<Patient> patients = patientService.findActivePatients("");
            for (Patient patient : patients) {
                patientCombo.addItem(
                        new PatientOption(
                                patient.id(),
                                patient.patientNumber() + " — " + patient.fullName()));
            }
            for (DentistOption dentist : appointmentService.getDentists())
                dentistCombo.addItem(dentist);
            for (TreatmentOption treatment : appointmentService.getTreatments())
                treatmentCombo.addItem(treatment);
            if (existingAppointment == null)
                dateField.setDate(LocalDate.now().plusDays(1));
            else populateExisting();
            saveButton.setEnabled(true);
        } catch (SQLException exception) {
            errorLabel.setText("Appointment options could not be loaded from the database.");
        }
    }

    private void populateExisting() {
        selectPatient(existingAppointment.patientId());
        selectDentist(existingAppointment.dentistId());
        selectTreatment(existingAppointment.treatmentId());
        dateField.setDate(existingAppointment.scheduledStart().toLocalDate());
        timeField.setTime(existingAppointment.scheduledStart().toLocalTime());
        reasonArea.setText(
                existingAppointment.reason() == null ? "" : existingAppointment.reason());
    }

    private void checkAvailability() {
        try {
            Appointment appointment = formAppointment();
            boolean available =
                    appointmentService.isAvailable(
                            appointment.dentistId(),
                            appointment.scheduledStart(),
                            appointment.scheduledEnd(),
                            appointment.id());
            availabilityLabel.setText(
                    available
                            ? "Available — this time can be booked."
                            : "Unavailable — choose another dentist or time.");
            availabilityLabel.setForeground(
                    available ? new Color(34, 120, 78) : new Color(178, 50, 50));
        } catch (IllegalArgumentException | SQLException exception) {
            availabilityLabel.setText(exception.getMessage());
            availabilityLabel.setForeground(new Color(178, 50, 50));
        }
    }

    private void saveAppointment() {
        errorLabel.setText(" ");
        saveButton.setEnabled(false);
        try {
            Appointment savedAppointment = appointmentService.save(formAppointment());
            saved = true;
            JOptionPane.showMessageDialog(
                    this,
                    savedAppointment.appointmentNumber() + " was saved successfully.",
                    "Appointment saved",
                    JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (IllegalArgumentException | SQLException exception) {
            errorLabel.setText(exception.getMessage());
        } finally {
            saveButton.setEnabled(true);
        }
    }

    private Appointment formAppointment() {
        PatientOption patient = (PatientOption) patientCombo.getSelectedItem();
        DentistOption dentist = (DentistOption) dentistCombo.getSelectedItem();
        TreatmentOption treatment = (TreatmentOption) treatmentCombo.getSelectedItem();
        if (patient == null) throw new IllegalArgumentException("Select a patient.");
        if (dentist == null) throw new IllegalArgumentException("Select a dentist.");
        if (treatment == null) throw new IllegalArgumentException("Select a treatment.");
        if (dateField.getDate() == null) {
            throw new IllegalArgumentException("Select an appointment date.");
        }
        LocalDateTime start = LocalDateTime.of(dateField.getDate(), timeField.getTime());
        LocalDateTime end = start.plusMinutes(treatment.estimatedMinutes());
        return new Appointment(
                existingAppointment == null ? 0 : existingAppointment.id(),
                existingAppointment == null ? null : existingAppointment.appointmentNumber(),
                patient.id(),
                null,
                patient.text(),
                dentist.id(),
                dentist.name(),
                treatment.id(),
                treatment.name(),
                start,
                end,
                existingAppointment == null ? "SCHEDULED" : existingAppointment.status(),
                reasonArea.getText());
    }

    private void addPair(
            JPanel panel,
            int row,
            String leftText,
            Component left,
            String rightText,
            Component right) {
        addCell(panel, label(leftText), 0, row);
        addCell(panel, label(rightText), 1, row);
        addCell(panel, left, 0, row + 1);
        addCell(panel, right, 1, row + 1);
    }

    private void addWide(JPanel panel, int row, String text, Component field) {
        GridBagConstraints labelConstraints = constraints(0, row);
        labelConstraints.gridwidth = 2;
        panel.add(label(text), labelConstraints);
        GridBagConstraints fieldConstraints = constraints(0, row + 1);
        fieldConstraints.gridwidth = 2;
        fieldConstraints.weightx = 1;
        fieldConstraints.fill = GridBagConstraints.HORIZONTAL;
        panel.add(field, fieldConstraints);
    }

    private void addCell(JPanel panel, Component component, int column, int row) {
        GridBagConstraints constraints = constraints(column, row);
        constraints.weightx = 0.5;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        panel.add(component, constraints);
    }

    private GridBagConstraints constraints(int column, int row) {
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = column;
        constraints.gridy = row;
        constraints.anchor = GridBagConstraints.WEST;
        constraints.insets = new Insets(5, column == 0 ? 0 : 9, 5, column == 0 ? 9 : 0);
        return constraints;
    }

    private JLabel label(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(new Color(45, 59, 61));
        return label;
    }

    private void selectPatient(long id) {
        for (int i = 0; i < patientCombo.getItemCount(); i++)
            if (patientCombo.getItemAt(i).id() == id) patientCombo.setSelectedIndex(i);
    }

    private void selectDentist(long id) {
        for (int i = 0; i < dentistCombo.getItemCount(); i++)
            if (dentistCombo.getItemAt(i).id() == id) dentistCombo.setSelectedIndex(i);
    }

    private void selectTreatment(Long id) {
        if (id == null) return;
        for (int i = 0; i < treatmentCombo.getItemCount(); i++)
            if (treatmentCombo.getItemAt(i).id() == id) treatmentCombo.setSelectedIndex(i);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(
                () -> {
                    JFrame previewFrame = new JFrame("Appointment design preview");
                    previewFrame.setSize(300, 180);
                    previewFrame.setLocationRelativeTo(null);
                    previewFrame.setVisible(true);
                    new AppointmentDialog(previewFrame, false).setVisible(true);
                });
    }
}
