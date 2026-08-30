package sunrise.dental.clinic.ui.panel;

import sunrise.dental.clinic.dao.ClinicalRecordDao.ClinicalAppointment;
import sunrise.dental.clinic.model.ClinicalRecord;
import sunrise.dental.clinic.service.ClinicalRecordService;
import sunrise.dental.clinic.ui.components.DatePickerField;

import java.awt.*;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

/** Dentist workspace for clinical notes, completion and amendments. */
public final class ClinicalRecordPanel extends JPanel {

    private final ClinicalRecordService recordService = new ClinicalRecordService();
    private List<ClinicalAppointment> appointments = new ArrayList<>();
    private ClinicalRecord currentRecord;

    public ClinicalRecordPanel() {
        initComponents();
        configurePanel();
        appointmentCombo.addActionListener(event -> loadSelectedRecord());
        saveButton.addActionListener(event -> saveDraft());
        completeButton.addActionListener(event -> completeVisit());
        amendmentButton.addActionListener(event -> addAmendment());
        loadAppointments();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        headerPanel=new JPanel(); titleLabel=new JLabel(); subtitleLabel=new JLabel(); bodyPanel=new JPanel();
        selectionPanel=new JPanel(); patientLabel=new JLabel(); appointmentCombo=new JComboBox<>(); statusLabel=new JLabel();
        recordTabs=new JTabbedPane(); notesPanel=new JPanel(); findingsLabel=new JLabel(); findingsScroll=new JScrollPane();
        findingsArea=new JTextArea(); treatmentLabel=new JLabel(); treatmentScroll=new JScrollPane(); treatmentArea=new JTextArea();
        followPanel=new JPanel(); prescriptionLabel=new JLabel(); prescriptionScroll=new JScrollPane(); prescriptionArea=new JTextArea();
        followDateLabel=new JLabel(); followUpDateField=new DatePickerField(); followAdviceLabel=new JLabel(); followUpAdviceField=new JTextField();
        actionsPanel=new JPanel(); amendmentButton=new JButton(); historyButton=new JButton(); saveButton=new JButton(); completeButton=new JButton();
        setMinimumSize(new Dimension(820,600)); setLayout(new BorderLayout());
        headerPanel.setLayout(new GridLayout(2,1,0,5)); titleLabel.setText("Clinical Records"); headerPanel.add(titleLabel);
        subtitleLabel.setText("Document findings, treatment, prescription and follow-up care"); headerPanel.add(subtitleLabel); add(headerPanel,BorderLayout.NORTH);
        bodyPanel.setLayout(new BorderLayout(0,14)); selectionPanel.setLayout(new FlowLayout(FlowLayout.LEFT,14,10));
        patientLabel.setText("Select an appointment"); selectionPanel.add(patientLabel); selectionPanel.add(appointmentCombo);
        statusLabel.setText("No record selected"); selectionPanel.add(statusLabel); bodyPanel.add(selectionPanel,BorderLayout.NORTH);
        notesPanel.setLayout(new GridLayout(2,2,12,8)); findingsLabel.setText("Clinical findings *"); notesPanel.add(findingsLabel);
        treatmentLabel.setText("Treatment notes *"); notesPanel.add(treatmentLabel); findingsArea.setLineWrap(true); findingsArea.setWrapStyleWord(true);
        findingsScroll.setViewportView(findingsArea); notesPanel.add(findingsScroll); treatmentArea.setLineWrap(true); treatmentArea.setWrapStyleWord(true);
        treatmentScroll.setViewportView(treatmentArea); notesPanel.add(treatmentScroll); recordTabs.addTab("Clinical notes",notesPanel);
        followPanel.setLayout(new GridLayout(6,1,0,7)); prescriptionLabel.setText("Prescription / medicine"); followPanel.add(prescriptionLabel);
        prescriptionArea.setLineWrap(true); prescriptionArea.setWrapStyleWord(true); prescriptionScroll.setViewportView(prescriptionArea); followPanel.add(prescriptionScroll);
        followDateLabel.setText("Follow-up date"); followPanel.add(followDateLabel); followPanel.add(followUpDateField);
        followAdviceLabel.setText("Follow-up advice"); followPanel.add(followAdviceLabel); followPanel.add(followUpAdviceField); recordTabs.addTab("Prescription & follow-up",followPanel);
        bodyPanel.add(recordTabs,BorderLayout.CENTER); actionsPanel.setLayout(new FlowLayout(FlowLayout.RIGHT,10,10));
        amendmentButton.setText("Add amendment"); actionsPanel.add(amendmentButton); historyButton.setText("View amendments"); actionsPanel.add(historyButton);
        saveButton.setText("Save draft"); actionsPanel.add(saveButton); completeButton.setText("Complete visit"); actionsPanel.add(completeButton);
        bodyPanel.add(actionsPanel,BorderLayout.SOUTH); add(bodyPanel,BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void configurePanel() {
        setBackground(new Color(242,246,245)); setPreferredSize(sunrise.dental.clinic.ui.theme.UiConstants.PAGE_SIZE);
        headerPanel.setBackground(Color.WHITE); headerPanel.setBorder(BorderFactory.createEmptyBorder(18,28,18,28));
        titleLabel.setFont(new Font("Segoe UI",Font.BOLD,27)); titleLabel.setForeground(new Color(16,63,70)); subtitleLabel.setForeground(new Color(99,111,112));
        bodyPanel.setOpaque(false); bodyPanel.setBorder(BorderFactory.createEmptyBorder(18,26,24,26)); selectionPanel.setBackground(new Color(244,247,246));
        patientLabel.setFont(new Font("Segoe UI",Font.BOLD,14)); patientLabel.setForeground(new Color(16,63,70)); statusLabel.setForeground(new Color(99,111,112));
        notesPanel.setBorder(BorderFactory.createEmptyBorder(16,20,16,20)); followPanel.setBorder(BorderFactory.createEmptyBorder(16,20,16,20));
        for (JLabel label:new JLabel[]{findingsLabel,treatmentLabel,prescriptionLabel,followDateLabel,followAdviceLabel}) { label.setFont(new Font("Segoe UI",Font.BOLD,13)); label.setForeground(new Color(45,59,61)); }
        styleSecondary(amendmentButton); styleSecondary(historyButton); styleSecondary(saveButton); stylePrimary(completeButton);
        historyButton.addActionListener(event -> showAmendmentHistory());
    }

    private void loadAppointments() {
        try {
            appointments = recordService.getAppointments();
            appointmentCombo.removeAllItems();
            for (ClinicalAppointment appointment : appointments)
                appointmentCombo.addItem(appointment.toString());
            if (appointments.isEmpty()) clearForm();
            else loadSelectedRecord();
        } catch (SQLException exception) {
            showError("Clinical appointments could not be loaded.");
        }
    }

    private void loadSelectedRecord() {
        int index = appointmentCombo.getSelectedIndex();
        if (index < 0 || index >= appointments.size()) return;
        ClinicalAppointment appointment = appointments.get(index);
        patientLabel.setText(appointment.patientName() + "  •  " + appointment.patientNumber());
        try {
            currentRecord =
                    recordService.findByAppointment(appointment.appointmentId()).orElse(null);
            populateRecord();
        } catch (SQLException exception) {
            showError("Clinical record could not be loaded.");
        }
    }

    private void populateRecord() {
        if (currentRecord == null) {
            clearForm();
            statusLabel.setText("New draft");
            setEditable(true);
            return;
        }
        findingsArea.setText(value(currentRecord.findings()));
        treatmentArea.setText(value(currentRecord.treatmentNotes()));
        prescriptionArea.setText(value(currentRecord.prescription()));
        followUpDateField.setDate(currentRecord.followUpDate());
        followUpAdviceField.setText(value(currentRecord.followUpAdvice()));
        statusLabel.setText("Status: " + currentRecord.status());
        setEditable("DRAFT".equals(currentRecord.status()));
    }

    private void saveDraft() {
        try {
            currentRecord = recordService.saveDraft(formRecord());
            statusLabel.setText("Status: DRAFT");
            JOptionPane.showMessageDialog(
                    this, "Clinical draft saved.", "Draft saved", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException | IllegalArgumentException | IllegalStateException exception) {
            showError(exception.getMessage());
        }
    }

    private void completeVisit() {
        if (!sunrise.dental.clinic.ui.util.UiActions.confirm(
                this,
                "Complete clinical record?",
                "Completed notes become read-only. Later corrections must be amendments.",
                "Complete visit")) return;
        try {
            currentRecord = recordService.complete(formRecord());
            populateRecord();
            JOptionPane.showMessageDialog(
                    this,
                    "The clinical record was completed successfully.",
                    "Visit completed",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException | IllegalArgumentException | IllegalStateException exception) {
            showError(exception.getMessage());
        }
    }

    private void addAmendment() {
        if (currentRecord == null || "DRAFT".equals(currentRecord.status())) {
            showError("Complete the clinical record before adding an amendment.");
            return;
        }
        JTextArea amendment = new JTextArea(5, 35);
        JTextField reason = new JTextField();
        Object[] fields = {"Amendment text:", new JScrollPane(amendment), "Reason:", reason};
        if (JOptionPane.showConfirmDialog(
                        this, fields, "Add clinical amendment", JOptionPane.OK_CANCEL_OPTION)
                != JOptionPane.OK_OPTION) return;
        try {
            recordService.addAmendment(currentRecord.id(), amendment.getText(), reason.getText());
            currentRecord =
                    recordService.findByAppointment(currentRecord.appointmentId()).orElseThrow();
            populateRecord();
            JOptionPane.showMessageDialog(
                    this,
                    "The amendment was added successfully.",
                    "Amendment saved",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException | IllegalArgumentException | IllegalStateException exception) {
            showError(exception.getMessage());
        }
    }

    private ClinicalRecord formRecord() {
        int index = appointmentCombo.getSelectedIndex();
        if (index < 0) throw new IllegalArgumentException("Select an appointment.");
        ClinicalAppointment appointment = appointments.get(index);
        LocalDate followUp = followUpDateField.getDate();
        return new ClinicalRecord(
                currentRecord == null ? 0 : currentRecord.id(),
                appointment.appointmentId(),
                appointment.patientId(),
                appointment.dentistId(),
                findingsArea.getText(),
                treatmentArea.getText(),
                prescriptionArea.getText(),
                followUp,
                followUpAdviceField.getText(),
                currentRecord == null ? "DRAFT" : currentRecord.status(),
                currentRecord == null ? 0 : currentRecord.createdBy(),
                currentRecord == null ? null : currentRecord.completedAt());
    }

    private void showAmendmentHistory() {
        if (currentRecord == null) {
            showError("Select a saved clinical record.");
            return;
        }
        try {
            java.util.List<String> amendments = recordService.getAmendments(currentRecord.id());
            JTextArea history = new JTextArea(16, 48);
            history.setEditable(false);
            history.setLineWrap(true);
            history.setWrapStyleWord(true);
            history.setText(amendments.isEmpty() ? "No amendments have been added."
                    : String.join("\n\n------------------------------\n\n", amendments));
            history.setCaretPosition(0);
            JOptionPane.showMessageDialog(this, new JScrollPane(history),
                    "Clinical amendment history", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException | IllegalArgumentException | IllegalStateException exception) {
            showError(exception.getMessage());
        }
    }

    private void clearForm() {
        currentRecord = null;
        findingsArea.setText("");
        treatmentArea.setText("");
        prescriptionArea.setText("");
        followUpDateField.clearDate();
        followUpAdviceField.setText("");
    }

    private void setEditable(boolean editable) {
        findingsArea.setEditable(editable);
        treatmentArea.setEditable(editable);
        prescriptionArea.setEditable(editable);
        followUpDateField.setEditable(editable);
        followUpAdviceField.setEditable(editable);
        saveButton.setEnabled(editable);
        completeButton.setEnabled(editable);
        amendmentButton.setEnabled(!editable && currentRecord != null);
    }

    private static JTextArea area() {
        JTextArea area = new JTextArea();
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        return area;
    }

    private JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.BOLD, 13));
        l.setForeground(new Color(45, 59, 61));
        return l;
    }

    private void stylePrimary(JButton b) {
        b.setBackground(new Color(239, 124, 69));
        b.setForeground(Color.WHITE);
        b.setBorderPainted(false);
        b.setPreferredSize(new Dimension(125, 38));
    }

    private void styleSecondary(JButton b) {
        b.setBackground(Color.WHITE);
        b.setForeground(new Color(16, 63, 70));
        b.setPreferredSize(new Dimension(125, 38));
    }

    private void addCell(JPanel p, Component c, int x, int y, double weight) {
        GridBagConstraints g = constraints(x, y);
        g.weightx = weight;
        g.fill = GridBagConstraints.BOTH;
        p.add(c, g);
    }

    private GridBagConstraints constraints(int x, int y) {
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = x;
        g.gridy = y;
        g.insets = new Insets(5, x == 0 ? 0 : 9, 5, x == 0 ? 9 : 0);
        g.anchor = GridBagConstraints.WEST;
        return g;
    }

    private String value(String text) {
        return text == null ? "" : text;
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Clinical record", JOptionPane.ERROR_MESSAGE);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private JButton amendmentButton, completeButton, historyButton, saveButton;
    private JComboBox<String> appointmentCombo;
    private DatePickerField followUpDateField;
    private JLabel findingsLabel, followAdviceLabel, followDateLabel, patientLabel,
            prescriptionLabel, statusLabel, subtitleLabel, titleLabel, treatmentLabel;
    private JPanel actionsPanel, bodyPanel, followPanel, headerPanel, notesPanel, selectionPanel;
    private JScrollPane findingsScroll, prescriptionScroll, treatmentScroll;
    private JTabbedPane recordTabs;
    private JTextArea findingsArea, prescriptionArea, treatmentArea;
    private JTextField followUpAdviceField;
    // End of variables declaration//GEN-END:variables
}
