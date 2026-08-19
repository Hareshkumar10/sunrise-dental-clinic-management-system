package com.hareshkumar.sunrisedental.ui.view;

import com.hareshkumar.sunrisedental.domain.RoleCode;
import com.hareshkumar.sunrisedental.ui.patient.PatientClient;
import com.hareshkumar.sunrisedental.ui.patient.PatientEditor;
import com.hareshkumar.sunrisedental.ui.patient.PatientRecord;
import com.hareshkumar.sunrisedental.ui.session.SessionContext;
import com.hareshkumar.sunrisedental.ui.theme.UiFactory;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public final class PatientPanel extends BasePanel {
    private final SessionContext session;
    private final PatientClient client = new PatientClient();
    private final JTextField search = new JTextField(24);
    private final JLabel status = new JLabel("Press Find to load patients");
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Patient no.", "Name", "Phone", "City", "Status"}, 0) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JTable table = new JTable(model);
    private List<PatientRecord> records = List.of();

    public PatientPanel(SessionContext session) {
        this.session = session;
        JPanel heading = new JPanel(new BorderLayout()); heading.setOpaque(false);
        JPanel labels = new JPanel(new BorderLayout()); labels.setOpaque(false);
        labels.add(UiFactory.title("Patients"), BorderLayout.NORTH);
        labels.add(UiFactory.subtitle("Register, search and maintain Sri Lankan patient records."), BorderLayout.SOUTH);
        heading.add(labels, BorderLayout.WEST);
        JButton addButton = UiFactory.primaryButton("Register patient");
        addButton.addActionListener(event -> edit(null)); heading.add(addButton, BorderLayout.EAST);
        add(heading, BorderLayout.NORTH);

        JPanel card = UiFactory.card(); card.setLayout(new BorderLayout(10, 10));
        JPanel tools = new JPanel(new FlowLayout(FlowLayout.LEFT)); tools.setOpaque(false);
        tools.add(new JLabel("Search")); tools.add(search);
        JButton find = new JButton("Find"); find.addActionListener(event -> load()); tools.add(find);
        JButton edit = new JButton("Edit"); edit.addActionListener(event -> edit(selected())); tools.add(edit);
        JButton deactivate = new JButton("Deactivate"); deactivate.addActionListener(event -> deactivate()); tools.add(deactivate);
        tools.add(status); card.add(tools, BorderLayout.NORTH);
        table.setRowHeight(34); table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setAutoCreateRowSorter(true); card.add(new JScrollPane(table), BorderLayout.CENTER);
        add(card, BorderLayout.CENTER); search.addActionListener(event -> load());
    }

    private void load() {
        status.setText("Loading...");
        client.search(search.getText(), session.accessToken()).whenComplete((items, error) -> SwingUtilities.invokeLater(() -> {
            if (error != null) { status.setText(message(error)); return; }
            records = items; model.setRowCount(0);
            for (PatientRecord patient : items) model.addRow(new Object[]{patient.patientNumber(), patient.fullName(), patient.contactNumber(), patient.city(), patient.active() ? "Active" : "Inactive"});
            status.setText(items.size() + " patient(s)");
        }));
    }

    private PatientRecord selected() {
        int row = table.getSelectedRow();
        return row < 0 ? null : records.get(table.convertRowIndexToModel(row));
    }

    private void edit(PatientRecord current) {
        if (session.role() == RoleCode.DENTIST) { JOptionPane.showMessageDialog(this, "Dentist access is read-only."); return; }
        PatientRecord input = PatientEditor.show(this, current); if (input == null) return;
        status.setText("Saving...");
        client.save(input, session.accessToken()).whenComplete((patient, error) -> SwingUtilities.invokeLater(() -> {
            if (error != null) { JOptionPane.showMessageDialog(this, message(error), "Patient", JOptionPane.ERROR_MESSAGE); status.setText("Save failed"); }
            else load();
        }));
    }

    private void deactivate() {
        if (session.role() != RoleCode.ADMIN) { JOptionPane.showMessageDialog(this, "Only an administrator can deactivate patient records."); return; }
        PatientRecord patient = selected(); if (patient == null) return;
        if (JOptionPane.showConfirmDialog(this, "Deactivate " + patient.fullName() + "? The clinical record will be preserved.", "Confirm", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
        client.deactivate(patient.id(), session.accessToken()).whenComplete((value, error) -> SwingUtilities.invokeLater(() -> { if (error != null) status.setText(message(error)); else load(); }));
    }

    private String message(Throwable error) {
        Throwable cause = error instanceof java.util.concurrent.CompletionException ? error.getCause() : error;
        return cause.getMessage() == null ? "Request failed" : cause.getMessage();
    }
}
