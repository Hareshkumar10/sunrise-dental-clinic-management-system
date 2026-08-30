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
    private final JComboBox<String> appointmentCombo = new JComboBox<>();
    private final JLabel patientLabel = new JLabel("Select an appointment");
    private final JLabel statusLabel = new JLabel("No record selected");
    private final JTextArea findingsArea = area();
    private final JTextArea treatmentArea = area();
    private final JTextArea prescriptionArea = area();
    private final DatePickerField followUpDateField = new DatePickerField();
    private final JTextField followUpAdviceField = new JTextField();
    private final JButton saveButton = new JButton("Save draft");
    private final JButton completeButton = new JButton("Complete visit");
    private final JButton amendmentButton = new JButton("Add amendment");
    private List<ClinicalAppointment> appointments = new ArrayList<>();
    private ClinicalRecord currentRecord;

    public ClinicalRecordPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(242, 246, 245));
        setPreferredSize(sunrise.dental.clinic.ui.theme.UiConstants.PAGE_SIZE);
        add(header(), BorderLayout.NORTH);
        add(content(), BorderLayout.CENTER);
        appointmentCombo.addActionListener(event -> loadSelectedRecord());
        saveButton.addActionListener(event -> saveDraft());
        completeButton.addActionListener(event -> completeVisit());
        amendmentButton.addActionListener(event -> addAmendment());
        loadAppointments();
    }

    private JPanel header() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(18, 28, 18, 28));
        JLabel title = new JLabel("Clinical Records");
        title.setFont(new Font("Segoe UI", Font.BOLD, 27));
        title.setForeground(new Color(16, 63, 70));
        JLabel subtitle =
                new JLabel("Document findings, treatment, prescription and follow-up care");
        subtitle.setForeground(new Color(99, 111, 112));
        title.setAlignmentX(LEFT_ALIGNMENT);
        subtitle.setAlignmentX(LEFT_ALIGNMENT);
        panel.add(title);
        panel.add(Box.createVerticalStrut(5));
        panel.add(subtitle);
        return panel;
    }

    private JPanel content() {
        JPanel outer = new JPanel(new BorderLayout(0, 14));
        outer.setOpaque(false);
        outer.setBorder(BorderFactory.createEmptyBorder(18, 26, 24, 26));
        outer.add(selectionPanel(), BorderLayout.NORTH);
        outer.add(recordPanel(), BorderLayout.CENTER);
        return outer;
    }

    private JPanel selectionPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(244, 247, 246));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
        patientLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        patientLabel.setForeground(new Color(16, 63, 70));
        GridBagConstraints left = constraints(0, 0);
        left.weightx = 0.35;
        left.fill = GridBagConstraints.HORIZONTAL;
        panel.add(patientLabel, left);
        GridBagConstraints combo = constraints(1, 0);
        combo.weightx = 0.5;
        combo.fill = GridBagConstraints.HORIZONTAL;
        panel.add(appointmentCombo, combo);
        statusLabel.setForeground(new Color(99, 111, 112));
        panel.add(statusLabel, constraints(2, 0));
        return panel;
    }

    private JPanel recordPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));
        addAreaPair(
                panel,
                0,
                "Clinical findings *",
                findingsArea,
                "Treatment notes *",
                treatmentArea,
                115);
        addAreaPair(
                panel,
                2,
                "Prescription / medicine",
                prescriptionArea,
                "Follow-up advice",
                followUpAdviceField,
                70);
        addCell(panel, label("Follow-up date"), 0, 4, 1);
        GridBagConstraints date = constraints(0, 5);
        date.weightx = 1;
        date.fill = GridBagConstraints.HORIZONTAL;
        panel.add(followUpDateField, date);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actions.setOpaque(false);
        styleSecondary(amendmentButton);
        styleSecondary(saveButton);
        stylePrimary(completeButton);
        actions.add(amendmentButton);
        JButton historyButton = new JButton("View amendments");
        styleSecondary(historyButton);
        historyButton.addActionListener(event -> showAmendmentHistory());
        actions.add(historyButton);
        actions.add(saveButton);
        actions.add(completeButton);
        GridBagConstraints buttons = constraints(0, 6);
        buttons.gridwidth = 2;
        buttons.weightx = 1;
        buttons.fill = GridBagConstraints.HORIZONTAL;
        panel.add(actions, buttons);
        return panel;
    }

    private void addAreaPair(
            JPanel panel,
            int row,
            String leftText,
            JComponent left,
            String rightText,
            JComponent right,
            int height) {
        addCell(panel, label(leftText), 0, row, 0.5);
        addCell(panel, label(rightText), 1, row, 0.5);
        addCell(panel, wrap(left, height), 0, row + 1, 0.5);
        addCell(panel, wrap(right, height), 1, row + 1, 0.5);
    }

    private JComponent wrap(JComponent component, int height) {
        if (component instanceof JTextArea) {
            JScrollPane scroll = new JScrollPane(component);
            scroll.setPreferredSize(new Dimension(250, height));
            return scroll;
        }
        JPanel holder = new JPanel(new BorderLayout());
        holder.setOpaque(false);
        holder.setPreferredSize(new Dimension(250, height));
        holder.add(component, BorderLayout.NORTH);
        return holder;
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
}
