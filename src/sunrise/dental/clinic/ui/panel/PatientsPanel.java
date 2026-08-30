package sunrise.dental.clinic.ui.panel;

import sunrise.dental.clinic.model.Appointment;
import sunrise.dental.clinic.model.Patient;
import sunrise.dental.clinic.service.AppointmentService;
import sunrise.dental.clinic.service.PatientService;
import sunrise.dental.clinic.ui.dialog.PatientDialog;
import sunrise.dental.clinic.ui.dialog.ArchivedPatientsDialog;

import java.awt.Color;
import java.awt.Frame;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.SwingWorker;
import javax.swing.table.DefaultTableModel;

/** Patient-management page design used inside the main application frame. */
public class PatientsPanel extends javax.swing.JPanel {

    private static final DateTimeFormatter VISIT_DATE = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter APPOINTMENT_DATE =
            DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm a");
    private final PatientService patientService = new PatientService();
    private final AppointmentService appointmentService = new AppointmentService();
    private final boolean canManagePatients = canManagePatients();
    private List<Patient> displayedPatients = new ArrayList<>();

    public PatientsPanel() {
        initComponents();
        setPreferredSize(sunrise.dental.clinic.ui.theme.UiConstants.PAGE_SIZE);
        addPatientButton.setVisible(canManagePatients);
        editButton.setVisible(canManagePatients);
        deleteButton.setVisible(canManagePatients);
        archivedButton.setVisible(canManagePatients);
        addPatientButton.addActionListener(evt -> openPatientDialog(null, false));
        editButton.addActionListener(evt -> openSelectedPatient(false));
        viewButton.addActionListener(evt -> openSelectedPatient(true));
        searchButton.addActionListener(evt -> loadPatients(searchField.getText()));
        searchField.addActionListener(evt -> loadPatients(searchField.getText()));
        clearButton.addActionListener(
                evt -> {
                    searchField.setText("");
                    patientsTable.clearSelection();
                    loadPatients("");
                });
        deleteButton.addActionListener(evt -> archiveSelectedPatient());
        historyButton.addActionListener(evt -> showAppointmentHistory());
        archivedButton.addActionListener(evt -> showArchivedPatients());
        patientsTable.getSelectionModel().addListSelectionListener(evt -> updateActionState());
        loadPatients("");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        headerPanel = new javax.swing.JPanel();
        titleLabel = new javax.swing.JLabel();
        subtitleLabel = new javax.swing.JLabel();
        archivedButton = new javax.swing.JButton();
        addPatientButton = new javax.swing.JButton();
        filterPanel = new javax.swing.JPanel();
        searchLabel = new javax.swing.JLabel();
        searchField = new javax.swing.JTextField();
        searchButton = new javax.swing.JButton();
        clearButton = new javax.swing.JButton();
        recordsPanel = new javax.swing.JPanel();
        recordsTitleLabel = new javax.swing.JLabel();
        countLabel = new javax.swing.JLabel();
        tableScrollPane = new javax.swing.JScrollPane();
        patientsTable = new javax.swing.JTable();
        viewButton = new javax.swing.JButton();
        editButton = new javax.swing.JButton();
        deleteButton = new javax.swing.JButton();
        historyButton = new javax.swing.JButton();

        setBackground(new java.awt.Color(242, 246, 245));
        setMinimumSize(new java.awt.Dimension(820, 600));

        headerPanel.setBackground(new java.awt.Color(255, 255, 255));

        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 27)); // NOI18N
        titleLabel.setText("Patients");

        subtitleLabel.setText("Register patients and manage their contact information");

        archivedButton.setText("Archived");

        addPatientButton.setBackground(new java.awt.Color(239, 124, 69));
        addPatientButton.setText("+ Add patient");

        javax.swing.GroupLayout headerPanelLayout = new javax.swing.GroupLayout(headerPanel);
        headerPanel.setLayout(headerPanelLayout);
        headerPanelLayout.setHorizontalGroup(
            headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(headerPanelLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(titleLabel)
                    .addComponent(subtitleLabel))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 225, Short.MAX_VALUE)
                .addComponent(archivedButton)
                .addGap(10, 10, 10)
                .addComponent(addPatientButton)
                .addGap(28, 28, 28))
        );
        headerPanelLayout.setVerticalGroup(
            headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(headerPanelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(headerPanelLayout.createSequentialGroup()
                        .addComponent(titleLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(subtitleLabel))
                    .addGroup(headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(archivedButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(addPatientButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        filterPanel.setBackground(new java.awt.Color(255, 255, 255));

        searchLabel.setText("Find a patient");

        searchField.setToolTipText("Search by patient number, name, or contact number");

        searchButton.setBackground(new java.awt.Color(16, 63, 70));
        searchButton.setText("Search");

        clearButton.setText("Clear");

        javax.swing.GroupLayout filterPanelLayout = new javax.swing.GroupLayout(filterPanel);
        filterPanel.setLayout(filterPanelLayout);
        filterPanelLayout.setHorizontalGroup(
            filterPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(filterPanelLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(filterPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(searchLabel)
                    .addGroup(filterPanelLayout.createSequentialGroup()
                        .addComponent(searchField)
                        .addGap(12, 12, 12)
                        .addComponent(searchButton)
                        .addGap(10, 10, 10)
                        .addComponent(clearButton)))
                .addGap(22, 22, 22))
        );
        filterPanelLayout.setVerticalGroup(
            filterPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(filterPanelLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(searchLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(filterPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(searchField, javax.swing.GroupLayout.DEFAULT_SIZE, 38, javax.swing.GroupLayout.DEFAULT_SIZE)
                    .addComponent(searchButton)
                    .addComponent(clearButton))
                .addGap(18, 18, 18))
        );

        recordsPanel.setBackground(new java.awt.Color(255, 255, 255));

        recordsTitleLabel.setText("Patient records");

        countLabel.setText("248 patients");

        patientsTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"PT-0248", "Nadeesha Perera", "077 234 5678", "nadeesha@example.com", "1993-06-14", "2026-08-18"},
                {"PT-0247", "Kamal Fernando", "071 876 4321", "kamal@example.com", "1985-11-02", "2026-08-17"},
                {"PT-0246", "Ishara Jayasinghe", "076 555 0198", "—", "2000-03-27", "2026-08-16"},
                {"PT-0245", "Amal Rodrigo", "075 908 1224", "amal@example.com", "1978-09-09", "2026-08-15"},
                {"PT-0244", "Tharushi Silva", "072 440 8136", "tharushi@example.com", "1996-01-21", "2026-08-14"}
            },
            new String [] {
                "Patient No.", "Full name", "Contact", "Email", "Date of birth", "Last visit"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        patientsTable.setRowHeight(34);
        tableScrollPane.setViewportView(patientsTable);

        viewButton.setText("View details");

        editButton.setText("Edit / Update");

        deleteButton.setText("Archive");
        deleteButton.setToolTipText("Archive the selected patient while preserving linked clinic history");

        historyButton.setText("Appointment history");

        javax.swing.GroupLayout recordsPanelLayout = new javax.swing.GroupLayout(recordsPanel);
        recordsPanel.setLayout(recordsPanelLayout);
        recordsPanelLayout.setHorizontalGroup(
            recordsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(recordsPanelLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(recordsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(tableScrollPane)
                    .addGroup(recordsPanelLayout.createSequentialGroup()
                        .addComponent(recordsTitleLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(countLabel))
                    .addGroup(recordsPanelLayout.createSequentialGroup()
                        .addComponent(viewButton)
                        .addGap(10, 10, 10)
                        .addComponent(editButton)
                        .addGap(10, 10, 10)
                        .addComponent(deleteButton)
                        .addGap(10, 10, 10)
                        .addComponent(historyButton)))
                .addGap(22, 22, 22))
        );
        recordsPanelLayout.setVerticalGroup(
            recordsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(recordsPanelLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(recordsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(recordsTitleLabel)
                    .addComponent(countLabel))
                .addGap(15, 15, 15)
                .addComponent(tableScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 255, Short.MAX_VALUE)
                .addGap(14, 14, 14)
                .addGroup(recordsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(viewButton)
                    .addComponent(editButton)
                    .addComponent(deleteButton)
                    .addComponent(historyButton))
                .addGap(18, 18, 18))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(headerPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(filterPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(recordsPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(26, 26, 26))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(headerPanel)
                .addGap(22, 22, 22)
                .addComponent(filterPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(recordsPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(26, 26, 26))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void configureActionButton(javax.swing.JButton button, String text, boolean primary) {
        button.setBackground(primary ? new Color(16, 63, 70) : Color.WHITE);
        button.setForeground(primary ? Color.WHITE : new Color(16, 63, 70));
        button.setFont(new java.awt.Font("Segoe UI", primary ? 1 : 0, 12));
        button.setText(text);
        button.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        if (primary) {
            button.setBorderPainted(false);
        }
    }

    private void loadPatients(String searchText) {
        setLoading(true);
        new SwingWorker<List<Patient>, Void>() {
            @Override
            protected List<Patient> doInBackground() throws SQLException {
                return patientService.findActivePatients(searchText);
            }

            @Override
            protected void done() {
                try {
                    displayedPatients = get();
                    refreshTable();
                } catch (Exception exception) {
                    JOptionPane.showMessageDialog(
                            PatientsPanel.this,
                            "Patient records could not be loaded. Check the database connection.",
                            "Patients unavailable",
                            JOptionPane.ERROR_MESSAGE);
                } finally {
                    setLoading(false);
                }
            }
        }.execute();
    }

    private void refreshTable() {
        DefaultTableModel model = (DefaultTableModel) patientsTable.getModel();
        model.setRowCount(0);
        for (Patient patient : displayedPatients) {
            model.addRow(
                    new Object[] {
                        patient.patientNumber(),
                        patient.fullName(),
                        patient.contactNumber(),
                        patient.email() == null ? "—" : patient.email(),
                        patient.dateOfBirth() == null ? "—" : patient.dateOfBirth(),
                        patient.lastVisit() == null ? "—" : VISIT_DATE.format(patient.lastVisit())
                    });
        }
        countLabel.setText(displayedPatients.isEmpty() ? "No patients found"
                : displayedPatients.size()
                        + (displayedPatients.size() == 1 ? " patient" : " patients"));
        updateActionState();
    }

    private void setLoading(boolean loading) {
        searchButton.setEnabled(!loading);
        addPatientButton.setEnabled(!loading);
        countLabel.setText(loading ? "Loading..." : countLabel.getText());
    }

    private Patient selectedPatient() {
        int selectedRow = patientsTable.getSelectedRow();
        return selectedRow < 0 ? null : displayedPatients.get(selectedRow);
    }

    private void openSelectedPatient(boolean readOnly) {
        Patient patient = selectedPatient();
        if (patient == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Select a patient first.",
                    "No patient selected",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        openPatientDialog(patient, readOnly);
    }

    private void openPatientDialog(Patient patient, boolean readOnly) {
        if (!readOnly && !canManagePatients) {
            showAccessDenied();
            return;
        }
        java.awt.Window owner = javax.swing.SwingUtilities.getWindowAncestor(this);
        PatientDialog dialog = new PatientDialog((Frame) owner, true, patient, readOnly);
        dialog.setVisible(true);
        if (dialog.isSaved()) {
            loadPatients(searchField.getText());
        }
    }

    private void archiveSelectedPatient() {
        if (!canManagePatients) {
            showAccessDenied();
            return;
        }
        Patient patient = selectedPatient();
        if (patient == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Select a patient first.",
                    "No patient selected",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        boolean confirmed =
                sunrise.dental.clinic.ui.util.UiActions.confirm(
                        this,
                        "Archive patient?",
                        patient.fullName()
                                + " will be hidden from active lists. Existing history is"
                                + " preserved.",
                        "Archive patient");
        if (!confirmed) {
            return;
        }
        try {
            patientService.archive(patient.id());
            JOptionPane.showMessageDialog(
                    this,
                    patient.patientNumber() + " was archived successfully.",
                    "Patient archived",
                    JOptionPane.INFORMATION_MESSAGE);
            loadPatients(searchField.getText());
        } catch (SQLException | IllegalArgumentException exception) {
            JOptionPane.showMessageDialog(
                    this,
                    exception.getMessage(),
                    "Patient not archived",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showAppointmentHistory() {
        Patient patient = selectedPatient();
        if (patient == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Select a patient first.",
                    "No patient selected",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            List<Appointment> appointments = appointmentService.findPatientHistory(patient.id());
            showAppointmentHistoryDialog(patient, appointments);
        } catch (SQLException exception) {
            JOptionPane.showMessageDialog(
                    this,
                    "Appointment history could not be loaded. Check the database connection.",
                    "History unavailable",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showArchivedPatients() {
        if (!canManagePatients) {
            showAccessDenied();
            return;
        }
        java.awt.Window owner = javax.swing.SwingUtilities.getWindowAncestor(this);
        ArchivedPatientsDialog dialog = new ArchivedPatientsDialog((Frame) owner);
        dialog.setVisible(true);
        if (dialog.isChanged()) loadPatients(searchField.getText());
    }

    private void showAppointmentHistoryDialog(Patient patient, List<Appointment> appointments) {
        DefaultTableModel model =
                new DefaultTableModel(
                        new String[] {"Date and time", "Dentist", "Treatment", "Status"}, 0) {
                    @Override
                    public boolean isCellEditable(int row, int column) {
                        return false;
                    }
                };

        for (Appointment appointment : appointments) {
            model.addRow(
                    new Object[] {
                        APPOINTMENT_DATE.format(appointment.scheduledStart()),
                        appointment.dentistName(),
                        appointment.treatmentName(),
                        appointment.status()
                    });
        }

        javax.swing.JTable historyTable = new javax.swing.JTable(model);
        historyTable.setRowHeight(28);
        javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(historyTable);
        scrollPane.setPreferredSize(new java.awt.Dimension(650, 240));

        String message =
                appointments.isEmpty()
                        ? "No appointments were found for " + patient.fullName() + "."
                        : patient.fullName() + " - " + patient.patientNumber();
        JOptionPane.showMessageDialog(
                this,
                new Object[] {message, scrollPane},
                "Appointment history",
                JOptionPane.PLAIN_MESSAGE);
    }

    private void updateActionState() {
        boolean selected = patientsTable != null && patientsTable.getSelectedRow() >= 0;
        if (viewButton != null) {
            viewButton.setEnabled(selected);
            editButton.setEnabled(selected && canManagePatients);
            deleteButton.setEnabled(selected && canManagePatients);
            historyButton.setEnabled(selected);
        }
    }

    private boolean canManagePatients() {
        String role = sunrise.dental.clinic.service.SessionContext.getRole();
        return "Administrator".equalsIgnoreCase(role) || "Receptionist".equalsIgnoreCase(role);
    }

    private void showAccessDenied() {
        JOptionPane.showMessageDialog(
                this,
                "Your role can view patient records but cannot change them.",
                "Access denied",
                JOptionPane.WARNING_MESSAGE);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addPatientButton;
    private javax.swing.JButton archivedButton;
    private javax.swing.JButton clearButton;
    private javax.swing.JLabel countLabel;
    private javax.swing.JButton deleteButton;
    private javax.swing.JButton editButton;
    private javax.swing.JPanel filterPanel;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JButton historyButton;
    private javax.swing.JTable patientsTable;
    private javax.swing.JPanel recordsPanel;
    private javax.swing.JLabel recordsTitleLabel;
    private javax.swing.JButton searchButton;
    private javax.swing.JTextField searchField;
    private javax.swing.JLabel searchLabel;
    private javax.swing.JLabel subtitleLabel;
    private javax.swing.JScrollPane tableScrollPane;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JButton viewButton;
    // End of variables declaration//GEN-END:variables
}
