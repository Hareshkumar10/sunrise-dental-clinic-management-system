package sunrise.dental.clinic.ui.panel;

import sunrise.dental.clinic.dao.BillingDao.BillingSummary;
import sunrise.dental.clinic.model.Bill;
import sunrise.dental.clinic.service.BillingService;
import sunrise.dental.clinic.ui.dialog.InvoicePaymentDialog;

import java.awt.*;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/** Panel used to manage bills and payments. */
public class BillingPanel extends javax.swing.JPanel {
    private final BillingService billingService = new BillingService();
    private List<Bill> displayedBills = new ArrayList<>();
    private JLabel outstandingValue, paidValue, invoiceValue;

    public BillingPanel() {
        initComponents();
        setPreferredSize(sunrise.dental.clinic.ui.theme.UiConstants.PAGE_SIZE);
        createInvoiceButton.addActionListener(e -> openInvoiceDialog(null));
        paymentButton.addActionListener(
                e -> {
                    Bill b = selectedBill();
                    if (b != null) openInvoiceDialog(b);
                });
        clearButton.addActionListener(
                e -> {
                    searchField.setText("");
                    statusComboBox.setSelectedIndex(0);
                    loadBills();
                });
        searchButton.addActionListener(e -> loadBills());
        searchField.addActionListener(e -> loadBills());
        deleteButton.addActionListener(e -> cancelInvoice());
        viewButton.addActionListener(e -> viewInvoice());
        receiptButton.addActionListener(e -> printReceipt());
        historyButton.addActionListener(e -> showPaymentHistory());
        invoicesTable.getSelectionModel().addListSelectionListener(e -> updateActions());
        loadBills();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        headerPanel = new javax.swing.JPanel();
        titleLabel = new javax.swing.JLabel();
        subtitleLabel = new javax.swing.JLabel();
        createInvoiceButton = new javax.swing.JButton();
        summaryPanel = new javax.swing.JPanel();
        outstandingCard = card("LKR 126,500", "Outstanding balance");
        paidCard = card("LKR 84,500", "Collected today");
        invoiceCard = card("18", "Invoices today");
        recordsPanel = new javax.swing.JPanel();
        recordsLabel = new javax.swing.JLabel();
        searchField = new javax.swing.JTextField();
        statusComboBox = new javax.swing.JComboBox<>();
        searchButton = new javax.swing.JButton();
        clearButton = new javax.swing.JButton();
        scrollPane = new javax.swing.JScrollPane();
        invoicesTable = new javax.swing.JTable();
        viewButton = new javax.swing.JButton();
        paymentButton = new javax.swing.JButton();
        receiptButton = new javax.swing.JButton();
        deleteButton = new javax.swing.JButton();
        historyButton = new javax.swing.JButton();
        setBackground(new Color(242, 246, 245));
        setMinimumSize(new Dimension(820, 600));
        headerPanel.setBackground(Color.WHITE);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 27));
        titleLabel.setForeground(new Color(16, 63, 70));
        titleLabel.setText("Billing & Payments");
        subtitleLabel.setForeground(new Color(99, 111, 112));
        subtitleLabel.setText("Create invoices, record payments, and issue receipts");
        primary(createInvoiceButton, "+ Create invoice");
        javax.swing.GroupLayout h = new javax.swing.GroupLayout(headerPanel);
        headerPanel.setLayout(h);
        h.setHorizontalGroup(
                h.createSequentialGroup()
                        .addGap(28)
                        .addGroup(
                                h.createParallelGroup()
                                        .addComponent(titleLabel)
                                        .addComponent(subtitleLabel))
                        .addPreferredGap(
                                javax.swing.LayoutStyle.ComponentPlacement.RELATED,
                                220,
                                Short.MAX_VALUE)
                        .addComponent(createInvoiceButton, 150, 150, 150)
                        .addGap(28));
        h.setVerticalGroup(
                h.createSequentialGroup()
                        .addGap(20)
                        .addGroup(
                                h.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                        .addGroup(
                                                h.createSequentialGroup()
                                                        .addComponent(titleLabel)
                                                        .addGap(6)
                                                        .addComponent(subtitleLabel))
                                        .addComponent(createInvoiceButton, 40, 40, 40))
                        .addGap(20));
        summaryPanel.setOpaque(false);
        javax.swing.GroupLayout sm = new javax.swing.GroupLayout(summaryPanel);
        summaryPanel.setLayout(sm);
        sm.setHorizontalGroup(
                sm.createSequentialGroup()
                        .addComponent(outstandingCard, 0, 240, Short.MAX_VALUE)
                        .addGap(16)
                        .addComponent(paidCard, 0, 240, Short.MAX_VALUE)
                        .addGap(16)
                        .addComponent(invoiceCard, 0, 240, Short.MAX_VALUE));
        sm.setVerticalGroup(
                sm.createParallelGroup()
                        .addComponent(outstandingCard, 100, 100, 100)
                        .addComponent(paidCard, 100, 100, 100)
                        .addComponent(invoiceCard, 100, 100, 100));
        recordsPanel.setBackground(Color.WHITE);
        recordsLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        recordsLabel.setForeground(new Color(16, 63, 70));
        recordsLabel.setText("Invoices and payments");
        searchField.setToolTipText("Search invoice, receipt, appointment, or patient");
        statusComboBox.setModel(
                new javax.swing.DefaultComboBoxModel<>(
                        new String[] {
                            "All statuses", "Unpaid", "Partially paid", "Paid", "Cancelled"
                        }));
        primary(searchButton, "Search");
        secondary(clearButton, "Clear");
        secondary(deleteButton, "Cancel invoice");
        deleteButton.setToolTipText("Void an unpaid invoice while keeping its audit history");
        invoicesTable.setModel(
                new javax.swing.table.DefaultTableModel(
                        new Object[][] {},
                        new String[] {
                            "Invoice", "Patient No.", "Patient", "Total", "Status", "Receipt"
                        }) {
                    public boolean isCellEditable(int r, int c) {
                        return false;
                    }
                });
        invoicesTable.setRowHeight(34);
        scrollPane.setViewportView(invoicesTable);
        secondary(viewButton, "View invoice");
        primary(paymentButton, "Record payment");
        secondary(receiptButton, "Print receipt");
        secondary(historyButton, "Payments");
        javax.swing.GroupLayout r = new javax.swing.GroupLayout(recordsPanel);
        recordsPanel.setLayout(r);
        r.setHorizontalGroup(
                r.createSequentialGroup()
                        .addGap(22)
                        .addGroup(
                                r.createParallelGroup()
                                        .addGroup(
                                                r.createSequentialGroup()
                                                        .addComponent(recordsLabel)
                                                        .addGap(0, 0, Short.MAX_VALUE))
                                        .addGroup(
                                                r.createSequentialGroup()
                                                        .addComponent(
                                                                searchField,
                                                                0,
                                                                300,
                                                                Short.MAX_VALUE)
                                                        .addGap(10)
                                                        .addComponent(statusComboBox, 0, 155, 155)
                                                        .addGap(10)
                                                        .addComponent(clearButton, 80, 80, 80)
                                                        .addGap(10)
                                                        .addComponent(searchButton, 90, 90, 90))
                                        .addComponent(scrollPane)
                                        .addGroup(
                                                javax.swing.GroupLayout.Alignment.TRAILING,
                                                r.createSequentialGroup()
                                                         .addGap(0, 0, Short.MAX_VALUE)
                                                         .addComponent(historyButton, 95, 95, 95)
                                                         .addGap(10)
                                                         .addComponent(deleteButton, 120, 120, 120)
                                                        .addGap(10)
                                                        .addComponent(viewButton, 110, 110, 110)
                                                        .addGap(10)
                                                        .addComponent(receiptButton, 110, 110, 110)
                                                        .addGap(10)
                                                        .addComponent(
                                                                paymentButton, 135, 135, 135)))
                        .addGap(22));
        r.setVerticalGroup(
                r.createSequentialGroup()
                        .addGap(18)
                        .addComponent(recordsLabel)
                        .addGap(14)
                        .addGroup(
                                r.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(searchField, 38, 38, 38)
                                        .addComponent(statusComboBox, 38, 38, 38)
                                        .addComponent(clearButton, 38, 38, 38)
                                        .addComponent(searchButton, 38, 38, 38))
                        .addGap(15)
                        .addComponent(scrollPane, 0, 190, Short.MAX_VALUE)
                        .addGap(14)
                        .addGroup(
                                r.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                         .addComponent(deleteButton, 36, 36, 36)
                                        .addComponent(historyButton, 36, 36, 36)
                                        .addComponent(viewButton, 36, 36, 36)
                                        .addComponent(receiptButton, 36, 36, 36)
                                        .addComponent(paymentButton, 36, 36, 36))
                        .addGap(18));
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
                                                        .addComponent(summaryPanel)
                                                        .addComponent(recordsPanel))
                                        .addGap(26)));
        l.setVerticalGroup(
                l.createSequentialGroup()
                        .addComponent(headerPanel, 94, 94, 94)
                        .addGap(22)
                        .addComponent(summaryPanel, 100, 100, 100)
                        .addGap(20)
                        .addComponent(
                                recordsPanel,
                                0,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                Short.MAX_VALUE)
                        .addGap(26));
    } // </editor-fold>//GEN-END:initComponents

    private javax.swing.JPanel card(String value, String caption) {
        javax.swing.JPanel p = new javax.swing.JPanel();
        p.setBackground(Color.WHITE);
        p.setBorder(
                javax.swing.BorderFactory.createMatteBorder(0, 4, 0, 0, new Color(239, 124, 69)));
        javax.swing.JLabel v = new javax.swing.JLabel(value), c = new javax.swing.JLabel(caption);
        if (caption.startsWith("Outstanding")) outstandingValue = v;
        else if (caption.startsWith("Collected")) paidValue = v;
        else invoiceValue = v;
        v.setFont(new Font("Segoe UI", Font.BOLD, 23));
        v.setForeground(new Color(16, 63, 70));
        c.setForeground(new Color(99, 111, 112));
        javax.swing.GroupLayout g = new javax.swing.GroupLayout(p);
        p.setLayout(g);
        g.setHorizontalGroup(
                g.createSequentialGroup()
                        .addGap(18)
                        .addGroup(g.createParallelGroup().addComponent(v).addComponent(c))
                        .addGap(12));
        g.setVerticalGroup(
                g.createSequentialGroup()
                        .addGap(21)
                        .addComponent(v)
                        .addGap(6)
                        .addComponent(c)
                        .addGap(20));
        return p;
    }

    private void primary(javax.swing.JButton b, String t) {
        b.setBackground(new Color(239, 124, 69));
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setText(t);
        b.setBorderPainted(false);
    }

    private void secondary(javax.swing.JButton b, String t) {
        b.setBackground(Color.WHITE);
        b.setForeground(new Color(16, 63, 70));
        b.setText(t);
    }

    private void loadBills() {
        recordsLabel.setText("Loading invoices...");
        try {
            String status =
                    statusComboBox.getSelectedIndex() == 0
                            ? ""
                            : statusComboBox.getSelectedItem().toString();
            displayedBills = billingService.findBills(searchField.getText(), status);
            DefaultTableModel m = (DefaultTableModel) invoicesTable.getModel();
            m.setRowCount(0);
            for (Bill b : displayedBills)
                m.addRow(
                        new Object[] {
                            b.billNumber(),
                            b.patientNumber(),
                            b.patientName(),
                            "LKR " + b.totalAmount().toPlainString(),
                            display(b.paymentStatus()),
                            b.latestReceipt() == null ? "—" : b.latestReceipt()
                        });
            BillingSummary s = billingService.getSummary();
            outstandingValue.setText(money(s.outstanding()));
            paidValue.setText(money(s.collectedToday()));
            invoiceValue.setText(Long.toString(s.invoiceCountToday()));
            recordsLabel.setText(displayedBills.isEmpty()
                    ? "No invoices found" : displayedBills.size() + " invoice record(s)");
            updateActions();
        } catch (SQLException | IllegalArgumentException e) {
            recordsLabel.setText("Invoices could not be loaded");
            JOptionPane.showMessageDialog(
                    this,
                    "Billing records could not be loaded. " + e.getMessage(),
                    "Billing unavailable",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private Bill selectedBill() {
        int row = invoicesTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Select an invoice first.",
                    "No invoice selected",
                    JOptionPane.WARNING_MESSAGE);
            return null;
        }
        return displayedBills.get(row);
    }

    private void openInvoiceDialog(Bill bill) {
        java.awt.Window owner = javax.swing.SwingUtilities.getWindowAncestor(this);
        InvoicePaymentDialog d = new InvoicePaymentDialog((java.awt.Frame) owner, true, bill);
        d.setVisible(true);
        if (d.isChanged()) loadBills();
    }

    private void cancelInvoice() {
        Bill b = selectedBill();
        if (b == null
                || !sunrise.dental.clinic.ui.util.UiActions.confirm(
                        this,
                        "Cancel invoice?",
                        "Only an unpaid invoice can be cancelled; the record remains in history.",
                        "Cancel invoice")) return;
        try {
            billingService.cancelInvoice(b);
            JOptionPane.showMessageDialog(
                    this,
                    b.billNumber() + " was voided successfully.",
                    "Invoice voided",
                    JOptionPane.INFORMATION_MESSAGE);
            loadBills();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this, e.getMessage(), "Invoice not cancelled", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void viewInvoice() {
        Bill b = selectedBill();
        if (b == null) return;
        JOptionPane.showMessageDialog(
                this,
                "Invoice: "
                        + b.billNumber()
                        + "\nPatient: "
                        + b.patientName()
                        + "\nTotal: LKR "
                        + b.totalAmount()
                        + "\nPaid: LKR "
                        + b.amountPaid()
                        + "\nBalance: LKR "
                        + b.balance()
                        + "\nStatus: "
                        + display(b.paymentStatus()),
                "Invoice details",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void printReceipt() {
        Bill b = selectedBill();
        if (b == null) return;
        if (b.latestReceipt() == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "No completed payment receipt is available.",
                    "Receipt unavailable",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        JTextArea receipt =
                new JTextArea(
                        "Sunrise Dental Clinic\nReceipt: "
                                + b.latestReceipt()
                                + "\nInvoice: "
                                + b.billNumber()
                                + "\nPatient: "
                                + b.patientName()
                                + "\nAmount paid: LKR "
                                + b.amountPaid());
        try {
            receipt.print();
        } catch (java.awt.print.PrinterException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Receipt could not be printed.",
                    "Print error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showPaymentHistory() {
        Bill bill = selectedBill();
        if (bill == null) return;
        try {
            java.util.List<sunrise.dental.clinic.dao.BillingDao.PaymentRow> payments =
                    billingService.getPaymentHistory(bill);
            javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel(
                    new String[] {"Receipt", "Amount", "Method", "Reference", "Paid at"}, 0) {
                @Override public boolean isCellEditable(int row, int column) { return false; }
            };
            for (sunrise.dental.clinic.dao.BillingDao.PaymentRow payment : payments) {
                model.addRow(new Object[] {payment.receiptNumber(), "LKR " + payment.amount(),
                        display(payment.method()),
                        payment.reference() == null ? "—" : payment.reference(),
                        payment.paidAt()});
            }
            JTable table = new JTable(model);
            table.setRowHeight(28);
            javax.swing.JScrollPane pane = new javax.swing.JScrollPane(table);
            pane.setPreferredSize(new java.awt.Dimension(680, 280));
            JOptionPane.showMessageDialog(this,
                    payments.isEmpty() ? "No payments have been recorded for this invoice." : pane,
                    "Payment history - " + bill.billNumber(), JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException | IllegalArgumentException | IllegalStateException exception) {
            JOptionPane.showMessageDialog(this, exception.getMessage(),
                    "Payment history unavailable", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateActions() {
        boolean selected = invoicesTable != null && invoicesTable.getSelectedRow() >= 0;
        if (viewButton != null) {
            viewButton.setEnabled(selected);
            paymentButton.setEnabled(selected);
            receiptButton.setEnabled(selected);
            deleteButton.setEnabled(selected);
            historyButton.setEnabled(selected);
        }
    }

    private String money(BigDecimal value) {
        return "LKR " + value.toPlainString();
    }

    private String display(String status) {
        String t = status.toLowerCase().replace('_', ' ');
        return Character.toUpperCase(t.charAt(0)) + t.substring(1);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton clearButton,
            createInvoiceButton,
            deleteButton,
            historyButton,
            paymentButton,
            receiptButton,
            searchButton,
            viewButton;
    private javax.swing.JPanel headerPanel,
            invoiceCard,
            outstandingCard,
            paidCard,
            recordsPanel,
            summaryPanel;
    private javax.swing.JTable invoicesTable;
    private javax.swing.JLabel recordsLabel, subtitleLabel, titleLabel;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JTextField searchField;
    private javax.swing.JComboBox<String> statusComboBox;
    // End of variables declaration//GEN-END:variables
}
