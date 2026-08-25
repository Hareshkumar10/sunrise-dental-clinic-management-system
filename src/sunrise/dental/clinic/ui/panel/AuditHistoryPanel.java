package sunrise.dental.clinic.ui.panel;

import sunrise.dental.clinic.model.AuditLog;
import sunrise.dental.clinic.service.AuditService;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.print.PrinterException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingWorker;
import javax.swing.table.DefaultTableModel;

/** Administrator page for reviewing the application's audit history. */
public final class AuditHistoryPanel extends JPanel {

    private static final DateTimeFormatter DATE_TIME =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final AuditService auditService = AuditService.getInstance();
    private final JTextField fromDateField = new JTextField();
    private final JTextField toDateField = new JTextField();
    private final JTextField usernameField = new JTextField();
    private final JComboBox<String> actionCombo =
            new JComboBox<>(
                    new String[] {
                        "All actions",
                        "LOGIN_SUCCESS",
                        "LOGIN_FAILED",
                        "LOGOUT",
                        "ACCOUNT_REQUEST",
                        "CREATE",
                        "UPDATE",
                        "ARCHIVE",
                        "RESCHEDULE",
                        "STATUS_CHANGE",
                        "CANCEL",
                        "SAVE_DRAFT",
                        "COMPLETE",
                        "AMEND",
                        "PAYMENT",
                        "VOID",
                        "APPROVE",
                        "REJECT",
                        "PASSWORD_RESET"
                    });
    private final JComboBox<String> entityCombo =
            new JComboBox<>(
                    new String[] {
                        "All entities",
                        "USER_ACCOUNT",
                        "USER_SESSION",
                        "ACCOUNT_REQUEST",
                        "PATIENT",
                        "APPOINTMENT",
                        "CLINICAL_RECORD",
                        "INVOICE"
                    });
    private final JTable auditTable = new JTable();
    private final JLabel countLabel = new JLabel("0 entries");
    private final JButton applyButton = new JButton("Apply filters");
    private final JButton clearButton = new JButton("Clear");
    private final JButton detailsButton = new JButton("View details");
    private final JButton printButton = new JButton("Print history");

    private List<AuditLog> displayedEntries = new ArrayList<>();

