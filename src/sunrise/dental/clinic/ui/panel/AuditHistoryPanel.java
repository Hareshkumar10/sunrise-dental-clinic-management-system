package sunrise.dental.clinic.ui.panel;

import sunrise.dental.clinic.model.AuditLog;
import sunrise.dental.clinic.service.AuditService;
import sunrise.dental.clinic.ui.components.DatePickerField;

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

    private List<AuditLog> displayedEntries = new ArrayList<>();

    public AuditHistoryPanel() {
        initComponents();
        configurePanel();
        configureActions();
        clearFilters();
    }

    public void refresh() {
        loadEntries();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        headerPanel=new JPanel(); titleLabel=new JLabel(); subtitleLabel=new JLabel(); contentPanel=new JPanel();
        filtersPanel=new JPanel(); fromLabel=new JLabel(); toLabel=new JLabel(); usernameLabel=new JLabel(); actionLabel=new JLabel(); entityLabel=new JLabel();
        fromDateField=new DatePickerField(); toDateField=new DatePickerField(); usernameField=new JTextField(); actionCombo=new JComboBox<>(); entityCombo=new JComboBox<>();
        filterButtonsPanel=new JPanel(); clearButton=new JButton(); applyButton=new JButton(); recordsPanel=new JPanel(); headingPanel=new JPanel();
        recordsLabel=new JLabel(); countLabel=new JLabel(); tableScrollPane=new JScrollPane(); auditTable=new JTable(); actionsPanel=new JPanel(); printButton=new JButton(); detailsButton=new JButton();
        setMinimumSize(new Dimension(820,600)); setLayout(new BorderLayout()); headerPanel.setLayout(new java.awt.GridLayout(2,1,0,5));
        titleLabel.setText("Audit History"); headerPanel.add(titleLabel); subtitleLabel.setText("Review security, account and clinic record activity"); headerPanel.add(subtitleLabel); add(headerPanel,BorderLayout.NORTH);
        contentPanel.setLayout(new BorderLayout(0,16)); filtersPanel.setLayout(new java.awt.GridLayout(2,5,8,6));
        fromLabel.setText("From date"); filtersPanel.add(fromLabel); toLabel.setText("To date"); filtersPanel.add(toLabel); usernameLabel.setText("Username"); filtersPanel.add(usernameLabel);
        actionLabel.setText("Action"); filtersPanel.add(actionLabel); entityLabel.setText("Entity"); filtersPanel.add(entityLabel); filtersPanel.add(fromDateField); filtersPanel.add(toDateField); filtersPanel.add(usernameField);
        actionCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"All actions","LOGIN_SUCCESS","LOGIN_FAILED","LOGOUT","ACCOUNT_REQUEST","CREATE","UPDATE","ARCHIVE","RESCHEDULE","STATUS_CHANGE","CANCEL","SAVE_DRAFT","COMPLETE","AMEND","PAYMENT","VOID","APPROVE","REJECT","PASSWORD_RESET"})); filtersPanel.add(actionCombo);
        entityCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"All entities","USER_ACCOUNT","USER_SESSION","ACCOUNT_REQUEST","PATIENT","APPOINTMENT","CLINICAL_RECORD","INVOICE"})); filtersPanel.add(entityCombo);
        filterButtonsPanel.setLayout(new FlowLayout(FlowLayout.RIGHT,8,4)); clearButton.setText("Clear"); filterButtonsPanel.add(clearButton); applyButton.setText("Apply filters"); filterButtonsPanel.add(applyButton);
        JPanel filterHolder=new JPanel(new BorderLayout()); filterHolder.add(filtersPanel,BorderLayout.CENTER); filterHolder.add(filterButtonsPanel,BorderLayout.SOUTH); contentPanel.add(filterHolder,BorderLayout.NORTH);
        recordsPanel.setLayout(new BorderLayout(0,12)); headingPanel.setLayout(new FlowLayout(FlowLayout.LEFT,10,0)); recordsLabel.setText("Recorded activity"); headingPanel.add(recordsLabel); countLabel.setText("0 entries"); headingPanel.add(countLabel); recordsPanel.add(headingPanel,BorderLayout.NORTH);
        auditTable.setModel(new DefaultTableModel(new Object[][]{},new String[]{"Date and time","Username","Action","Entity","Entity ID","Summary"}){public boolean isCellEditable(int r,int c){return false;}}); tableScrollPane.setViewportView(auditTable); recordsPanel.add(tableScrollPane,BorderLayout.CENTER);
        actionsPanel.setLayout(new FlowLayout(FlowLayout.RIGHT,10,0)); printButton.setText("Print history"); actionsPanel.add(printButton); detailsButton.setText("View details"); actionsPanel.add(detailsButton); recordsPanel.add(actionsPanel,BorderLayout.SOUTH);
        contentPanel.add(recordsPanel,BorderLayout.CENTER); add(contentPanel,BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void configurePanel() {
        setBackground(new Color(242,246,245)); setPreferredSize(sunrise.dental.clinic.ui.theme.UiConstants.PAGE_SIZE);
        headerPanel.setBackground(Color.WHITE); headerPanel.setBorder(BorderFactory.createEmptyBorder(18,28,18,28)); titleLabel.setFont(new Font("Segoe UI",Font.BOLD,27)); titleLabel.setForeground(new Color(16,63,70)); subtitleLabel.setForeground(new Color(99,111,112));
        contentPanel.setOpaque(false); contentPanel.setBorder(BorderFactory.createEmptyBorder(18,26,24,26)); filtersPanel.setBackground(Color.WHITE); recordsPanel.setBackground(Color.WHITE); recordsPanel.setBorder(BorderFactory.createEmptyBorder(16,18,16,18));
        recordsLabel.setFont(new Font("Segoe UI",Font.BOLD,18)); recordsLabel.setForeground(new Color(16,63,70)); countLabel.setForeground(new Color(99,111,112)); auditTable.setRowHeight(32); auditTable.setSelectionBackground(new Color(214,230,228));
        for(JLabel l:new JLabel[]{fromLabel,toLabel,usernameLabel,actionLabel,entityLabel}){l.setFont(new Font("Segoe UI",Font.BOLD,12));l.setForeground(new Color(45,59,61));}
        styleSecondary(clearButton); stylePrimary(applyButton); styleSecondary(printButton); stylePrimary(detailsButton);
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
        fromDateField.setDate(LocalDate.now().minusDays(30));
        toDateField.setDate(LocalDate.now());
        usernameField.setText("");
        actionCombo.setSelectedIndex(0);
        entityCombo.setSelectedIndex(0);
        loadEntries();
    }

    private void loadEntries() {
        LocalDate fromDate;
        LocalDate toDate;
        try {
            fromDate = requiredDate(fromDateField, "From date");
            toDate = requiredDate(toDateField, "To date");
            if (fromDate.isAfter(toDate)) {
                throw new IllegalArgumentException("From date cannot be after the To date.");
            }
        } catch (IllegalArgumentException exception) {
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
        countLabel.setText(displayedEntries.isEmpty() ? "No audit entries found"
                : displayedEntries.size()
                        + (displayedEntries.size() == 1 ? " entry" : " entries"));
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

    private LocalDate requiredDate(DatePickerField field, String name) {
        if (field.getDate() == null) {
            throw new IllegalArgumentException(name + " is required.");
        }
        return field.getDate();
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

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private JButton applyButton, clearButton, detailsButton, printButton;
    private JComboBox<String> actionCombo, entityCombo;
    private DatePickerField fromDateField, toDateField;
    private JLabel actionLabel, countLabel, entityLabel, fromLabel, recordsLabel,
            subtitleLabel, titleLabel, toLabel, usernameLabel;
    private JPanel actionsPanel, contentPanel, filterButtonsPanel, filtersPanel,
            headerPanel, headingPanel, recordsPanel;
    private JScrollPane tableScrollPane;
    private JTable auditTable;
    private JTextField usernameField;
    // End of variables declaration//GEN-END:variables
}
