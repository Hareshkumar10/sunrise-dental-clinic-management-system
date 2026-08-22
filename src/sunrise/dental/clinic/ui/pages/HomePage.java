package sunrise.dental.clinic.ui.pages;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.function.Consumer;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import sunrise.dental.clinic.ui.components.RoundedPanel;
import sunrise.dental.clinic.ui.components.UIFactory;
import sunrise.dental.clinic.ui.theme.SunriseTheme;

public class HomePage extends JPanel implements Page {
    public HomePage(Consumer<String> navigate) {
        setLayout(new BorderLayout(24, 24));
        setBorder(BorderFactory.createEmptyBorder(55, 60, 50, 60));

        RoundedPanel hero = new RoundedPanel(SunriseTheme.TEAL_DARK, 28);
        hero.setLayout(new BorderLayout(30, 20));
        hero.setBorder(BorderFactory.createEmptyBorder(45, 48, 45, 48));
        JLabel copy = new JLabel("<html><div style='color:#ffd5bc;font-size:14px'>WELCOME TO SUNRISE</div>"
                + "<div style='color:white;font-size:34px;margin-top:10px'><b>Confident smiles begin<br>with organised care.</b></div>"
                + "<div style='color:#d9eeee;font-size:14px;margin-top:14px'>A calm, secure workspace for appointments,<br>patient care and accurate billing.</div></html>");
        hero.add(copy, BorderLayout.CENTER);
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        actions.setOpaque(false);
        JButton login = UIFactory.primaryButton("Staff Login");
        JButton signup = UIFactory.button("Request Account", new Color(255,255,255,35), Color.WHITE);
        login.addActionListener(e -> navigate.accept("login"));
        signup.addActionListener(e -> navigate.accept("signup"));
        actions.add(login);
        actions.add(signup);
        hero.add(actions, BorderLayout.SOUTH);

        JPanel cards = new JPanel(new GridLayout(1, 3, 18, 0));
        cards.setOpaque(false);
        cards.add(feature("Appointments", "Prevent clashes and keep each clinic day moving smoothly."));
        cards.add(feature("Patient Care", "Find the right history and treatment details without paper files."));
        cards.add(feature("Accurate Billing", "Calculate charges consistently and issue clear receipts."));
        add(hero, BorderLayout.CENTER);
        add(cards, BorderLayout.SOUTH);
    }

    private JPanel feature(String title, String text) {
        RoundedPanel card = new RoundedPanel(Color.WHITE, 20);
        card.setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));
        card.setLayout(new BorderLayout());
        card.add(new JLabel("<html><div style='font-size:16px;color:#19686f'><b>" + title + "</b></div>"
                + "<div style='color:#64797c;margin-top:7px;width:220px'>" + text + "</div></html>"));
        return card;
    }

    @Override public String id() { return "home"; }
    @Override public JComponent view() { return this; }
}
