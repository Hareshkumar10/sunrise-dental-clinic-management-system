package sunrise.dental.clinic.ui.panel;

import sunrise.dental.clinic.model.Treatment;
import sunrise.dental.clinic.service.TreatmentService;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/** Administrator screen for adding and updating treatment records. */
public final class TreatmentManagementPanel extends JPanel {
    private final TreatmentService treatmentService = new TreatmentService();
    private DefaultTableModel tableModel;
    private List<Treatment> treatments = new ArrayList<>();
    private Treatment selectedTreatment;

    public TreatmentManagementPanel() {
        initComponents();
        configurePanel();
        configureActions();
        loadTreatments();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        searchField=new JTextField(16); codeField=new JTextField(); nameField=new JTextField();
        descriptionArea=new JTextArea(4,20); feeField=new JTextField("0.00"); durationField=new JTextField("30");
        modeLabel=new JLabel("Adding a new treatment"); countLabel=new JLabel("0 records");
        addButton=new JButton("Add treatment"); updateButton=new JButton("Update"); clearButton=new JButton("Clear");
        statusButton=new JButton("Deactivate"); searchButton=new JButton("Search");
        tableModel=new DefaultTableModel(new String[]{"Code","Treatment","Fee","Minutes","Status"},0){
            @Override public boolean isCellEditable(int row,int column){return false;}};
        treatmentTable=new JTable(tableModel); tableScrollPane=new JScrollPane(treatmentTable);
        descriptionScrollPane=new JScrollPane(descriptionArea);
    }// </editor-fold>//GEN-END:initComponents

    private void configurePanel() {
        setLayout(new BorderLayout(0,12)); setBackground(new Color(242,246,245));
        setBorder(BorderFactory.createEmptyBorder(18,22,18,22));
        add(createHeader(),BorderLayout.NORTH); add(createContent(),BorderLayout.CENTER);
    }

