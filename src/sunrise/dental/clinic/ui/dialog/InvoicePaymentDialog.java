package sunrise.dental.clinic.ui.dialog;

import sunrise.dental.clinic.dao.BillingDao.BillableAppointment;
import sunrise.dental.clinic.model.Bill;
import sunrise.dental.clinic.service.BillingService;

import java.awt.*;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import javax.swing.*;

/** Creates an invoice or records a payment against an existing invoice. */
public final class InvoicePaymentDialog extends JDialog {

    private final BillingService service = new BillingService();
    private final Bill bill;
    private final JComboBox<BillableAppointment> appointmentCombo = new JComboBox<>();
    private final JTextField treatmentField = new JTextField();
    private final JTextField consultationField = new JTextField();
    private final JTextField discountField = new JTextField("0.00");
    private final JTextField amountField = new JTextField();
    private final JComboBox<String> methodCombo =
            new JComboBox<>(new String[] {"Cash", "Card", "Bank transfer", "Other"});
    private final JTextField referenceField = new JTextField();
    private final JLabel totalLabel = new JLabel();
    private final JLabel errorLabel = new JLabel(" ");
    private boolean changed;

    public InvoicePaymentDialog(Frame parent, boolean modal) {
        this(parent, modal, null);
    }

    public InvoicePaymentDialog(Frame parent, boolean modal, Bill bill) {
        super(parent, modal);
        this.bill = bill;
        build();
        load();
    }

    public boolean isChanged() {
        return changed;
    }

