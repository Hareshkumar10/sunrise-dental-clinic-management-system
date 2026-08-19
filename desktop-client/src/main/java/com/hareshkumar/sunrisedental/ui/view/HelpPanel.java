package com.hareshkumar.sunrisedental.ui.view;

import com.hareshkumar.sunrisedental.ui.theme.UiFactory;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

public final class HelpPanel extends BasePanel {
    public HelpPanel() {
        JPanel content = UiFactory.card();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.add(UiFactory.title("Help centre"));
        content.add(UiFactory.subtitle("Step-by-step guidance for authorized clinic staff."));
        content.add(new JLabel("1. Use Appointments to register or search an appointment."));
        content.add(new JLabel("2. Use Patients to register and maintain patient details."));
        content.add(new JLabel("3. Use Billing to calculate charges and print a receipt."));
        content.add(new JLabel("4. Administrators manage accounts through User management."));
        content.add(new JLabel("5. Select Logout before leaving the computer unattended."));
        add(content);
    }
}