    public AuditHistoryPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(242, 246, 245));
        setPreferredSize(sunrise.dental.clinic.ui.theme.UiConstants.PAGE_SIZE);
        add(createHeader(), BorderLayout.NORTH);
        add(createContent(), BorderLayout.CENTER);
        configureActions();
        clearFilters();
    }

    public void refresh() {
        loadEntries();
    }

    private JPanel createHeader() {
        JPanel header = new JPanel();
        header.setLayout(new javax.swing.BoxLayout(header, javax.swing.BoxLayout.Y_AXIS));
        header.setBackground(Color.WHITE);
        header.setBorder(BorderFactory.createEmptyBorder(18, 28, 18, 28));

        JLabel title = new JLabel("Audit History");
        title.setFont(new Font("Segoe UI", Font.BOLD, 27));
        title.setForeground(new Color(16, 63, 70));
        title.setAlignmentX(LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("Review security, account and clinic record activity");
        subtitle.setForeground(new Color(99, 111, 112));
        subtitle.setAlignmentX(LEFT_ALIGNMENT);

        header.add(title);
        header.add(javax.swing.Box.createVerticalStrut(5));
        header.add(subtitle);
        return header;
    }

    private JPanel createContent() {
        JPanel content = new JPanel(new BorderLayout(0, 16));
        content.setOpaque(false);
        content.setBorder(BorderFactory.createEmptyBorder(18, 26, 24, 26));
        content.add(createFilters(), BorderLayout.NORTH);
        content.add(createRecords(), BorderLayout.CENTER);
        return content;
    }

    private JPanel createFilters() {
        JPanel filters = new JPanel(new GridBagLayout());
        filters.setBackground(Color.WHITE);
        filters.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 18));

        addField(filters, 0, "From date", fromDateField, 130);
        addField(filters, 1, "To date", toDateField, 130);
        addField(filters, 2, "Username", usernameField, 135);
        addField(filters, 3, "Action", actionCombo, 145);
        addField(filters, 4, "Entity", entityCombo, 145);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        buttons.setOpaque(false);
        styleSecondary(clearButton);
        stylePrimary(applyButton);
        buttons.add(clearButton);
        buttons.add(applyButton);
        GridBagConstraints constraints = constraints(0, 2);
        constraints.gridwidth = 5;
        constraints.weightx = 1;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        filters.add(buttons, constraints);
        return filters;
    }

    private JPanel createRecords() {
        JPanel records = new JPanel(new BorderLayout(0, 12));
        records.setBackground(Color.WHITE);
        records.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));

        JPanel heading = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        heading.setOpaque(false);
        JLabel title = new JLabel("Recorded activity");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(new Color(16, 63, 70));
        countLabel.setForeground(new Color(99, 111, 112));
        heading.add(title);
        heading.add(countLabel);
        records.add(heading, BorderLayout.NORTH);

        auditTable.setModel(
                new DefaultTableModel(
                        new Object[][] {},
                        new String[] {
                            "Date and time", "Username", "Action", "Entity", "Entity ID", "Summary"
                        }) {
                    @Override
                    public boolean isCellEditable(int row, int column) {
                        return false;
                    }
                });
        auditTable.setRowHeight(32);
        auditTable.setSelectionBackground(new Color(214, 230, 228));
        auditTable.setSelectionForeground(new Color(16, 63, 70));
        records.add(new JScrollPane(auditTable), BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actions.setOpaque(false);
        styleSecondary(printButton);
        stylePrimary(detailsButton);
        actions.add(printButton);
        actions.add(detailsButton);
        records.add(actions, BorderLayout.SOUTH);
        return records;
    }

    private void configureActions() {
        applyButton.addActionListener(event -> loadEntries());
        clearButton.addActionListener(event -> clearFilters());
        usernameField.addActionListener(event -> loadEntries());
        detailsButton.addActionListener(event -> showSelectedDetails());
        printButton.addActionListener(event -> printHistory());
        auditTable.getSelectionModel().addListSelectionListener(event -> updateActionState());
        updateActionState();
    }

    private void clearFilters() {
        fromDateField.setText(LocalDate.now().minusDays(30).toString());
        toDateField.setText(LocalDate.now().toString());
        usernameField.setText("");
        actionCombo.setSelectedIndex(0);
        entityCombo.setSelectedIndex(0);
        loadEntries();
    }

    private void loadEntries() {
        LocalDate fromDate;
        LocalDate toDate;
        try {
            fromDate = parseDate(fromDateField, "From date");
            toDate = parseDate(toDateField, "To date");
            if (fromDate.isAfter(toDate)) {
                throw new IllegalArgumentException("From date cannot be after the To date.");
            }
        } catch (DateTimeParseException | IllegalArgumentException exception) {
            JOptionPane.showMessageDialog(
                    this,
                    exception.getMessage(),
                    "Invalid audit filters",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String action = selectedFilter(actionCombo);
        String entity = selectedFilter(entityCombo);
        setLoading(true);

        new SwingWorker<List<AuditLog>, Void>() {
            @Override
            protected List<AuditLog> doInBackground() throws SQLException {
                return auditService.search(
                        fromDate, toDate, usernameField.getText(), action, entity, 500);
            }

            @Override
            protected void done() {
                try {
                    displayedEntries = get();
                    refreshTable();
                } catch (Exception exception) {
                    JOptionPane.showMessageDialog(
                            AuditHistoryPanel.this,
                            "Audit history could not be loaded. Check the database connection.",
                            "Audit history unavailable",
                            JOptionPane.ERROR_MESSAGE);
                } finally {
                    setLoading(false);
                }
            }
        }.execute();
    }

    private void refreshTable() {
        DefaultTableModel model = (DefaultTableModel) auditTable.getModel();
        model.setRowCount(0);
        for (AuditLog entry : displayedEntries) {
            model.addRow(
                    new Object[] {
                        DATE_TIME.format(entry.createdAt()),
                        entry.username() == null ? "System / Anonymous" : entry.username(),
                        entry.actionType(),
                        entry.entityType(),
                        entry.entityId() == null ? "—" : entry.entityId(),
                        entry.summary()
                    });
        }
        countLabel.setText(
                displayedEntries.size() + (displayedEntries.size() == 1 ? " entry" : " entries"));
        updateActionState();
    }

    private void showSelectedDetails() {
        int row = auditTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Select an audit entry first.",
                    "No entry selected",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        AuditLog entry = displayedEntries.get(row);
        String details =
                "Date and time: "
                        + DATE_TIME.format(entry.createdAt())
                        + "\nUsername: "
                        + (entry.username() == null ? "System / Anonymous" : entry.username())
                        + "\nAction: "
                        + entry.actionType()
                        + "\nEntity: "
                        + entry.entityType()
                        + "\nEntity ID: "
                        + (entry.entityId() == null ? "—" : entry.entityId())
                        + "\n\n"
                        + entry.summary();
        JOptionPane.showMessageDialog(
                this, details, "Audit entry details", JOptionPane.INFORMATION_MESSAGE);
    }

    private void printHistory() {
        try {
            auditTable.print(
                    JTable.PrintMode.FIT_WIDTH,
                    new java.text.MessageFormat("Sunrise Dental Clinic - Audit History"),
                    new java.text.MessageFormat("Page {0}"));
        } catch (PrinterException exception) {
            JOptionPane.showMessageDialog(
                    this,
                    "Audit history could not be printed.",
                    "Print error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private LocalDate parseDate(JTextField field, String name) {
        if (field.getText().isBlank()) {
            throw new IllegalArgumentException(name + " is required.");
        }
        try {
            return LocalDate.parse(field.getText().trim());
        } catch (DateTimeParseException exception) {
            throw new IllegalArgumentException(name + " must use YYYY-MM-DD.", exception);
        }
    }

    private String selectedFilter(JComboBox<String> combo) {
        return combo.getSelectedIndex() == 0 ? "" : combo.getSelectedItem().toString();
    }

    private void setLoading(boolean loading) {
        applyButton.setEnabled(!loading);
        clearButton.setEnabled(!loading);
        countLabel.setText(loading ? "Loading..." : countLabel.getText());
    }

    private void updateActionState() {
        detailsButton.setEnabled(auditTable.getSelectedRow() >= 0);
        printButton.setEnabled(auditTable.getRowCount() > 0);
    }

    private void addField(
            JPanel panel, int column, String text, java.awt.Component field, int width) {
        GridBagConstraints labelConstraints = constraints(column, 0);
        panel.add(label(text), labelConstraints);

        GridBagConstraints fieldConstraints = constraints(column, 1);
        fieldConstraints.fill = GridBagConstraints.HORIZONTAL;
        fieldConstraints.weightx = 0.2;
        field.setPreferredSize(new Dimension(width, 36));
        panel.add(field, fieldConstraints);
    }

    private GridBagConstraints constraints(int column, int row) {
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = column;
        constraints.gridy = row;
        constraints.insets = new Insets(4, column == 0 ? 0 : 7, 4, 0);
        constraints.anchor = GridBagConstraints.WEST;
        return constraints;
    }

    private JLabel label(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        label.setForeground(new Color(45, 59, 61));
        return label;
    }

    private void stylePrimary(JButton button) {
        button.setBackground(new Color(239, 124, 69));
        button.setForeground(Color.WHITE);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(115, 36));
    }

    private void styleSecondary(JButton button) {
        button.setBackground(Color.WHITE);
        button.setForeground(new Color(16, 63, 70));
        button.setPreferredSize(new Dimension(110, 36));
    }
}