    private void build() {
        boolean payment = bill != null;
        setTitle((payment ? "Record payment" : "Create invoice") + " | Sunrise Dental Clinic");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(700, payment ? 560 : 590);
        setMinimumSize(getSize());
        setLayout(new BorderLayout());
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(new Color(16, 63, 70));
        header.setBorder(BorderFactory.createEmptyBorder(18, 25, 18, 25));
        JLabel title = new JLabel(payment ? "Record payment" : "Create invoice");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(LEFT_ALIGNMENT);
        JLabel subtitle =
                new JLabel(
                        payment
                                ? "Apply a secure payment to the selected invoice"
                                : "Review appointment charges before issuing the invoice");
        subtitle.setForeground(new Color(214, 230, 228));
        subtitle.setAlignmentX(LEFT_ALIGNMENT);
        header.add(title);
        header.add(Box.createVerticalStrut(5));
        header.add(subtitle);
        add(header, BorderLayout.NORTH);
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createEmptyBorder(20, 28, 15, 28));
        if (payment) buildPaymentForm(form);
        else buildInvoiceForm(form);
        add(form, BorderLayout.CENTER);
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 12));
        footer.setBackground(Color.WHITE);
        errorLabel.setForeground(new Color(178, 50, 50));
        footer.add(errorLabel);
        JButton cancel = new JButton("Cancel");
        cancel.setPreferredSize(new Dimension(100, 38));
        cancel.addActionListener(e -> dispose());
        footer.add(cancel);
        JButton save = new JButton(payment ? "Record payment" : "Save invoice");
        save.setPreferredSize(new Dimension(145, 38));
        save.setBackground(new Color(239, 124, 69));
        save.setForeground(Color.WHITE);
        save.setBorderPainted(false);
        save.addActionListener(
                e -> {
                    if (payment) recordPayment();
                    else createInvoice();
                });
        footer.add(save);
        add(footer, BorderLayout.SOUTH);
        getRootPane().setDefaultButton(save);
        setLocationRelativeTo(getOwner());
    }

    private void buildInvoiceForm(JPanel p) {
        addWide(p, 0, "Appointment *", appointmentCombo);
        addPair(
                p,
                2,
                "Treatment charge (LKR)",
                treatmentField,
                "Consultation fee (LKR)",
                consultationField);
        addWide(p, 4, "Discount (LKR)", discountField);
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 19));
        totalLabel.setForeground(new Color(16, 63, 70));
        GridBagConstraints g = gc(0, 6);
        g.gridwidth = 2;
        p.add(totalLabel, g);
        appointmentCombo.addActionListener(e -> populateCharges());
        for (JTextField f : new JTextField[] {treatmentField, consultationField, discountField})
            f.getDocument().addDocumentListener(new SimpleDocumentListener(this::updateTotal));
    }

    private void buildPaymentForm(JPanel p) {
        JTextField invoice = new JTextField(bill.billNumber() + " — " + bill.patientName());
        invoice.setEditable(false);
        addWide(p, 0, "Invoice", invoice);
        JTextField balance = new JTextField("LKR " + bill.balance().toPlainString());
        balance.setEditable(false);
        addWide(p, 2, "Outstanding balance", balance);
        addPair(p, 4, "Payment amount (LKR) *", amountField, "Payment method *", methodCombo);
        addWide(p, 6, "Reference / transaction ID", referenceField);
        amountField.setText(bill.balance().toPlainString());
    }

    private void load() {
        if (bill != null) return;
        try {
            List<BillableAppointment> options = service.getUnbilledAppointments();
            for (BillableAppointment option : options) appointmentCombo.addItem(option);
            if (options.isEmpty()) errorLabel.setText("No unbilled appointments are available.");
            else populateCharges();
        } catch (SQLException e) {
            errorLabel.setText("Invoice options could not be loaded.");
        }
    }

    private void populateCharges() {
        BillableAppointment a = (BillableAppointment) appointmentCombo.getSelectedItem();
        if (a == null) return;
        treatmentField.setText(a.standardFee().toPlainString());
        consultationField.setText(a.consultationFee().toPlainString());
        updateTotal();
    }

    private void updateTotal() {
        try {
            BigDecimal total =
                    decimal(treatmentField)
                            .add(decimal(consultationField))
                            .subtract(decimal(discountField));
            totalLabel.setText("Total: LKR " + total.toPlainString());
        } catch (NumberFormatException e) {
            totalLabel.setText("Total: check the entered amounts");
        }
    }

    private void createInvoice() {
        try {
            Bill created =
                    service.createInvoice(
                            (BillableAppointment) appointmentCombo.getSelectedItem(),
                            decimal(treatmentField),
                            decimal(consultationField),
                            decimal(discountField));
            changed = true;
            JOptionPane.showMessageDialog(
                    this,
                    created.billNumber() + " was created.",
                    "Invoice created",
                    JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (NumberFormatException e) {
            errorLabel.setText("Enter valid monetary amounts.");
        } catch (SQLException | IllegalArgumentException | IllegalStateException e) {
            errorLabel.setText(e.getMessage());
        }
    }

    private void recordPayment() {
        try {
            String receipt =
                    service.recordPayment(
                            bill,
                            decimal(amountField),
                            methodCombo.getSelectedItem().toString(),
                            referenceField.getText());
            changed = true;
            JOptionPane.showMessageDialog(
                    this,
                    "Receipt " + receipt + " was recorded.",
                    "Payment recorded",
                    JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (NumberFormatException e) {
            errorLabel.setText("Enter a valid payment amount.");
        } catch (SQLException | IllegalArgumentException | IllegalStateException e) {
            errorLabel.setText(e.getMessage());
        }
    }

    private BigDecimal decimal(JTextField f) {
        return new BigDecimal(f.getText().trim());
    }

    private void addPair(JPanel p, int row, String l, Component lf, String r, Component rf) {
        addCell(p, label(l), 0, row);
        addCell(p, label(r), 1, row);
        addCell(p, lf, 0, row + 1);
        addCell(p, rf, 1, row + 1);
    }

    private void addWide(JPanel p, int row, String text, Component field) {
        GridBagConstraints l = gc(0, row);
        l.gridwidth = 2;
        p.add(label(text), l);
        GridBagConstraints f = gc(0, row + 1);
        f.gridwidth = 2;
        f.weightx = 1;
        f.fill = GridBagConstraints.HORIZONTAL;
        p.add(field, f);
    }

    private void addCell(JPanel p, Component c, int x, int y) {
        GridBagConstraints g = gc(x, y);
        g.weightx = .5;
        g.fill = GridBagConstraints.HORIZONTAL;
        p.add(c, g);
    }

    private GridBagConstraints gc(int x, int y) {
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = x;
        g.gridy = y;
        g.insets = new Insets(5, x == 0 ? 0 : 9, 5, x == 0 ? 9 : 0);
        g.anchor = GridBagConstraints.WEST;
        return g;
    }

    private JLabel label(String t) {
        JLabel l = new JLabel(t);
        l.setFont(new Font("Segoe UI", Font.BOLD, 13));
        l.setForeground(new Color(45, 59, 61));
        return l;
    }

    @FunctionalInterface
    private interface ChangeAction {
        void run();
    }

    private static final class SimpleDocumentListener
            implements javax.swing.event.DocumentListener {
        private final ChangeAction action;

        SimpleDocumentListener(ChangeAction a) {
            action = a;
        }

        public void insertUpdate(javax.swing.event.DocumentEvent e) {
            action.run();
        }

        public void removeUpdate(javax.swing.event.DocumentEvent e) {
            action.run();
        }

        public void changedUpdate(javax.swing.event.DocumentEvent e) {
            action.run();
        }
    }
}
