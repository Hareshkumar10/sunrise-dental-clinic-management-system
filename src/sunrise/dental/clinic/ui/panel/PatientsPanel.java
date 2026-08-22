package sunrise.dental.clinic.ui.panel;

import java.awt.Color;

/**
 * Patient-management page design used inside the main application frame.
 */
public class PatientsPanel extends javax.swing.JPanel {

    public PatientsPanel() {
        initComponents();
        setPreferredSize(sunrise.dental.clinic.ui.theme.UiConstants.PAGE_SIZE);
        addPatientButton.addActionListener(evt -> openPatientDialog());
        editButton.addActionListener(evt -> openPatientDialog());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        headerPanel = new javax.swing.JPanel();
        titleLabel = new javax.swing.JLabel();
        subtitleLabel = new javax.swing.JLabel();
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
        historyButton = new javax.swing.JButton();
        deleteButton = new javax.swing.JButton();

        setBackground(new Color(242, 246, 245));
        setMinimumSize(new java.awt.Dimension(820, 600));

        headerPanel.setBackground(Color.WHITE);
        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 27));
        titleLabel.setForeground(new Color(16, 63, 70));
        titleLabel.setText("Patients");
        subtitleLabel.setFont(new java.awt.Font("Segoe UI", 0, 13));
        subtitleLabel.setForeground(new Color(99, 111, 112));
        subtitleLabel.setText("Register patients and manage their contact information");
        addPatientButton.setBackground(new Color(239, 124, 69));
        addPatientButton.setFont(new java.awt.Font("Segoe UI", 1, 13));
        addPatientButton.setForeground(Color.WHITE);
        addPatientButton.setText("+ Add patient");
        addPatientButton.setBorderPainted(false);
        addPatientButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout headerPanelLayout = new javax.swing.GroupLayout(headerPanel);
        headerPanel.setLayout(headerPanelLayout);
        headerPanelLayout.setHorizontalGroup(headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(headerPanelLayout.createSequentialGroup().addGap(28, 28, 28)
                .addGroup(headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(titleLabel).addComponent(subtitleLabel))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 315, Short.MAX_VALUE)
                .addComponent(addPatientButton, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(28, 28, 28)));
        headerPanelLayout.setVerticalGroup(headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(headerPanelLayout.createSequentialGroup().addGap(20, 20, 20)
                .addGroup(headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addGroup(headerPanelLayout.createSequentialGroup().addComponent(titleLabel).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(subtitleLabel))
                    .addComponent(addPatientButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(20, Short.MAX_VALUE)));

        filterPanel.setBackground(Color.WHITE);
        searchLabel.setFont(new java.awt.Font("Segoe UI", 1, 13));
        searchLabel.setForeground(new Color(45, 59, 61));
        searchLabel.setText("Find a patient");
        searchField.setFont(new java.awt.Font("Segoe UI", 0, 14));
        searchField.setToolTipText("Search by patient number, name, or contact number");
        searchButton.setBackground(new Color(16, 63, 70));
        searchButton.setFont(new java.awt.Font("Segoe UI", 1, 13));
        searchButton.setForeground(Color.WHITE);
        searchButton.setText("Search");
        searchButton.setBorderPainted(false);
        clearButton.setBackground(Color.WHITE);
        clearButton.setForeground(new Color(16, 63, 70));
        clearButton.setText("Clear");

        javax.swing.GroupLayout filterPanelLayout = new javax.swing.GroupLayout(filterPanel);
        filterPanel.setLayout(filterPanelLayout);
        filterPanelLayout.setHorizontalGroup(filterPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(filterPanelLayout.createSequentialGroup().addGap(22, 22, 22)
                .addGroup(filterPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(searchLabel)
                    .addGroup(filterPanelLayout.createSequentialGroup().addComponent(searchField, javax.swing.GroupLayout.DEFAULT_SIZE, 515, Short.MAX_VALUE)
                        .addGap(12, 12, 12).addComponent(searchButton, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10).addComponent(clearButton, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(22, 22, 22)));
        filterPanelLayout.setVerticalGroup(filterPanelLayout.createSequentialGroup().addGap(17, 17, 17).addComponent(searchLabel)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(filterPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(searchField, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(searchButton, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(clearButton, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)).addGap(18, 18, 18));

        recordsPanel.setBackground(Color.WHITE);
        recordsTitleLabel.setFont(new java.awt.Font("Segoe UI", 1, 18));
        recordsTitleLabel.setForeground(new Color(16, 63, 70));
        recordsTitleLabel.setText("Patient records");
        countLabel.setForeground(new Color(99, 111, 112));
        countLabel.setText("248 patients");
        patientsTable.setFont(new java.awt.Font("Segoe UI", 0, 13));
        patientsTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {{"PT-0248", "Nadeesha Perera", "077 234 5678", "nadeesha@example.com", "1993-06-14", "2026-08-18"},
                {"PT-0247", "Kamal Fernando", "071 876 4321", "kamal@example.com", "1985-11-02", "2026-08-17"},
                {"PT-0246", "Ishara Jayasinghe", "076 555 0198", "—", "2000-03-27", "2026-08-16"},
                {"PT-0245", "Amal Rodrigo", "075 908 1224", "amal@example.com", "1978-09-09", "2026-08-15"},
                {"PT-0244", "Tharushi Silva", "072 440 8136", "tharushi@example.com", "1996-01-21", "2026-08-14"}},
            new String [] {"Patient No.", "Full name", "Contact", "Email", "Date of birth", "Last visit"}) {
            final boolean[] canEdit = new boolean[] {false, false, false, false, false, false};
            public boolean isCellEditable(int rowIndex, int columnIndex) { return canEdit[columnIndex]; }
        });
        patientsTable.setRowHeight(34);
        patientsTable.setSelectionBackground(new Color(214, 230, 228));
        patientsTable.setSelectionForeground(new Color(16, 63, 70));
        tableScrollPane.setViewportView(patientsTable);
        configureActionButton(viewButton, "View details", true);
        configureActionButton(editButton, "Edit patient", false);
        configureActionButton(historyButton, "Appointment history", false);
        configureActionButton(deleteButton, "Archive", false);
        deleteButton.setToolTipText("Archive the selected patient while preserving linked clinic history");
        clearButton.addActionListener(evt -> sunrise.dental.clinic.ui.util.UiActions.clearInputs(this));
        deleteButton.addActionListener(evt -> sunrise.dental.clinic.ui.util.UiActions.confirm(this, "Archive patient?", "The patient will be hidden from active lists while clinical and billing history is preserved.", "Archive patient"));

        javax.swing.GroupLayout recordsPanelLayout = new javax.swing.GroupLayout(recordsPanel);
        recordsPanel.setLayout(recordsPanelLayout);
        recordsPanelLayout.setHorizontalGroup(recordsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(recordsPanelLayout.createSequentialGroup().addGap(22, 22, 22)
                .addGroup(recordsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(tableScrollPane)
                    .addGroup(recordsPanelLayout.createSequentialGroup().addComponent(recordsTitleLabel).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(countLabel).addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, recordsPanelLayout.createSequentialGroup().addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(viewButton, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(10)
                        .addComponent(editButton, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(10)
                        .addComponent(deleteButton, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(10)
                        .addComponent(historyButton, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(22, 22, 22)));
        recordsPanelLayout.setVerticalGroup(recordsPanelLayout.createSequentialGroup().addGap(19, 19, 19)
            .addGroup(recordsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(recordsTitleLabel).addComponent(countLabel))
            .addGap(15, 15, 15).addComponent(tableScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 255, Short.MAX_VALUE)
            .addGap(14, 14, 14).addGroup(recordsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(viewButton, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(editButton, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(deleteButton, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(historyButton, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)).addGap(18, 18, 18));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(headerPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup().addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(filterPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(recordsPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)).addGap(26, 26, 26)));
        layout.setVerticalGroup(layout.createSequentialGroup().addComponent(headerPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(22, 22, 22).addComponent(filterPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(20, 20, 20).addComponent(recordsPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addGap(26, 26, 26));
    }// </editor-fold>//GEN-END:initComponents

    private void configureActionButton(javax.swing.JButton button, String text, boolean primary) {
        button.setBackground(primary ? new Color(16, 63, 70) : Color.WHITE);
        button.setForeground(primary ? Color.WHITE : new Color(16, 63, 70));
        button.setFont(new java.awt.Font("Segoe UI", primary ? 1 : 0, 12));
        button.setText(text);
        button.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        if (primary) { button.setBorderPainted(false); }
    }

    private void openPatientDialog() {
        java.awt.Window owner = javax.swing.SwingUtilities.getWindowAncestor(this);
        new sunrise.dental.clinic.ui.dialog.PatientDialog((java.awt.Frame) owner, true).setVisible(true);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addPatientButton; private javax.swing.JButton clearButton; private javax.swing.JButton deleteButton; private javax.swing.JLabel countLabel;
    private javax.swing.JButton editButton; private javax.swing.JPanel filterPanel; private javax.swing.JPanel headerPanel; private javax.swing.JButton historyButton;
    private javax.swing.JTable patientsTable; private javax.swing.JPanel recordsPanel; private javax.swing.JLabel recordsTitleLabel; private javax.swing.JButton searchButton;
    private javax.swing.JTextField searchField; private javax.swing.JLabel searchLabel; private javax.swing.JLabel subtitleLabel; private javax.swing.JScrollPane tableScrollPane;
    private javax.swing.JLabel titleLabel; private javax.swing.JButton viewButton;
    // End of variables declaration//GEN-END:variables
}
