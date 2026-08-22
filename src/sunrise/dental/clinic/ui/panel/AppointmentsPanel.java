package sunrise.dental.clinic.ui.panel;

import java.awt.Color;

/** Appointment scheduling and daily-list design. */
public class AppointmentsPanel extends javax.swing.JPanel {

    public AppointmentsPanel() { initComponents(); setPreferredSize(sunrise.dental.clinic.ui.theme.UiConstants.PAGE_SIZE); addButton.addActionListener(e -> openAppointmentDialog()); rescheduleButton.addActionListener(e -> selectedAppointmentAction(this::openAppointmentDialog)); clearButton.addActionListener(e -> sunrise.dental.clinic.ui.util.UiActions.clearInputs(this)); cancelButton.addActionListener(e -> selectedAppointmentAction(() -> sunrise.dental.clinic.ui.util.UiActions.confirm(this,"Cancel appointment?","The appointment will remain available in the status and audit history.","Cancel appointment"))); checkInButton.addActionListener(e -> selectedAppointmentAction(() -> javax.swing.JOptionPane.showMessageDialog(this,"The selected appointment is ready to be checked in.","Status confirmation",javax.swing.JOptionPane.INFORMATION_MESSAGE))); applyButton.addActionListener(e -> validateFilterDate()); }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        headerPanel = new javax.swing.JPanel(); titleLabel = new javax.swing.JLabel(); subtitleLabel = new javax.swing.JLabel();
        addButton = new javax.swing.JButton(); filtersPanel = new javax.swing.JPanel(); dateLabel = new javax.swing.JLabel();
        dateField = new javax.swing.JTextField(); dentistLabel = new javax.swing.JLabel(); dentistComboBox = new javax.swing.JComboBox<>();
        statusLabel = new javax.swing.JLabel(); statusComboBox = new javax.swing.JComboBox<>(); applyButton = new javax.swing.JButton(); clearButton = new javax.swing.JButton();
        schedulePanel = new javax.swing.JPanel(); scheduleTitleLabel = new javax.swing.JLabel(); countLabel = new javax.swing.JLabel();
        tableScrollPane = new javax.swing.JScrollPane(); appointmentsTable = new javax.swing.JTable(); checkInButton = new javax.swing.JButton();
        rescheduleButton = new javax.swing.JButton(); cancelButton = new javax.swing.JButton(); printButton = new javax.swing.JButton();

