package sunrise.dental.clinic.ui.panel;

import sunrise.dental.clinic.model.Dentist;
import sunrise.dental.clinic.service.DentistService;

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
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/** Administrator screen for adding and updating dentist records. */
public final class DentistManagementPanel extends JPanel {
    private final DentistService dentistService = new DentistService();
    private DefaultTableModel tableModel;
    private List<Dentist> dentists = new ArrayList<>();
    private Dentist selectedDentist;

    public DentistManagementPanel() {
        initComponents();
        configurePanel();
        configureActions();
        loadDentists();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        searchField=new JTextField(22); codeField=new JTextField(); nameField=new JTextField();
        specializationField=new JTextField(); registrationField=new JTextField(); phoneField=new JTextField();
        emailField=new JTextField(); feeField=new JTextField("0.00"); modeLabel=new JLabel("Adding a new dentist");
        countLabel=new JLabel("0 records"); saveButton=new JButton("Add dentist"); updateButton=new JButton("Update");
        clearButton=new JButton("Clear"); statusButton=new JButton("Deactivate"); searchButton=new JButton("Search");
        tableModel=new DefaultTableModel(new String[]{"Code","Dentist","Specialization","Phone","Fee","Status"},0){
            @Override public boolean isCellEditable(int row,int column){return false;}};
        dentistTable=new JTable(tableModel); tableScrollPane=new JScrollPane(dentistTable);
    }// </editor-fold>//GEN-END:initComponents

    private void configurePanel() {
        setLayout(new BorderLayout(0,12)); setBackground(new Color(242,246,245));
        setBorder(BorderFactory.createEmptyBorder(18,22,18,22));
        add(createHeader(),BorderLayout.NORTH); add(createContent(),BorderLayout.CENTER);
    }

