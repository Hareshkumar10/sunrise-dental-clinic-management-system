package sunrise.dental.clinic.ui.dialog;

import sunrise.dental.clinic.model.Patient;
import sunrise.dental.clinic.service.PatientService;
import sunrise.dental.clinic.ui.components.DatePickerField;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.sql.SQLException;

import javax.swing.JOptionPane;

/** Dialog used to register, view and edit a patient. */
public final class PatientDialog extends javax.swing.JDialog {
    private static final Color TEAL = new Color(16, 63, 70);
    private static final Color ORANGE = new Color(239, 124, 69);

    private final PatientService patientService;
    private final Patient existingPatient;
    private final boolean readOnly;
    private boolean saved;

    public PatientDialog(java.awt.Frame parent, boolean modal) {
        this(parent, modal, null, false, new PatientService());
    }

    public PatientDialog(java.awt.Frame parent, boolean modal, Patient patient, boolean viewOnly) {
        this(parent, modal, patient, viewOnly, new PatientService());
    }

    PatientDialog(java.awt.Frame parent, boolean modal, Patient patient, boolean viewOnly,
            PatientService service) {
        super(parent, modal);
        existingPatient = patient;
        readOnly = viewOnly;
        patientService = service;
        initComponents();
        configureDialog();
        populateFields();
    }

    public boolean isSaved() { return saved; }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        headerPanel = new javax.swing.JPanel(); titleLabel = new javax.swing.JLabel();
        subtitleLabel = new javax.swing.JLabel(); formTabs = new javax.swing.JTabbedPane();
        identityPanel = new javax.swing.JPanel(); firstNameLabel = new javax.swing.JLabel();
        firstNameField = new javax.swing.JTextField(); lastNameLabel = new javax.swing.JLabel();
        lastNameField = new javax.swing.JTextField(); contactLabel = new javax.swing.JLabel();
        contactField = new javax.swing.JTextField(); birthLabel = new javax.swing.JLabel();
        dateOfBirthField = new DatePickerField(); genderLabel = new javax.swing.JLabel();
        genderCombo = new javax.swing.JComboBox<>(); emailLabel = new javax.swing.JLabel();
        emailField = new javax.swing.JTextField(); contactPanel = new javax.swing.JPanel();
        address1Label = new javax.swing.JLabel(); addressLine1Field = new javax.swing.JTextField();
        address2Label = new javax.swing.JLabel(); addressLine2Field = new javax.swing.JTextField();
        cityLabel = new javax.swing.JLabel(); cityField = new javax.swing.JTextField();
        emergencyNameLabel = new javax.swing.JLabel(); emergencyNameField = new javax.swing.JTextField();
        emergencyPhoneLabel = new javax.swing.JLabel(); emergencyPhoneField = new javax.swing.JTextField();
        notesPanel = new javax.swing.JPanel(); notesLabel = new javax.swing.JLabel();
        notesScrollPane = new javax.swing.JScrollPane(); notesArea = new javax.swing.JTextArea();
        footerPanel = new javax.swing.JPanel(); errorLabel = new javax.swing.JLabel();
        cancelButton = new javax.swing.JButton(); saveButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Patient | Sunrise Dental Clinic"); setMinimumSize(new Dimension(760, 700));
        setResizable(false);
        headerPanel.setLayout(new java.awt.GridLayout(2, 1, 0, 5));
        titleLabel.setText("Register patient"); headerPanel.add(titleLabel);
        subtitleLabel.setText("Enter identity, contact and emergency details");
        headerPanel.add(subtitleLabel); getContentPane().add(headerPanel, java.awt.BorderLayout.NORTH);

