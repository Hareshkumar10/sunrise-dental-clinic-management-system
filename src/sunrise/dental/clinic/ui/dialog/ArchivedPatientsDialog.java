package sunrise.dental.clinic.ui.dialog;

import sunrise.dental.clinic.model.Patient;
import sunrise.dental.clinic.service.PatientService;

import java.awt.Frame;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/** Lists archived patients and allows an authorised user to restore them. */
public final class ArchivedPatientsDialog extends JDialog {
    private final PatientService patientService = new PatientService();
    private DefaultTableModel model;
    private List<Patient> patients = new ArrayList<>();
    private boolean changed;

    public ArchivedPatientsDialog(Frame owner) {
        super(owner, "Archived Patients | Sunrise Dental Clinic", true);
        initComponents();
        setLocationRelativeTo(owner);
        searchButton.addActionListener(event -> loadPatients());
        closeButton.addActionListener(event -> dispose());
        restoreButton.addActionListener(event -> restorePatient());
        searchField.addActionListener(event -> loadPatients());
        loadPatients();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        searchLabel=new javax.swing.JLabel(); searchField=new javax.swing.JTextField(); searchButton=new javax.swing.JButton(); countLabel=new javax.swing.JLabel(); tableScrollPane=new javax.swing.JScrollPane(); table=new javax.swing.JTable(); closeButton=new javax.swing.JButton(); restoreButton=new javax.swing.JButton();
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE); setMinimumSize(new java.awt.Dimension(760,500)); setPreferredSize(new java.awt.Dimension(760,500));
        searchLabel.setText("Search archived patients"); searchButton.setText("Search"); countLabel.setText("0 archived patients"); closeButton.setText("Close"); restoreButton.setText("Restore patient");
        model=new DefaultTableModel(new String[]{"Patient No.","Patient name","Contact","Email"},0){@Override public boolean isCellEditable(int row,int column){return false;}};
        table.setModel(model); table.setRowHeight(28); table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); tableScrollPane.setViewportView(table);
        javax.swing.GroupLayout layout=new javax.swing.GroupLayout(getContentPane()); getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addGap(20).addComponent(searchLabel).addGap(10).addComponent(searchField,250,250,Short.MAX_VALUE).addGap(8).addComponent(searchButton).addGap(15).addComponent(countLabel).addGap(20)).addGroup(layout.createSequentialGroup().addGap(20).addComponent(tableScrollPane).addGap(20)).addGroup(javax.swing.GroupLayout.Alignment.TRAILING,layout.createSequentialGroup().addContainerGap(500,Short.MAX_VALUE).addComponent(closeButton,100,100,100).addGap(8).addComponent(restoreButton,130,130,130).addGap(20)));
        layout.setVerticalGroup(layout.createSequentialGroup().addGap(18).addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(searchLabel).addComponent(searchField,34,34,34).addComponent(searchButton,34,34,34).addComponent(countLabel)).addGap(14).addComponent(tableScrollPane,0,350,Short.MAX_VALUE).addGap(12).addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(closeButton,36,36,36).addComponent(restoreButton,36,36,36)).addGap(15)); pack();
    }// </editor-fold>//GEN-END:initComponents

    public boolean isChanged() { return changed; }

    private void loadPatients() {
        try {
            patients = patientService.findArchivedPatients(searchField.getText());
            model.setRowCount(0);
            for (Patient patient : patients) {
                model.addRow(new Object[] {patient.patientNumber(), patient.fullName(),
                        patient.contactNumber(), patient.email()});
            }
            countLabel.setText(patients.isEmpty() ? "No archived patients found"
                    : patients.size() + " archived patient(s)");
        } catch (SQLException | IllegalStateException exception) {
            JOptionPane.showMessageDialog(this, exception.getMessage(),
                    "Archived patients unavailable", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void restorePatient() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a patient to restore.",
                    "No patient selected", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Patient patient = patients.get(row);
        int answer = JOptionPane.showConfirmDialog(this,
                "Restore " + patient.fullName() + " to the active patient list?",
                "Confirm restore", JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) return;
        try {
            patientService.restore(patient.id());
            changed = true;
            JOptionPane.showMessageDialog(this, "Patient restored successfully.",
                    "Patient restored", JOptionPane.INFORMATION_MESSAGE);
            loadPatients();
        } catch (SQLException | IllegalArgumentException | IllegalStateException exception) {
            JOptionPane.showMessageDialog(this, exception.getMessage(),
                    "Patient not restored", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton closeButton, restoreButton, searchButton; private javax.swing.JLabel countLabel, searchLabel; private javax.swing.JTextField searchField; private javax.swing.JTable table; private javax.swing.JScrollPane tableScrollPane;
    // End of variables declaration//GEN-END:variables
}
