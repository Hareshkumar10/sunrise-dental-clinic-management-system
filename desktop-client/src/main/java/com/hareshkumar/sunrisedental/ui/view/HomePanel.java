package com.hareshkumar.sunrisedental.ui.view;

import com.hareshkumar.sunrisedental.ui.navigation.AppRoute;
import com.hareshkumar.sunrisedental.ui.navigation.NavigationController;
import com.hareshkumar.sunrisedental.ui.theme.UiFactory;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public final class HomePanel extends BasePanel {
    public HomePanel(NavigationController navigation) {
        JPanel card = UiFactory.card();
        card.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.insets = new Insets(10, 20, 10, 20);
        c.fill = GridBagConstraints.HORIZONTAL;
        card.add(UiFactory.title("Sunrise Dental Clinic"), c);
        c.gridy = 1;
        card.add(UiFactory.subtitle("Appointment, patient and billing management"), c);
        c.gridy = 2;
        JLabel location = new JLabel("Colombo, Sri Lanka");
        location.setHorizontalAlignment(JLabel.CENTER);
        card.add(location, c);
        c.gridy = 3;
        JButton login = UiFactory.primaryButton("Login securely");
        login.addActionListener(event -> navigation.show(AppRoute.LOGIN));
        card.add(login, c);
        add(card);
    }
}
