package sunrise.dental.clinic.ui.dialog;

import sunrise.dental.clinic.model.Patient;
import sunrise.dental.clinic.service.PatientService;
import sunrise.dental.clinic.ui.components.DatePickerField;

import java.awt.*;
import java.sql.SQLException;
import java.time.LocalDate;

import javax.swing.*;

/** Dialog used to register, view and edit a patient. */
public final class PatientDialog extends JDialog {

    private static final Color TEAL = new Color(16, 63, 70);
    private static final Color ORANGE = new Color(239, 124, 69);

    private final PatientService patientService;
    private final Patient existingPatient;
    private final boolean readOnly;
    private final JTextField firstNameField = new JTextField();
    private final JTextField lastNameField = new JTextField();
    private final JTextField contactField = new JTextField();
    private final DatePickerField dateOfBirthField = new DatePickerField();
    private final JComboBox<String> genderCombo =
            new JComboBox<>(
                    new String[] {"Not specified", "Male", "Female", "Other", "Prefer not to say"});
    private final JTextField emailField = new JTextField();
    private final JTextField addressLine1Field = new JTextField();
    private final JTextField addressLine2Field = new JTextField();
    private final JTextField cityField = new JTextField("Colombo");
    private final JTextField emergencyNameField = new JTextField();
    private final JTextField emergencyPhoneField = new JTextField();
    private final JTextArea notesArea = new JTextArea(4, 20);
    private final JLabel errorLabel = new JLabel(" ");
    private final JButton saveButton = new JButton();
    private boolean saved;

    public PatientDialog(Frame parent, boolean modal) {
        this(parent, modal, null, false, new PatientService());
    }

    public PatientDialog(Frame parent, boolean modal, Patient patient, boolean readOnly) {
        this(parent, modal, patient, readOnly, new PatientService());
    }

    PatientDialog(
            Frame parent,
            boolean modal,
            Patient patient,
            boolean readOnly,
            PatientService patientService) {
        super(parent, modal);
        this.existingPatient = patient;
        this.readOnly = readOnly;
        this.patientService = patientService;
        buildInterface();
        populateFields();
    }

    public boolean isSaved() {
        return saved;
    }

    private void buildInterface() {
        String action =
                existingPatient == null
                        ? "Register patient"
                        : readOnly ? "Patient details" : "Edit patient";
        setTitle(action + " | Sunrise Dental Clinic");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setMinimumSize(new Dimension(760, 700));
        setSize(760, 700);
        setLayout(new BorderLayout());
        add(createHeader(action), BorderLayout.NORTH);
        add(createForm(), BorderLayout.CENTER);
        add(createFooter(), BorderLayout.SOUTH);
        if (!readOnly) {
            getRootPane().setDefaultButton(saveButton);
        }
        setLocationRelativeTo(getOwner());
    }

    private JPanel createHeader(String title) {
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(TEAL);
        header.setBorder(BorderFactory.createEmptyBorder(18, 25, 18, 25));
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel subtitle =
                new JLabel(
                        existingPatient == null
                                ? "Enter identity, contact and emergency details"
                                : "Patient number: " + existingPatient.patientNumber());
        subtitle.setForeground(new Color(214, 230, 228));
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        header.add(titleLabel);
        header.add(Box.createVerticalStrut(5));
        header.add(subtitle);
        return header;
    }