        setBackground(new Color(242, 246, 245)); setMinimumSize(new java.awt.Dimension(820, 600));
        headerPanel.setBackground(Color.WHITE); titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 27));
        titleLabel.setForeground(new Color(16, 63, 70)); titleLabel.setText("Appointments");
        subtitleLabel.setForeground(new Color(99, 111, 112)); subtitleLabel.setText("Manage bookings and monitor the daily clinic schedule");
        stylePrimary(addButton, "+ New appointment");
        javax.swing.GroupLayout h = new javax.swing.GroupLayout(headerPanel); headerPanel.setLayout(h);
        h.setHorizontalGroup(h.createSequentialGroup().addGap(28).addGroup(h.createParallelGroup().addComponent(titleLabel).addComponent(subtitleLabel)).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 250, Short.MAX_VALUE).addComponent(addButton, 165, 165, 165).addGap(28));
        h.setVerticalGroup(h.createSequentialGroup().addGap(20).addGroup(h.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addGroup(h.createSequentialGroup().addComponent(titleLabel).addGap(6).addComponent(subtitleLabel)).addComponent(addButton, 40, 40, 40)).addGap(20));

        filtersPanel.setBackground(Color.WHITE); configureLabel(dateLabel, "Schedule date"); configureLabel(dentistLabel, "Dentist"); configureLabel(statusLabel, "Status");
        dateField.setText("2026-08-22"); dentistComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"All dentists", "Dr. Silva", "Dr. Perera", "Dr. Fernando"}));
        statusComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"All statuses", "Scheduled", "Confirmed", "Checked in", "Completed", "Cancelled"}));
        stylePrimary(applyButton, "Apply filters");
        styleSecondary(clearButton, "Clear");
        javax.swing.GroupLayout f = new javax.swing.GroupLayout(filtersPanel); filtersPanel.setLayout(f);
        f.setHorizontalGroup(f.createSequentialGroup().addGap(22).addGroup(f.createParallelGroup().addComponent(dateLabel).addComponent(dateField, 150, 150, 150)).addGap(14).addGroup(f.createParallelGroup().addComponent(dentistLabel).addComponent(dentistComboBox, 0, 180, Short.MAX_VALUE)).addGap(14).addGroup(f.createParallelGroup().addComponent(statusLabel).addComponent(statusComboBox, 0, 170, Short.MAX_VALUE)).addGap(14).addComponent(clearButton, 82, 82, 82).addGap(10).addComponent(applyButton, 112, 112, 112).addGap(22));
        f.setVerticalGroup(f.createSequentialGroup().addGap(18).addGroup(f.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(dateLabel).addComponent(dentistLabel).addComponent(statusLabel)).addGap(6).addGroup(f.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(dateField, 38, 38, 38).addComponent(dentistComboBox, 38, 38, 38).addComponent(statusComboBox, 38, 38, 38).addComponent(clearButton,38,38,38).addComponent(applyButton, 38, 38, 38)).addGap(18));

        schedulePanel.setBackground(Color.WHITE); scheduleTitleLabel.setFont(new java.awt.Font("Segoe UI", 1, 18)); scheduleTitleLabel.setForeground(new Color(16, 63, 70)); scheduleTitleLabel.setText("Daily schedule"); countLabel.setForeground(new Color(99, 111, 112)); countLabel.setText("12 appointments");
        appointmentsTable.setModel(new javax.swing.table.DefaultTableModel(new Object[][]{{"APT-1024","09:00 AM","Nadeesha Perera","Dr. Silva","Check-up","Confirmed"},{"APT-1025","10:30 AM","Kamal Fernando","Dr. Perera","Cleaning","Checked in"},{"APT-1026","01:00 PM","Ishara Jayasinghe","Dr. Silva","Root canal","Scheduled"},{"APT-1027","03:30 PM","Amal Rodrigo","Dr. Fernando","Consultation","Pending"}},new String[]{"Appointment","Time","Patient","Dentist","Treatment","Status"}){public boolean isCellEditable(int r,int c){return false;}});
        appointmentsTable.setRowHeight(34); appointmentsTable.setSelectionBackground(new Color(214,230,228)); tableScrollPane.setViewportView(appointmentsTable);
        stylePrimary(checkInButton, "Check in"); styleSecondary(rescheduleButton, "Reschedule"); styleSecondary(cancelButton, "Cancel"); styleSecondary(printButton, "Print schedule");
        rescheduleButton.setToolTipText("Update or reschedule the selected appointment");
        cancelButton.setToolTipText("Cancel/delete the selected appointment while retaining audit history");
        javax.swing.GroupLayout s = new javax.swing.GroupLayout(schedulePanel); schedulePanel.setLayout(s);
        s.setHorizontalGroup(s.createSequentialGroup().addGap(22).addGroup(s.createParallelGroup().addComponent(tableScrollPane).addGroup(s.createSequentialGroup().addComponent(scheduleTitleLabel).addGap(12).addComponent(countLabel).addGap(0,0,Short.MAX_VALUE)).addGroup(javax.swing.GroupLayout.Alignment.TRAILING,s.createSequentialGroup().addGap(0,0,Short.MAX_VALUE).addComponent(printButton,120,120,120).addGap(10).addComponent(cancelButton,95,95,95).addGap(10).addComponent(rescheduleButton,110,110,110).addGap(10).addComponent(checkInButton,100,100,100))).addGap(22));
        s.setVerticalGroup(s.createSequentialGroup().addGap(19).addGroup(s.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(scheduleTitleLabel).addComponent(countLabel)).addGap(15).addComponent(tableScrollPane,0,220,Short.MAX_VALUE).addGap(14).addGroup(s.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(printButton,36,36,36).addComponent(cancelButton,36,36,36).addComponent(rescheduleButton,36,36,36).addComponent(checkInButton,36,36,36)).addGap(18));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this); setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup().addComponent(headerPanel).addGroup(layout.createSequentialGroup().addGap(26).addGroup(layout.createParallelGroup().addComponent(filtersPanel).addComponent(schedulePanel)).addGap(26)));
        layout.setVerticalGroup(layout.createSequentialGroup().addComponent(headerPanel,94,94,94).addGap(22).addComponent(filtersPanel).addGap(20).addComponent(schedulePanel,0,javax.swing.GroupLayout.DEFAULT_SIZE,Short.MAX_VALUE).addGap(26));
    }// </editor-fold>//GEN-END:initComponents

    private void configureLabel(javax.swing.JLabel l,String t){l.setFont(new java.awt.Font("Segoe UI",1,13));l.setForeground(new Color(45,59,61));l.setText(t);}
    private void stylePrimary(javax.swing.JButton b,String t){b.setBackground(new Color(239,124,69));b.setForeground(Color.WHITE);b.setFont(new java.awt.Font("Segoe UI",1,13));b.setText(t);b.setBorderPainted(false);}
    private void styleSecondary(javax.swing.JButton b,String t){b.setBackground(Color.WHITE);b.setForeground(new Color(16,63,70));b.setText(t);}
    private void openAppointmentDialog(){java.awt.Window owner=javax.swing.SwingUtilities.getWindowAncestor(this);new sunrise.dental.clinic.ui.dialog.AppointmentDialog((java.awt.Frame)owner,true).setVisible(true);}
    private void selectedAppointmentAction(Runnable action){if(appointmentsTable.getSelectedRow()<0){javax.swing.JOptionPane.showMessageDialog(this,"Select an appointment first.","No appointment selected",javax.swing.JOptionPane.WARNING_MESSAGE);return;}action.run();}
    private void validateFilterDate(){try{java.time.LocalDate.parse(dateField.getText().trim());dateField.setBorder(javax.swing.UIManager.getBorder("TextField.border"));}catch(java.time.format.DateTimeParseException ex){dateField.setBorder(javax.swing.BorderFactory.createLineBorder(new Color(196,55,55),2));javax.swing.JOptionPane.showMessageDialog(this,"Enter the schedule date as YYYY-MM-DD.","Invalid date",javax.swing.JOptionPane.WARNING_MESSAGE);}}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addButton,applyButton,cancelButton,checkInButton,clearButton,printButton,rescheduleButton; private javax.swing.JTable appointmentsTable;
    private javax.swing.JLabel countLabel,dateLabel,dentistLabel,scheduleTitleLabel,statusLabel,subtitleLabel,titleLabel; private javax.swing.JTextField dateField;
    private javax.swing.JComboBox<String> dentistComboBox,statusComboBox; private javax.swing.JPanel filtersPanel,headerPanel,schedulePanel; private javax.swing.JScrollPane tableScrollPane;
    // End of variables declaration//GEN-END:variables
}
