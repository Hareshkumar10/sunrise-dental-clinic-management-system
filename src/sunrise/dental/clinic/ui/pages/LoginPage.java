package sunrise.dental.clinic.ui.pages;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.function.Consumer;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import sunrise.dental.clinic.ui.components.RoundedPanel;
import sunrise.dental.clinic.ui.components.UIFactory;
import sunrise.dental.clinic.ui.theme.SunriseTheme;

public class LoginPage extends JPanel implements Page {
    public LoginPage(Consumer<String> navigate) {
        setLayout(new GridBagLayout());
        RoundedPanel card = new RoundedPanel(SunriseTheme.SURFACE, 24);
        card.setLayout(new BorderLayout(0, 18));
        card.setBorder(BorderFactory.createEmptyBorder(34, 42, 34, 42));
        card.add(new JLabel("<html><div style='font-size:25px'><b>Welcome back</b></div>"
                + "<div style='color:#64797c;margin-top:6px'>Sign in with your approved staff account.</div></html>"), BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0; c.fill = GridBagConstraints.HORIZONTAL; c.weightx = 1; c.insets = new Insets(5,0,5,0);
        JTextField username = UIFactory.textField("Enter your username");
        JPasswordField password = UIFactory.passwordField("Enter your password");
        c.gridy=0; form.add(new JLabel("Username"),c); c.gridy=1; form.add(username,c);
        c.gridy=2; form.add(new JLabel("Password"),c); c.gridy=3; form.add(password,c);
        JCheckBox show = new JCheckBox("Show password"); show.setOpaque(false);
        show.addActionListener(e -> password.setEchoChar(show.isSelected() ? (char)0 : '\u2022'));
        c.gridy=4; form.add(show,c);
        JLabel error = new JLabel(" "); error.setForeground(SunriseTheme.DANGER);
        c.gridy=5; form.add(error,c);
        JButton submit = UIFactory.primaryButton("Sign In");
        submit.addActionListener(e -> {
            if (username.getText().trim().isEmpty() || password.getPassword().length == 0) {
                error.setText("Enter both username and password.");
                return;
            }
            JOptionPane.showMessageDialog(this, "UI prototype: authentication will connect in the backend phase.", "Prototype Access", JOptionPane.INFORMATION_MESSAGE);
            navigate.accept("dashboard");
        });
        c.gridy=6; c.insets=new Insets(9,0,5,0); form.add(submit,c);
        card.add(form, BorderLayout.CENTER);
        JPanel links = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0)); links.setOpaque(false);
        JButton home = UIFactory.secondaryButton("Back to Home");
        JButton signup = UIFactory.secondaryButton("Request Account");
        home.addActionListener(e -> navigate.accept("home")); signup.addActionListener(e -> navigate.accept("signup"));
        links.add(home); links.add(signup); card.add(links, BorderLayout.SOUTH);
        add(card);
    }

    @Override public String id() { return "login"; }
    @Override public JComponent view() { return this; }
}