    private JScrollPane createForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createEmptyBorder(18, 25, 18, 25));
        addPair(form, 0, "First name *", firstNameField, "Last name *", lastNameField);
        addPair(
                form,
                2,
                "Contact number *",
                contactField,
                "Date of birth",
                dateOfBirthField);
        addPair(form, 4, "Gender", genderCombo, "Email address", emailField);
        addPair(
                form,
                6,
                "Address line 1 *",
                addressLine1Field,
                "Address line 2",
                addressLine2Field);
        addPair(form, 8, "City *", cityField, "Emergency contact name", emergencyNameField);
        addWideField(form, 10, "Emergency contact number", emergencyPhoneField);

        GridBagConstraints label = constraints(0, 12);
        label.gridwidth = 2;
        label.fill = GridBagConstraints.HORIZONTAL;
        form.add(fieldLabel("Medical notes"), label);
        notesArea.setLineWrap(true);
        notesArea.setWrapStyleWord(true);
        notesArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        GridBagConstraints notes = constraints(0, 13);
        notes.gridwidth = 2;
        notes.weightx = 1;
        notes.weighty = 1;
        notes.fill = GridBagConstraints.BOTH;
        form.add(new JScrollPane(notesArea), notes);
        dateOfBirthField.setToolTipText("Click to choose the date of birth");

        JScrollPane scrollPane = new JScrollPane(form);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        return scrollPane;
    }

    private JPanel createFooter() {
        JPanel footer = new JPanel(new GridBagLayout());
        footer.setBackground(Color.WHITE);
        footer.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(225, 231, 230)),
                        BorderFactory.createEmptyBorder(12, 25, 16, 25)));
        errorLabel.setForeground(new Color(178, 50, 50));
        GridBagConstraints error = constraints(0, 0);
        error.weightx = 1;
        error.fill = GridBagConstraints.HORIZONTAL;
        footer.add(errorLabel, error);

        JButton cancelButton = new JButton(readOnly ? "Close" : "Cancel");
        cancelButton.setPreferredSize(new Dimension(105, 38));
        cancelButton.addActionListener(event -> dispose());
        footer.add(cancelButton, constraints(1, 0));
        if (!readOnly) {
            saveButton.setText(existingPatient == null ? "Save patient" : "Update patient");
            saveButton.setPreferredSize(new Dimension(135, 38));
            saveButton.setBackground(ORANGE);
            saveButton.setForeground(Color.WHITE);
            saveButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
            saveButton.setBorderPainted(false);
            saveButton.addActionListener(event -> savePatient());
            footer.add(saveButton, constraints(2, 0));
        }
        return footer;
    }

    private void addPair(
            JPanel form,
            int row,
            String leftLabel,
            Component leftField,
            String rightLabel,
            Component rightField) {
        addCell(form, fieldLabel(leftLabel), 0, row, 0.5);
        addCell(form, fieldLabel(rightLabel), 1, row, 0.5);
        addCell(form, leftField, 0, row + 1, 0.5);
        addCell(form, rightField, 1, row + 1, 0.5);
    }

    private void addWideField(JPanel form, int row, String text, Component field) {
        GridBagConstraints label = constraints(0, row);
        label.gridwidth = 2;
        label.fill = GridBagConstraints.HORIZONTAL;
        form.add(fieldLabel(text), label);
        GridBagConstraints input = constraints(0, row + 1);
        input.gridwidth = 2;
        input.weightx = 1;
        input.fill = GridBagConstraints.HORIZONTAL;
        form.add(field, input);
    }

    private void addCell(JPanel panel, Component component, int column, int row, double weight) {
        GridBagConstraints constraints = constraints(column, row);
        constraints.weightx = weight;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        panel.add(component, constraints);
    }

    private GridBagConstraints constraints(int column, int row) {
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = column;
        constraints.gridy = row;
        constraints.insets = new Insets(4, column == 0 ? 0 : 9, 4, column == 0 ? 9 : 0);
        constraints.anchor = GridBagConstraints.WEST;
        return constraints;
    }

    private JLabel fieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(new Color(45, 59, 61));
        return label;
    }

    private void populateFields() {
        if (existingPatient == null) {
            return;
        }
        firstNameField.setText(existingPatient.firstName());
        lastNameField.setText(existingPatient.lastName());
        contactField.setText(existingPatient.contactNumber());
        dateOfBirthField.setDate(existingPatient.dateOfBirth());
        genderCombo.setSelectedItem(displayGender(existingPatient.gender()));
        emailField.setText(value(existingPatient.email()));
        addressLine1Field.setText(existingPatient.addressLine1());
        addressLine2Field.setText(value(existingPatient.addressLine2()));
        cityField.setText(existingPatient.city());
        emergencyNameField.setText(value(existingPatient.emergencyContactName()));
        emergencyPhoneField.setText(value(existingPatient.emergencyContactNumber()));
        notesArea.setText(value(existingPatient.medicalNotes()));
        setFieldsEnabled(!readOnly);
    }

    private void setFieldsEnabled(boolean enabled) {
        Component[] fields = {
            firstNameField,
            lastNameField,
            contactField,
            dateOfBirthField,
            genderCombo,
            emailField,
            addressLine1Field,
            addressLine2Field,
            cityField,
            emergencyNameField,
            emergencyPhoneField,
            notesArea
        };
        for (Component field : fields) {
            field.setEnabled(enabled);
        }
    }

    private void savePatient() {
        errorLabel.setText(" ");
        saveButton.setEnabled(false);
        try {
            LocalDate birthDate = dateOfBirthField.getDate();
            Patient patient =
                    new Patient(
                            existingPatient == null ? 0 : existingPatient.id(),
                            existingPatient == null ? null : existingPatient.patientNumber(),
                            firstNameField.getText(),
                            lastNameField.getText(),
                            birthDate,
                            databaseGender(),
                            addressLine1Field.getText(),
                            addressLine2Field.getText(),
                            cityField.getText(),
                            contactField.getText(),
                            emailField.getText(),
                            emergencyNameField.getText(),
                            emergencyPhoneField.getText(),
                            notesArea.getText(),
                            true,
                            existingPatient == null ? null : existingPatient.lastVisit());
            Patient savedPatient = patientService.save(patient);
            saved = true;
            JOptionPane.showMessageDialog(
                    this,
                    savedPatient.patientNumber() + " was saved successfully.",
                    "Patient saved",
                    JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (IllegalArgumentException exception) {
            errorLabel.setText(exception.getMessage());
        } catch (SQLException exception) {
            errorLabel.setText("Patient could not be saved. Check the database connection.");
        } finally {
            saveButton.setEnabled(true);
        }
    }

    private String databaseGender() {
        int selectedIndex = genderCombo.getSelectedIndex();
        if (selectedIndex == 1) {
            return "MALE";
        }
        if (selectedIndex == 2) {
            return "FEMALE";
        }
        if (selectedIndex == 3) {
            return "OTHER";
        }
        if (selectedIndex == 4) {
            return "PREFER_NOT_TO_SAY";
        }
        return null;
    }

    private String displayGender(String gender) {
        if (gender == null) {
            return "Not specified";
        }
        if ("MALE".equals(gender)) {
            return "Male";
        }
        if ("FEMALE".equals(gender)) {
            return "Female";
        }
        if ("OTHER".equals(gender)) {
            return "Other";
        }
        if ("PREFER_NOT_TO_SAY".equals(gender)) {
            return "Prefer not to say";
        }
        return "Not specified";
    }

    private String value(String text) {
        return text == null ? "" : text;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(
                () -> {
                    JFrame previewFrame = new JFrame("Patient design preview");
                    previewFrame.setSize(300, 180);
                    previewFrame.setLocationRelativeTo(null);
                    previewFrame.setVisible(true);
                    new PatientDialog(previewFrame, false).setVisible(true);
                });
    }
}