        identityPanel.setLayout(new java.awt.GridLayout(6, 2, 12, 8));
        firstNameLabel.setText("First name *"); identityPanel.add(firstNameLabel);
        lastNameLabel.setText("Last name *"); identityPanel.add(lastNameLabel);
        identityPanel.add(firstNameField); identityPanel.add(lastNameField);
        contactLabel.setText("Contact number *"); identityPanel.add(contactLabel);
        birthLabel.setText("Date of birth"); identityPanel.add(birthLabel);
        identityPanel.add(contactField); identityPanel.add(dateOfBirthField);
        genderLabel.setText("Gender"); identityPanel.add(genderLabel);
        emailLabel.setText("Email address"); identityPanel.add(emailLabel);
        genderCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {
            "Not specified", "Male", "Female", "Other", "Prefer not to say"}));
        identityPanel.add(genderCombo); identityPanel.add(emailField);
        formTabs.addTab("Identity", identityPanel);

        contactPanel.setLayout(new java.awt.GridLayout(5, 2, 12, 8));
        address1Label.setText("Address line 1 *"); contactPanel.add(address1Label);
        address2Label.setText("Address line 2"); contactPanel.add(address2Label);
        contactPanel.add(addressLine1Field); contactPanel.add(addressLine2Field);
        cityLabel.setText("City *"); contactPanel.add(cityLabel);
        emergencyNameLabel.setText("Emergency contact name"); contactPanel.add(emergencyNameLabel);
        cityField.setText("Colombo"); contactPanel.add(cityField); contactPanel.add(emergencyNameField);
        emergencyPhoneLabel.setText("Emergency contact number"); contactPanel.add(emergencyPhoneLabel);
        contactPanel.add(emergencyPhoneField); formTabs.addTab("Contact", contactPanel);

        notesPanel.setLayout(new java.awt.BorderLayout(0, 8)); notesLabel.setText("Medical notes");
        notesPanel.add(notesLabel, java.awt.BorderLayout.NORTH); notesArea.setColumns(20);
        notesArea.setRows(8); notesArea.setLineWrap(true); notesArea.setWrapStyleWord(true);
        notesScrollPane.setViewportView(notesArea); notesPanel.add(notesScrollPane, java.awt.BorderLayout.CENTER);
        formTabs.addTab("Medical notes", notesPanel); getContentPane().add(formTabs, java.awt.BorderLayout.CENTER);

        footerPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 10, 12));
        errorLabel.setText(" "); footerPanel.add(errorLabel); cancelButton.setText("Cancel");
        footerPanel.add(cancelButton); saveButton.setText("Save patient"); footerPanel.add(saveButton);
        getContentPane().add(footerPanel, java.awt.BorderLayout.SOUTH); pack();
    }// </editor-fold>//GEN-END:initComponents

    private void configureDialog() {
        String action = existingPatient == null ? "Register patient" : readOnly ? "Patient details" : "Edit patient";
        setTitle(action + " | Sunrise Dental Clinic"); setSize(760, 700); setMinimumSize(getSize());
        headerPanel.setBackground(TEAL); headerPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 25, 18, 25));
        titleLabel.setText(action); titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE); subtitleLabel.setForeground(new Color(214, 230, 228));
        subtitleLabel.setText(existingPatient == null ? "Enter identity, contact and emergency details"
                : "Patient number: " + existingPatient.patientNumber());
        identityPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(22, 28, 22, 28));
        contactPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(22, 28, 22, 28));
        notesPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(22, 28, 22, 28));
        styleLabels(); dateOfBirthField.setToolTipText("Click to choose the date of birth");
        errorLabel.setForeground(new Color(178, 50, 50)); cancelButton.setPreferredSize(new Dimension(105, 38));
        cancelButton.setText(readOnly ? "Close" : "Cancel"); cancelButton.addActionListener(event -> dispose());
        saveButton.setText(existingPatient == null ? "Save patient" : "Update patient");
        saveButton.setPreferredSize(new Dimension(135, 38)); saveButton.setBackground(ORANGE);
        saveButton.setForeground(Color.WHITE); saveButton.setBorderPainted(false);
        saveButton.addActionListener(event -> savePatient()); saveButton.setVisible(!readOnly);
        if (!readOnly) getRootPane().setDefaultButton(saveButton);
        setLocationRelativeTo(getOwner());
    }

    private void styleLabels() {
        for (javax.swing.JLabel label : new javax.swing.JLabel[] {firstNameLabel, lastNameLabel,
                contactLabel, birthLabel, genderLabel, emailLabel, address1Label, address2Label,
                cityLabel, emergencyNameLabel, emergencyPhoneLabel, notesLabel}) {
            label.setFont(new Font("Segoe UI", Font.BOLD, 13)); label.setForeground(new Color(45, 59, 61));
        }
    }

    private void populateFields() {
        if (existingPatient == null) return;
        firstNameField.setText(existingPatient.firstName()); lastNameField.setText(existingPatient.lastName());
        contactField.setText(existingPatient.contactNumber()); dateOfBirthField.setDate(existingPatient.dateOfBirth());
        genderCombo.setSelectedItem(displayGender(existingPatient.gender())); emailField.setText(value(existingPatient.email()));
        addressLine1Field.setText(existingPatient.addressLine1()); addressLine2Field.setText(value(existingPatient.addressLine2()));
        cityField.setText(existingPatient.city()); emergencyNameField.setText(value(existingPatient.emergencyContactName()));
        emergencyPhoneField.setText(value(existingPatient.emergencyContactNumber())); notesArea.setText(value(existingPatient.medicalNotes()));
        setFieldsEnabled(!readOnly);
    }

    private void setFieldsEnabled(boolean enabled) {
        Component[] fields = {firstNameField, lastNameField, contactField, dateOfBirthField,
            genderCombo, emailField, addressLine1Field, addressLine2Field, cityField,
            emergencyNameField, emergencyPhoneField, notesArea};
        for (Component field : fields) field.setEnabled(enabled);
    }

    private void savePatient() {
        errorLabel.setText(" "); saveButton.setEnabled(false);
        try {
            Patient patient = new Patient(existingPatient == null ? 0 : existingPatient.id(),
                    existingPatient == null ? null : existingPatient.patientNumber(), firstNameField.getText(),
                    lastNameField.getText(), dateOfBirthField.getDate(), databaseGender(), addressLine1Field.getText(),
                    addressLine2Field.getText(), cityField.getText(), contactField.getText(), emailField.getText(),
                    emergencyNameField.getText(), emergencyPhoneField.getText(), notesArea.getText(), true,
                    existingPatient == null ? null : existingPatient.lastVisit());
            Patient result = patientService.save(patient); saved = true;
            JOptionPane.showMessageDialog(this, result.patientNumber() + " was saved successfully.",
                    "Patient saved", JOptionPane.INFORMATION_MESSAGE); dispose();
        } catch (IllegalArgumentException exception) { errorLabel.setText(exception.getMessage());
        } catch (SQLException exception) { errorLabel.setText("Patient could not be saved. Check the database connection.");
        } finally { saveButton.setEnabled(true); }
    }

    private String databaseGender() {
        return switch (genderCombo.getSelectedIndex()) { case 1 -> "MALE"; case 2 -> "FEMALE";
            case 3 -> "OTHER"; case 4 -> "PREFER_NOT_TO_SAY"; default -> null; };
    }

    private String displayGender(String gender) {
        if (gender == null) return "Not specified";
        return switch (gender) { case "MALE" -> "Male"; case "FEMALE" -> "Female";
            case "OTHER" -> "Other"; case "PREFER_NOT_TO_SAY" -> "Prefer not to say"; default -> "Not specified"; };
    }

    private String value(String text) { return text == null ? "" : text; }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton cancelButton, saveButton; private javax.swing.JComboBox<String> genderCombo;
    private DatePickerField dateOfBirthField; private javax.swing.JTabbedPane formTabs;
    private javax.swing.JPanel headerPanel, identityPanel, contactPanel, notesPanel, footerPanel;
    private javax.swing.JScrollPane notesScrollPane; private javax.swing.JTextArea notesArea;
    private javax.swing.JTextField firstNameField, lastNameField, contactField, emailField,
            addressLine1Field, addressLine2Field, cityField, emergencyNameField, emergencyPhoneField;
    private javax.swing.JLabel titleLabel, subtitleLabel, errorLabel, firstNameLabel, lastNameLabel,
            contactLabel, birthLabel, genderLabel, emailLabel, address1Label, address2Label,
            cityLabel, emergencyNameLabel, emergencyPhoneLabel, notesLabel;
    // End of variables declaration//GEN-END:variables
}