    private JPanel createHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        JLabel title = new JLabel("Treatment Management");
        title.setFont(new Font("Segoe UI", Font.BOLD, 23));
        JLabel subtitle = new JLabel("Maintain treatment names, fees and appointment durations");
        subtitle.setForeground(new Color(85, 102, 104));
        JPanel text = new JPanel(new BorderLayout());
        text.setOpaque(false);
        text.add(title, BorderLayout.NORTH);
        text.add(subtitle, BorderLayout.SOUTH);
        JPanel search = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        search.setOpaque(false);
        search.add(new JLabel("Search"));
        search.add(searchField);
        searchButton.addActionListener(event -> loadTreatments());
        search.add(searchButton);
        panel.add(text, BorderLayout.WEST);
        panel.add(search, BorderLayout.EAST);
        return panel;
    }

    private JPanel createContent() {
        JPanel content = new JPanel(new BorderLayout(14, 0));
        content.setOpaque(false);
        content.add(createForm(), BorderLayout.WEST);
        treatmentTable.setRowHeight(29);
        treatmentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        treatmentTable.getSelectionModel().addListSelectionListener(event -> selectTableRow());
        JPanel records = new JPanel(new BorderLayout(0, 8));
        records.setBackground(Color.WHITE);
        records.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(218, 226, 225)),
                BorderFactory.createEmptyBorder(12, 12, 12, 12)));
        records.add(countLabel, BorderLayout.NORTH);
        records.add(tableScrollPane, BorderLayout.CENTER);
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        actions.setBackground(Color.WHITE);
        statusButton.setEnabled(false);
        actions.add(statusButton);
        records.add(actions, BorderLayout.SOUTH);
        content.add(records, BorderLayout.CENTER);
        return content;
    }

    private JPanel createForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(218, 226, 225)),
                BorderFactory.createEmptyBorder(12, 14, 12, 14)));
        modeLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        addField(form, modeLabel, 0);
        addField(form, new JLabel("Treatment code *"), 1);
        addField(form, codeField, 2);
        addField(form, new JLabel("Treatment name *"), 3);
        addField(form, nameField, 4);
        addField(form, new JLabel("Description"), 5);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        addField(form, descriptionScrollPane, 6);
        addField(form, new JLabel("Standard fee (LKR) *"), 7);
        addField(form, feeField, 8);
        addField(form, new JLabel("Estimated minutes *"), 9);
        addField(form, durationField, 10);
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 7, 0));
        buttons.setBackground(Color.WHITE);
        updateButton.setEnabled(false);
        buttons.add(clearButton);
        buttons.add(updateButton);
        buttons.add(addButton);
        addField(form, buttons, 11);
        return form;
    }

    private void addField(JPanel panel, java.awt.Component component, int row) {
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = 0;
        constraints.gridy = row;
        constraints.weightx = 1;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.insets = new Insets(row == 0 ? 0 : 5, 0, 2, 0);
        panel.add(component, constraints);
    }

    private void configureActions() {
        searchField.addActionListener(event -> loadTreatments());
        addButton.addActionListener(event -> saveTreatment(false));
        updateButton.addActionListener(event -> saveTreatment(true));
        clearButton.addActionListener(event -> clearForm());
        statusButton.addActionListener(event -> changeStatus());
    }

    private void loadTreatments() {
        try {
            treatments = treatmentService.findAll(searchField.getText());
            tableModel.setRowCount(0);
            for (Treatment treatment : treatments) {
                tableModel.addRow(new Object[] {treatment.getCode(), treatment.getName(),
                        "LKR " + treatment.getStandardFee(), treatment.getEstimatedMinutes(),
                        treatment.isActive() ? "Active" : "Inactive"});
            }
            countLabel.setText(treatments.isEmpty() ? "No treatment records found"
                    : treatments.size() + " treatment record(s)");
        } catch (SQLException exception) {
            showError("Treatment records could not be loaded. " + exception.getMessage());
        }
    }

    private void selectTableRow() {
        int row = treatmentTable.getSelectedRow();
        if (row < 0 || row >= treatments.size()) return;
        selectedTreatment = treatments.get(row);
        codeField.setText(selectedTreatment.getCode());
        nameField.setText(selectedTreatment.getName());
        descriptionArea.setText(value(selectedTreatment.getDescription()));
        feeField.setText(selectedTreatment.getStandardFee().toPlainString());
        durationField.setText(Integer.toString(selectedTreatment.getEstimatedMinutes()));
        modeLabel.setText("Editing " + selectedTreatment.getCode());
        updateButton.setEnabled(true);
        statusButton.setEnabled(true);
        statusButton.setText(selectedTreatment.isActive() ? "Deactivate" : "Activate");
    }

    private void saveTreatment(boolean update) {
        if (update && selectedTreatment == null) {
            showWarning("Select a treatment to update.");
            return;
        }
        try {
            Treatment treatment = readForm(update ? selectedTreatment.getId() : 0);
            treatmentService.save(treatment);
            JOptionPane.showMessageDialog(this,
                    update ? "Treatment updated successfully." : "Treatment added successfully.",
                    update ? "Treatment updated" : "Treatment added", JOptionPane.INFORMATION_MESSAGE);
            clearForm();
            loadTreatments();
        } catch (NumberFormatException exception) {
            showWarning("Enter a valid fee and duration.");
        } catch (IllegalArgumentException | IllegalStateException | SQLException exception) {
            showError(exception.getMessage());
        }
    }

    private Treatment readForm(long id) {
        return new Treatment(id, codeField.getText().trim().toUpperCase(), nameField.getText().trim(),
                clean(descriptionArea.getText()), new BigDecimal(feeField.getText().trim()),
                Integer.parseInt(durationField.getText().trim()),
                selectedTreatment == null || selectedTreatment.isActive());
    }

    private void changeStatus() {
        if (selectedTreatment == null) return;
        boolean activate = !selectedTreatment.isActive();
        int answer = JOptionPane.showConfirmDialog(this,
                (activate ? "Activate " : "Deactivate ") + selectedTreatment.getName() + "?",
                "Confirm status change", JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) return;
        try {
            treatmentService.setActive(selectedTreatment, activate);
            JOptionPane.showMessageDialog(this, "Treatment status changed successfully.",
                    "Status updated", JOptionPane.INFORMATION_MESSAGE);
            clearForm();
            loadTreatments();
        } catch (IllegalArgumentException | IllegalStateException | SQLException exception) {
            showError(exception.getMessage());
        }
    }

    private void clearForm() {
        selectedTreatment = null;
        treatmentTable.clearSelection();
        codeField.setText("");
        nameField.setText("");
        descriptionArea.setText("");
        feeField.setText("0.00");
        durationField.setText("30");
        modeLabel.setText("Adding a new treatment");
        updateButton.setEnabled(false);
        statusButton.setEnabled(false);
        codeField.requestFocusInWindow();
    }

    private String clean(String text) { return text == null || text.isBlank() ? null : text.trim(); }
    private String value(String text) { return text == null ? "" : text; }
    private void showWarning(String message) {
        JOptionPane.showMessageDialog(this, message, "Check treatment details", JOptionPane.WARNING_MESSAGE);
    }
    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Treatment operation failed", JOptionPane.ERROR_MESSAGE);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private JButton addButton, clearButton, searchButton, statusButton, updateButton;
    private JLabel countLabel, modeLabel;
    private JScrollPane descriptionScrollPane, tableScrollPane;
    private JTable treatmentTable;
    private JTextArea descriptionArea;
    private JTextField codeField, durationField, feeField, nameField, searchField;
    // End of variables declaration//GEN-END:variables
}
