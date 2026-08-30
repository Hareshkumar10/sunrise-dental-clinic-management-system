package sunrise.dental.clinic.ui.dialog;

import sunrise.dental.clinic.dao.BillingDao.BillableAppointment;
import sunrise.dental.clinic.model.Bill;
import sunrise.dental.clinic.service.BillingService;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.JTextField;

/** Creates an invoice or records a payment against an existing invoice. */
public final class InvoicePaymentDialog extends javax.swing.JDialog {

    private final BillingService service = new BillingService();
    private final Bill bill;
    private boolean changed;

    public InvoicePaymentDialog(java.awt.Frame parent, boolean modal) {
        this(parent, modal, null);
    }

    public InvoicePaymentDialog(java.awt.Frame parent, boolean modal, Bill selectedBill) {
        super(parent, modal);
        bill = selectedBill;
        initComponents();
        configureDialog();
        loadInvoiceOptions();
    }

    public boolean isChanged() {
        return changed;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        headerPanel = new javax.swing.JPanel();
        titleLabel = new javax.swing.JLabel();
        subtitleLabel = new javax.swing.JLabel();
        formTabs = new javax.swing.JTabbedPane();
        invoicePanel = new javax.swing.JPanel();
        appointmentLabel = new javax.swing.JLabel();
        appointmentCombo = new javax.swing.JComboBox<>();
        chargeLabelPanel = new javax.swing.JPanel();
        treatmentLabel = new javax.swing.JLabel();
        consultationLabel = new javax.swing.JLabel();
        chargeFieldPanel = new javax.swing.JPanel();
        treatmentField = new javax.swing.JTextField();
        consultationField = new javax.swing.JTextField();
        discountLabel = new javax.swing.JLabel();
        discountField = new javax.swing.JTextField();
        totalLabel = new javax.swing.JLabel();
        paymentPanel = new javax.swing.JPanel();
        invoiceLabel = new javax.swing.JLabel();
        invoiceField = new javax.swing.JTextField();
        balanceLabel = new javax.swing.JLabel();
        balanceField = new javax.swing.JTextField();
        paymentLabelPanel = new javax.swing.JPanel();
        amountLabel = new javax.swing.JLabel();
        methodLabel = new javax.swing.JLabel();
        paymentFieldPanel = new javax.swing.JPanel();
        amountField = new javax.swing.JTextField();
        methodCombo = new javax.swing.JComboBox<>();
        referenceLabel = new javax.swing.JLabel();
        referenceField = new javax.swing.JTextField();
        footerPanel = new javax.swing.JPanel();
        errorLabel = new javax.swing.JLabel();
        cancelButton = new javax.swing.JButton();
        saveButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Invoice / Payment | Sunrise Dental Clinic");
        setMinimumSize(new Dimension(700, 590));
        setResizable(false);

        headerPanel.setLayout(new java.awt.GridLayout(2, 1, 0, 5));
        titleLabel.setText("Create invoice");
        headerPanel.add(titleLabel);
        subtitleLabel.setText("Review appointment charges before issuing the invoice");
        headerPanel.add(subtitleLabel);
        getContentPane().add(headerPanel, java.awt.BorderLayout.NORTH);

        invoicePanel.setLayout(new java.awt.GridLayout(7, 1, 0, 7));
        appointmentLabel.setText("Appointment *");
        invoicePanel.add(appointmentLabel);
        invoicePanel.add(appointmentCombo);
        chargeLabelPanel.setLayout(new java.awt.GridLayout(1, 2, 12, 0));
        treatmentLabel.setText("Treatment charge (LKR)");
        chargeLabelPanel.add(treatmentLabel);
        consultationLabel.setText("Consultation fee (LKR)");
        chargeLabelPanel.add(consultationLabel);
        invoicePanel.add(chargeLabelPanel);
        chargeFieldPanel.setLayout(new java.awt.GridLayout(1, 2, 12, 0));
        chargeFieldPanel.add(treatmentField);
        chargeFieldPanel.add(consultationField);
        invoicePanel.add(chargeFieldPanel);
        discountLabel.setText("Discount (LKR)");
        invoicePanel.add(discountLabel);
        discountField.setText("0.00");
        invoicePanel.add(discountField);
        totalLabel.setText("Total: LKR 0.00");
        invoicePanel.add(totalLabel);
        formTabs.addTab("Invoice", invoicePanel);

        paymentPanel.setLayout(new java.awt.GridLayout(8, 1, 0, 7));
        invoiceLabel.setText("Invoice");
        paymentPanel.add(invoiceLabel);
        invoiceField.setEditable(false);
        paymentPanel.add(invoiceField);
        balanceLabel.setText("Outstanding balance");
        paymentPanel.add(balanceLabel);
        balanceField.setEditable(false);
        paymentPanel.add(balanceField);
        paymentLabelPanel.setLayout(new java.awt.GridLayout(1, 2, 12, 0));
        amountLabel.setText("Payment amount (LKR) *");
        paymentLabelPanel.add(amountLabel);
        methodLabel.setText("Payment method *");
        paymentLabelPanel.add(methodLabel);
        paymentPanel.add(paymentLabelPanel);
        paymentFieldPanel.setLayout(new java.awt.GridLayout(1, 2, 12, 0));
        paymentFieldPanel.add(amountField);
        methodCombo.setModel(new javax.swing.DefaultComboBoxModel<>(
                new String[] {"Cash", "Card", "Bank transfer", "Other"}));
        paymentFieldPanel.add(methodCombo);
        paymentPanel.add(paymentFieldPanel);
        referenceLabel.setText("Reference / transaction ID");
        paymentPanel.add(referenceLabel);
        paymentPanel.add(referenceField);
        formTabs.addTab("Payment", paymentPanel);
        getContentPane().add(formTabs, java.awt.BorderLayout.CENTER);

        footerPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 10, 12));
        errorLabel.setText(" ");
        footerPanel.add(errorLabel);
        cancelButton.setText("Cancel");
        footerPanel.add(cancelButton);
        saveButton.setText("Save invoice");
        footerPanel.add(saveButton);
        getContentPane().add(footerPanel, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void configureDialog() {
        boolean payment = bill != null;
        setTitle((payment ? "Record payment" : "Create invoice") + " | Sunrise Dental Clinic");
        setSize(700, payment ? 560 : 590);
        setMinimumSize(getSize());

        headerPanel.setBackground(new Color(16, 63, 70));
        headerPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 25, 18, 25));
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        subtitleLabel.setForeground(new Color(214, 230, 228));
        invoicePanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 28, 20, 28));
        paymentPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 28, 20, 28));
        styleLabels();

        errorLabel.setForeground(new Color(178, 50, 50));
        cancelButton.setPreferredSize(new Dimension(100, 38));
        saveButton.setPreferredSize(new Dimension(145, 38));
        saveButton.setBackground(new Color(239, 124, 69));
        saveButton.setForeground(Color.WHITE);
        saveButton.setBorderPainted(false);
        cancelButton.addActionListener(event -> dispose());
        saveButton.addActionListener(event -> saveRecord());
        appointmentCombo.addActionListener(event -> populateCharges());
        for (JTextField field : new JTextField[] {
                treatmentField, consultationField, discountField
        }) {
            field.getDocument().addDocumentListener(new SimpleDocumentListener(this::updateTotal));
        }

        if (payment) {
            titleLabel.setText("Record payment");
            subtitleLabel.setText("Apply a secure payment to the selected invoice");
            saveButton.setText("Record payment");
            formTabs.remove(invoicePanel);
            invoiceField.setText(bill.billNumber() + " — " + bill.patientName());
            balanceField.setText("LKR " + bill.balance().toPlainString());
            amountField.setText(bill.balance().toPlainString());
        } else {
            formTabs.remove(paymentPanel);
        }
        getRootPane().setDefaultButton(saveButton);
        setLocationRelativeTo(getOwner());
    }

    private void styleLabels() {
        for (javax.swing.JLabel label : new javax.swing.JLabel[] {
                appointmentLabel, treatmentLabel, consultationLabel, discountLabel,
                invoiceLabel, balanceLabel, amountLabel, methodLabel, referenceLabel
        }) {
            label.setFont(new Font("Segoe UI", Font.BOLD, 13));
            label.setForeground(new Color(45, 59, 61));
        }
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 19));
        totalLabel.setForeground(new Color(16, 63, 70));
    }

    private void loadInvoiceOptions() {
        if (bill != null) return;
        saveButton.setEnabled(false);
        try {
            List<BillableAppointment> options = service.getUnbilledAppointments();
            for (BillableAppointment option : options) appointmentCombo.addItem(option);
            if (options.isEmpty()) {
                errorLabel.setText("No unbilled appointments are available.");
            } else {
                populateCharges();
                saveButton.setEnabled(true);
            }
        } catch (SQLException exception) {
            errorLabel.setText("Invoice options could not be loaded.");
        }
    }

    private void populateCharges() {
        BillableAppointment appointment =
                (BillableAppointment) appointmentCombo.getSelectedItem();
        if (appointment == null) return;
        treatmentField.setText(appointment.standardFee().toPlainString());
        consultationField.setText(appointment.consultationFee().toPlainString());
        updateTotal();
    }

    private void updateTotal() {
        try {
            BigDecimal total = decimal(treatmentField)
                    .add(decimal(consultationField))
                    .subtract(decimal(discountField));
            totalLabel.setText("Total: LKR " + total.toPlainString());
        } catch (NumberFormatException exception) {
            totalLabel.setText("Total: check the entered amounts");
        }
    }

    private void saveRecord() {
        errorLabel.setText(" ");
        if (bill == null) createInvoice();
        else recordPayment();
    }

    private void createInvoice() {
        try {
            Bill created = service.createInvoice(
                    (BillableAppointment) appointmentCombo.getSelectedItem(),
                    decimal(treatmentField), decimal(consultationField), decimal(discountField));
            changed = true;
            JOptionPane.showMessageDialog(this, created.billNumber() + " was created.",
                    "Invoice created", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (NumberFormatException exception) {
            errorLabel.setText("Enter valid monetary amounts.");
        } catch (SQLException | IllegalArgumentException | IllegalStateException exception) {
            errorLabel.setText(exception.getMessage());
        }
    }

    private void recordPayment() {
        try {
            String receipt = service.recordPayment(bill, decimal(amountField),
                    methodCombo.getSelectedItem().toString(), referenceField.getText());
            changed = true;
            JOptionPane.showMessageDialog(this, "Receipt " + receipt + " was recorded.",
                    "Payment recorded", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (NumberFormatException exception) {
            errorLabel.setText("Enter a valid payment amount.");
        } catch (SQLException | IllegalArgumentException | IllegalStateException exception) {
            errorLabel.setText(exception.getMessage());
        }
    }

    private BigDecimal decimal(JTextField field) {
        return new BigDecimal(field.getText().trim());
    }

    @FunctionalInterface
    private interface ChangeAction {
        void run();
    }

    private static final class SimpleDocumentListener
            implements javax.swing.event.DocumentListener {
        private final ChangeAction action;

        SimpleDocumentListener(ChangeAction changeAction) {
            action = changeAction;
        }

        public void insertUpdate(javax.swing.event.DocumentEvent event) { action.run(); }
        public void removeUpdate(javax.swing.event.DocumentEvent event) { action.run(); }
        public void changedUpdate(javax.swing.event.DocumentEvent event) { action.run(); }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<BillableAppointment> appointmentCombo;
    private javax.swing.JComboBox<String> methodCombo;
    private javax.swing.JButton cancelButton;
    private javax.swing.JButton saveButton;
    private javax.swing.JLabel amountLabel;
    private javax.swing.JLabel appointmentLabel;
    private javax.swing.JLabel balanceLabel;
    private javax.swing.JLabel consultationLabel;
    private javax.swing.JLabel discountLabel;
    private javax.swing.JLabel errorLabel;
    private javax.swing.JLabel invoiceLabel;
    private javax.swing.JLabel methodLabel;
    private javax.swing.JLabel referenceLabel;
    private javax.swing.JLabel subtitleLabel;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JLabel totalLabel;
    private javax.swing.JLabel treatmentLabel;
    private javax.swing.JPanel chargeFieldPanel;
    private javax.swing.JPanel chargeLabelPanel;
    private javax.swing.JPanel footerPanel;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JPanel invoicePanel;
    private javax.swing.JPanel paymentFieldPanel;
    private javax.swing.JPanel paymentLabelPanel;
    private javax.swing.JPanel paymentPanel;
    private javax.swing.JTabbedPane formTabs;
    private javax.swing.JTextField amountField;
    private javax.swing.JTextField balanceField;
    private javax.swing.JTextField consultationField;
    private javax.swing.JTextField discountField;
    private javax.swing.JTextField invoiceField;
    private javax.swing.JTextField referenceField;
    private javax.swing.JTextField treatmentField;
    // End of variables declaration//GEN-END:variables
}
