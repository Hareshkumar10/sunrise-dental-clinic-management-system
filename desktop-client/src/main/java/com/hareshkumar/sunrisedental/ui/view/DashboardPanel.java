package com.hareshkumar.sunrisedental.ui.view;

import com.hareshkumar.sunrisedental.ui.session.SessionContext;
import com.hareshkumar.sunrisedental.ui.theme.UiFactory;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import net.miginfocom.swing.MigLayout;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.data.category.DefaultCategoryDataset;

public final class DashboardPanel extends BasePanel {
    public DashboardPanel(SessionContext session) {
        JPanel heading = new JPanel(new MigLayout("insets 0, fillx", "[grow][]"));
        heading.setOpaque(false);
        heading.add(UiFactory.title("Dashboard"));
        heading.add(UiFactory.subtitle("Signed in as " + (session.displayName() == null ? "authorized user" : session.displayName())), "right");
        add(heading, java.awt.BorderLayout.NORTH);

        JPanel body = new JPanel(new MigLayout("fill, insets 0", "[grow][grow]", "[][grow]"));
        body.setOpaque(false);
        JPanel metrics = new JPanel(new GridLayout(1, 4, 14, 0));
        metrics.setOpaque(false);
        metrics.add(metric("Today's appointments", "12"));
        metrics.add(metric("Patients", "1,248"));
        metrics.add(metric("Revenue (MTD)", "Rs. 245,800"));
        metrics.add(metric("Outstanding", "Rs. 84,300"));
        body.add(metrics, "span 2, growx, wrap");

        DefaultCategoryDataset data = new DefaultCategoryDataset();
        data.addValue(28000, "Revenue", "Mon");
        data.addValue(36000, "Revenue", "Tue");
        data.addValue(31000, "Revenue", "Wed");
        data.addValue(47000, "Revenue", "Thu");
        data.addValue(52000, "Revenue", "Fri");
        ChartPanel chart = new ChartPanel(ChartFactory.createLineChart(
                "Weekly revenue (LKR)", "Day", "Rs.", data));
        body.add(chart, "grow");
        body.add(new AppointmentPanel(), "grow");
        add(body);
    }

    private JPanel metric(String label, String value) {
        JPanel card = UiFactory.card();
        card.setLayout(new MigLayout("wrap 1"));
        card.add(UiFactory.subtitle(label));
        JLabel amount = new JLabel(value);
        amount.setFont(amount.getFont().deriveFont(java.awt.Font.BOLD, 22f));
        amount.setForeground(UiFactory.NAVY);
        card.add(amount);
        return card;
    }
}
