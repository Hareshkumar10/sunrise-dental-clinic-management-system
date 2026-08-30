package sunrise.dental.clinic.ui.panel;

import java.awt.*;
import sunrise.dental.clinic.ui.components.DatePickerField;

/** Operational and financial reports page design. */
public class ReportsPanel extends javax.swing.JPanel {
    private final sunrise.dental.clinic.service.ReportService reportService =
            new sunrise.dental.clinic.service.ReportService();

    public ReportsPanel() {
        initComponents();
        setPreferredSize(sunrise.dental.clinic.ui.theme.UiConstants.PAGE_SIZE);
        fromField.setDate(java.time.LocalDate.now().withDayOfMonth(1));
        toField.setDate(java.time.LocalDate.now());
        generateButton.addActionListener(e -> generateReport());
        printButton.addActionListener(e -> printReport());
        exportPdfButton.addActionListener(e -> exportPdf());
        generateReport();
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        headerPanel = new javax.swing.JPanel();
        titleLabel = new javax.swing.JLabel("Reports");
        subtitleLabel =
                new javax.swing.JLabel(
                        "Review clinic activity and export decision-support summaries");
        filtersPanel = new javax.swing.JPanel();
        fromField = new DatePickerField();
        toField = new DatePickerField();
        reportComboBox =
                new javax.swing.JComboBox<>(
                        new String[] {
                            "Daily appointments",
                            "Revenue summary",
                            "Treatment activity",
                            "Dentist workload"
                        });
        generateButton = new javax.swing.JButton("Generate report");
        previewPanel = new javax.swing.JPanel();
        previewTitle = new javax.swing.JLabel("Report preview");
        exportPdfButton = new javax.swing.JButton("Export PDF");
        printButton = new javax.swing.JButton("Print");
        reportTable =
                new javax.swing.JTable(
                        new Object[][] {}, new String[] {"Metric", "Current period", "Change"});
        scrollPane = new javax.swing.JScrollPane(reportTable);
        setBackground(new Color(242, 246, 245));
        setMinimumSize(new Dimension(820, 600));
        headerPanel.setBackground(Color.WHITE);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 27));
        titleLabel.setForeground(new Color(16, 63, 70));
        subtitleLabel.setForeground(new Color(99, 111, 112));
        javax.swing.GroupLayout h = new javax.swing.GroupLayout(headerPanel);
        headerPanel.setLayout(h);
        h.setHorizontalGroup(
                h.createSequentialGroup()
                        .addGap(28)
                        .addGroup(
                                h.createParallelGroup()
                                        .addComponent(titleLabel)
                                        .addComponent(subtitleLabel))
                        .addGap(0, 0, Short.MAX_VALUE));
        h.setVerticalGroup(
                h.createSequentialGroup()
                        .addGap(20)
                        .addComponent(titleLabel)
                        .addGap(6)
                        .addComponent(subtitleLabel)
                        .addGap(20));
        filtersPanel.setBackground(Color.WHITE);
        javax.swing.JLabel f = new javax.swing.JLabel("From date"),
                t = new javax.swing.JLabel("To date"),
                r = new javax.swing.JLabel("Report type");
        styleLabel(f);
        styleLabel(t);
        styleLabel(r);
        primary(generateButton);
        javax.swing.GroupLayout fl = new javax.swing.GroupLayout(filtersPanel);
        filtersPanel.setLayout(fl);
        fl.setHorizontalGroup(
                fl.createSequentialGroup()
                        .addGap(22)
                        .addGroup(
                                fl.createParallelGroup()
                                        .addComponent(f)
                                        .addComponent(fromField, 150, 150, 150))
                        .addGap(16)
                        .addGroup(
                                fl.createParallelGroup()
                                        .addComponent(t)
                                        .addComponent(toField, 150, 150, 150))
                        .addGap(16)
                        .addGroup(
                                fl.createParallelGroup()
                                        .addComponent(r)
                                        .addComponent(reportComboBox, 0, 230, Short.MAX_VALUE))
                        .addGap(16)
                        .addComponent(generateButton, 140, 140, 140)
                        .addGap(22));
        fl.setVerticalGroup(
                fl.createSequentialGroup()
                        .addGap(18)
                        .addGroup(
                                fl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(f)
                                        .addComponent(t)
                                        .addComponent(r))
                        .addGap(6)
                        .addGroup(
                                fl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(fromField, 38, 38, 38)
                                        .addComponent(toField, 38, 38, 38)
                                        .addComponent(reportComboBox, 38, 38, 38)
                                        .addComponent(generateButton, 38, 38, 38))
                        .addGap(18));
        previewPanel.setBackground(Color.WHITE);
        previewTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        previewTitle.setForeground(new Color(16, 63, 70));
        secondary(printButton);
        secondary(exportPdfButton);
        reportTable.setRowHeight(42);
        reportTable.setEnabled(false);
        scrollPane.setViewportView(reportTable);
        javax.swing.GroupLayout p = new javax.swing.GroupLayout(previewPanel);
        previewPanel.setLayout(p);
        p.setHorizontalGroup(
                p.createSequentialGroup()
                        .addGap(22)
                        .addGroup(
                                p.createParallelGroup()
                                        .addGroup(
                                                p.createSequentialGroup()
                                                        .addComponent(previewTitle)
                                                        .addGap(0, 0, Short.MAX_VALUE)
                                                        .addComponent(printButton, 90, 90, 90)
                                                        .addGap(10)
                                                        .addComponent(
                                                                exportPdfButton, 105, 105, 105))
                                        .addComponent(scrollPane))
                        .addGap(22));
        p.setVerticalGroup(
                p.createSequentialGroup()
                        .addGap(18)
                        .addGroup(
                                p.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                        .addComponent(previewTitle)
                                        .addComponent(printButton, 36, 36, 36)
                                        .addComponent(exportPdfButton, 36, 36, 36))
                        .addGap(16)
                        .addComponent(scrollPane, 0, 260, Short.MAX_VALUE)
                        .addGap(22));
        javax.swing.GroupLayout l = new javax.swing.GroupLayout(this);
        setLayout(l);
        l.setHorizontalGroup(
                l.createParallelGroup()
                        .addComponent(headerPanel)
                        .addGroup(
                                l.createSequentialGroup()
                                        .addGap(26)
                                        .addGroup(
                                                l.createParallelGroup()
                                                        .addComponent(filtersPanel)
                                                        .addComponent(previewPanel))
                                        .addGap(26)));
        l.setVerticalGroup(
                l.createSequentialGroup()
                        .addComponent(headerPanel, 94, 94, 94)
                        .addGap(22)
                        .addComponent(filtersPanel)
                        .addGap(20)
                        .addComponent(
                                previewPanel,
                                0,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                Short.MAX_VALUE)
                        .addGap(26));
    } // </editor-fold>//GEN-END:initComponents

    private void styleLabel(javax.swing.JLabel l) {
        l.setFont(new Font("Segoe UI", Font.BOLD, 13));
        l.setForeground(new Color(45, 59, 61));
    }

    private void primary(javax.swing.JButton b) {
        b.setBackground(new Color(239, 124, 69));
        b.setForeground(Color.WHITE);
        b.setBorderPainted(false);
    }

    private void secondary(javax.swing.JButton b) {
        b.setBackground(Color.WHITE);
        b.setForeground(new Color(16, 63, 70));
    }

    private void generateReport() {
        try {
            java.time.LocalDate from = fromField.getDate();
            java.time.LocalDate to = toField.getDate();
            if (from == null || to == null) {
                throw new IllegalArgumentException("Select both report dates.");
            }
            if (from.isAfter(to)) {
                throw new IllegalArgumentException("From date cannot be after To date.");
            }
            sunrise.dental.clinic.service.ReportService.Report report =
                    reportService.generate(reportComboBox.getSelectedItem().toString(), from, to);
            reportTable.setModel(
                    new javax.swing.table.DefaultTableModel(report.getColumns(), 0) {
                        public boolean isCellEditable(int r, int c) {
                            return false;
                        }
                    });
            javax.swing.table.DefaultTableModel model =
                    (javax.swing.table.DefaultTableModel) reportTable.getModel();
            for (Object[] row : report.getRows()) {
                model.addRow(row);
            }
            previewTitle.setText(report.getRows().isEmpty() ? "No report results for this period"
                    : reportComboBox.getSelectedItem() + " • " + from + " to " + to);
            printButton.setEnabled(!report.getRows().isEmpty());
            exportPdfButton.setEnabled(!report.getRows().isEmpty());
            fromField.setBorder(javax.swing.UIManager.getBorder("TextField.border"));
            toField.setBorder(javax.swing.UIManager.getBorder("TextField.border"));
        } catch (IllegalArgumentException ex) {
            fromField.setBorder(
                    javax.swing.BorderFactory.createLineBorder(new Color(196, 55, 55), 2));
            toField.setBorder(
                    javax.swing.BorderFactory.createLineBorder(new Color(196, 55, 55), 2));
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Invalid report period",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Report data could not be loaded. Check the database connection.",
                    "Report unavailable",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    private void printReport() {
        try {
            reportTable.print(
                    javax.swing.JTable.PrintMode.FIT_WIDTH,
                    new java.text.MessageFormat(previewTitle.getText()),
                    new java.text.MessageFormat("Page {0}"));
        } catch (java.awt.print.PrinterException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "The report could not be printed.",
                    "Print error",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    private void exportPdf() {
        if (reportTable.getRowCount() == 0) {
            javax.swing.JOptionPane.showMessageDialog(this, "Generate a report with data first.",
                    "Nothing to export", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        javax.swing.JFileChooser chooser = new javax.swing.JFileChooser();
        chooser.setDialogTitle("Save report PDF");
        chooser.setSelectedFile(new java.io.File("sunrise-clinic-report.pdf"));
        if (chooser.showSaveDialog(this) != javax.swing.JFileChooser.APPROVE_OPTION) return;
        java.io.File selected = chooser.getSelectedFile();
        if (!selected.getName().toLowerCase().endsWith(".pdf"))
            selected = new java.io.File(selected.getParentFile(), selected.getName() + ".pdf");
        try {
            sunrise.dental.clinic.ui.util.SimplePdfExporter.export(
                    selected.toPath(), previewTitle.getText(), reportTable);
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Report exported successfully to:\n" + selected.getAbsolutePath(),
                    "PDF exported", javax.swing.JOptionPane.INFORMATION_MESSAGE);
        } catch (java.io.IOException exception) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "The PDF could not be saved. " + exception.getMessage(),
                    "PDF export failed", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton exportPdfButton, generateButton, printButton;
    private javax.swing.JPanel filtersPanel, headerPanel, previewPanel;
    private DatePickerField fromField, toField;
    private javax.swing.JComboBox<String> reportComboBox;
    private javax.swing.JTable reportTable;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JLabel previewTitle, subtitleLabel, titleLabel;
    // End of variables declaration//GEN-END:variables
}
