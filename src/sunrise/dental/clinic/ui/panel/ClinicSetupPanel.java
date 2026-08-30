package sunrise.dental.clinic.ui.panel;

import javax.swing.JPanel;

/** Holds the administrator master-data designs in two simple tabs. */
public final class ClinicSetupPanel extends JPanel {
    public ClinicSetupPanel() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setupTabs = new javax.swing.JTabbedPane();
        dentistPanel = new DentistManagementPanel();
        treatmentPanel = new TreatmentManagementPanel();

        setPreferredSize(sunrise.dental.clinic.ui.theme.UiConstants.PAGE_SIZE);
        setupTabs.addTab("Dentists", dentistPanel);
        setupTabs.addTab("Treatments", treatmentPanel);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(setupTabs, javax.swing.GroupLayout.DEFAULT_SIZE, 840, Short.MAX_VALUE));
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(setupTabs, javax.swing.GroupLayout.DEFAULT_SIZE, 620, Short.MAX_VALUE));
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            javax.swing.JFrame frame = new javax.swing.JFrame("Clinic Setup Design Preview");
            frame.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
            frame.setSize(1000, 700);
            frame.setLocationRelativeTo(null);
            frame.setContentPane(new ClinicSetupPanel());
            frame.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private DentistManagementPanel dentistPanel;
    private javax.swing.JTabbedPane setupTabs;
    private TreatmentManagementPanel treatmentPanel;
    // End of variables declaration//GEN-END:variables
}
