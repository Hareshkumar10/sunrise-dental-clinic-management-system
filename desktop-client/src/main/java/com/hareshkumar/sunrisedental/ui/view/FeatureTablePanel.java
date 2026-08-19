package com.hareshkumar.sunrisedental.ui.view;

import com.hareshkumar.sunrisedental.ui.theme.UiFactory;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

abstract class FeatureTablePanel extends BasePanel {
    protected FeatureTablePanel(String title, String description, String action,
            String[] columns, Object[][] rows) {
        JPanel heading = new JPanel(new BorderLayout(12, 12));
        heading.setOpaque(false);
        JPanel labels = new JPanel(new BorderLayout());
        labels.setOpaque(false);
        labels.add(UiFactory.title(title), BorderLayout.NORTH);
        labels.add(UiFactory.subtitle(description), BorderLayout.SOUTH);
        heading.add(labels, BorderLayout.WEST);
        JButton addButton = UiFactory.primaryButton(action);
        heading.add(addButton, BorderLayout.EAST);

        JPanel content = UiFactory.card();
        content.setLayout(new BorderLayout(12, 12));
        JPanel filters = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        filters.setOpaque(false);
        filters.add(new JLabel("Search"));
        JTextField search = new JTextField(28);
        filters.add(search);
        content.add(filters, BorderLayout.NORTH);
        JTable table = new JTable(new DefaultTableModel(rows, columns));
        table.setRowHeight(34);
        table.setFillsViewportHeight(true);
        table.setAutoCreateRowSorter(true);
        content.add(new JScrollPane(table), BorderLayout.CENTER);
        add(heading, BorderLayout.NORTH);
        add(content, BorderLayout.CENTER);
    }
}