    private JPanel createHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        JLabel title = new JLabel("Dentist Management");
        title.setFont(new Font("Segoe UI", Font.BOLD, 23));
        JLabel subtitle = new JLabel("Add, edit and activate the dentists used for appointments");
        subtitle.setForeground(new Color(85, 102, 104));
        JPanel text = new JPanel(new BorderLayout());
        text.setOpaque(false);
        text.add(title, BorderLayout.NORTH);
        text.add(subtitle, BorderLayout.SOUTH);
        JPanel search = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        search.setOpaque(false);
        search.add(new JLabel("Search"));
        search.add(searchField);
        searchButton.addActionListener(event -> loadDentists());
        search.add(searchButton);
        panel.add(text, BorderLayout.WEST);
        panel.add(search, BorderLayout.EAST);
        return panel;
    }

    private JPanel createContent() {
        JPanel content = new JPanel(new BorderLayout(14, 0));
        content.setOpaque(false);
        content.add(createForm(), BorderLayout.WEST);

        dentistTable.setRowHeight(29);
        dentistTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        dentistTable.getSelectionModel().addListSelectionListener(event -> selectTableRow());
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
        addField(form, modeLabel, 0, 2);
        addField(form, new JLabel("Dentist code *"), 1, 1);
        addField(form, codeField, 2, 1);
        addField(form, new JLabel("Full name *"), 3, 1);
        addField(form, nameField, 4, 1);
        addField(form, new JLabel("Specialization"), 5, 1);
        addField(form, specializationField, 6, 1);
        addField(form, new JLabel("Registration number"), 7, 1);
        addField(form, registrationField, 8, 1);
        addField(form, new JLabel("Contact number"), 9, 1);
        addField(form, phoneField, 10, 1);
        addField(form, new JLabel("Email"), 11, 1);
        addField(form, emailField, 12, 1);
        addField(form, new JLabel("Consultation fee (LKR) *"), 13, 1);
        addField(form, feeField, 14, 1);
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 7, 0));
        buttons.setBackground(Color.WHITE);
        updateButton.setEnabled(false);
        buttons.add(clearButton);
        buttons.add(updateButton);
        buttons.add(saveButton);
        addField(form, buttons, 15, 2);
        return form;
    }

    private void addField(JPanel panel, java.awt.Component component, int row, int width) {
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = 0;
        constraints.gridy = row;
        constraints.gridwidth = width;
        constraints.weightx = 1;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.insets = new Insets(row == 0 ? 0 : 4, 0, 2, 0);
        panel.add(component, constraints);
    }

    private void configureActions() {
        searchField.addActionListener(event -> loadDentists());
        saveButton.addActionListener(event -> saveDentist(false));
        updateButton.addActionListener(event -> saveDentist(true));
        clearButton.addActionListener(event -> clearForm());
        statusButton.addActionListener(event -> changeStatus());
    }

    private void loadDentists() {
        try {
            dentists = dentistService.findAll(searchField.getText());
            tableModel.setRowCount(0);
            for (Dentist dentist : dentists) {
                tableModel.addRow(new Object[] {dentist.getCode(), dentist.getFullName(),
                        value(dentist.getSpecialization()), value(dentist.getContactNumber()),
                        "LKR " + dentist.getConsultationFee(),
                        dentist.isActive() ? "Active" : "Inactive"});
            }
            countLabel.setText(dentists.isEmpty() ? "No dentist records found"
                    : dentists.size() + " dentist record(s)");
        } catch (SQLException exception) {
            showError("Dentist records could not be loaded. " + exception.getMessage());
        }
    }

    private void selectTableRow() {
        int row = dentistTable.getSelectedRow();
        if (row < 0 || row >= dentists.size()) return;
        selectedDentist = dentists.get(row);
        codeField.setText(selectedDentist.getCode());
        nameField.setText(selectedDentist.getFullName());
        specializationField.setText(value(selectedDentist.getSpecialization()));
        registrationField.setText(value(selectedDentist.getRegistrationNumber()));
        phoneField.setText(value(selectedDentist.getContactNumber()));
        emailField.setText(value(selectedDentist.getEmail()));
        feeField.setText(selectedDentist.getConsultationFee().toPlainString());
        modeLabel.setText("Editing " + selectedDentist.getCode());
        updateButton.setEnabled(true);
        statusButton.setEnabled(true);
        statusButton.setText(selectedDentist.isActive() ? "Deactivate" : "Activate");
    }

    private void saveDentist(boolean update) {
        if (update && selectedDentist == null) {
            showWarning("Select a dentist to update.");
            return;
        }
        try {
            Dentist dentist = readForm(update ? selectedDentist.getId() : 0);
            dentistService.save(dentist);
            JOptionPane.showMessageDialog(this,
                    update ? "Dentist updated successfully." : "Dentist added successfully.",
                    update ? "Dentist updated" : "Dentist added", JOptionPane.INFORMATION_MESSAGE);
            clearForm();
            loadDentists();
        } catch (NumberFormatException exception) {
            showWarning("Enter a valid consultation fee.");
        } catch (IllegalArgumentException | IllegalStateException | SQLException exception) {
            showError(exception.getMessage());
        }
    }

    private Dentist readForm(long id) {
        return new Dentist(id, codeField.getText().trim().toUpperCase(), nameField.getText().trim(),
                clean(specializationField.getText()), clean(registrationField.getText()),
                clean(phoneField.getText()), clean(emailField.getText()),
                new BigDecimal(feeField.getText().trim()),
                selectedDentist == null || selectedDentist.isActive());
    }

    private void changeStatus() {
        if (selectedDentist == null) return;
        boolean activate = !selectedDentist.isActive();
        int answer = JOptionPane.showConfirmDialog(this,
                (activate ? "Activate " : "Deactivate ") + selectedDentist.getFullName() + "?",
                "Confirm status change", JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) return;
        try {
            dentistService.setActive(selectedDentist, activate);
            JOptionPane.showMessageDialog(this, "Dentist status changed successfully.",
                    "Status updated", JOptionPane.INFORMATION_MESSAGE);
            clearForm();
            loadDentists();
        } catch (IllegalArgumentException | IllegalStateException | SQLException exception) {
            showError(exception.getMessage());
        }
    }

    private void clearForm() {
        selectedDentist = null;
        dentistTable.clearSelection();
        codeField.setText("");
        nameField.setText("");
        specializationField.setText("");
        registrationField.setText("");
        phoneField.setText("");
        emailField.setText("");
        feeField.setText("0.00");
        modeLabel.setText("Adding a new dentist");
        updateButton.setEnabled(false);
        statusButton.setEnabled(false);
        codeField.requestFocusInWindow();
    }

    private String clean(String text) { return text == null || text.isBlank() ? null : text.trim(); }
    private String value(String text) { return text == null ? "" : text; }
    private void showWarning(String message) {
        JOptionPane.showMessageDialog(this, message, "Check dentist details", JOptionPane.WARNING_MESSAGE);
    }
    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Dentist operation failed", JOptionPane.ERROR_MESSAGE);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private JButton clearButton, saveButton, searchButton, statusButton, updateButton;
    private JLabel countLabel, modeLabel;
    private JTable dentistTable;
    private JScrollPane tableScrollPane;
    private JTextField codeField, emailField, feeField, nameField, phoneField,
            registrationField, searchField, specializationField;
    // End of variables declaration//GEN-END:variables
}
