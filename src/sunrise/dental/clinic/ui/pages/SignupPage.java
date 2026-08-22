package sunrise.dental.clinic.ui.pages;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.Arrays;
import java.util.function.Consumer;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import sunrise.dental.clinic.ui.components.RoundedPanel;
import sunrise.dental.clinic.ui.components.UIFactory;
import sunrise.dental.clinic.ui.theme.SunriseTheme;

public class SignupPage extends JPanel implements Page {
    public SignupPage(Consumer<String> navigate) {
        setLayout(new GridBagLayout());
        RoundedPanel card = new RoundedPanel(SunriseTheme.SURFACE, 24);
        card.setLayout(new GridBagLayout());
        card.setBorder(BorderFactory.createEmptyBorder(28, 40, 28, 40));
        GridBagConstraints c = new GridBagConstraints();
        c.gridx=0; c.gridwidth=2; c.fill=GridBagConstraints.HORIZONTAL; c.weightx=1; c.insets=new Insets(5,7,5,7);
        c.gridy=0; card.add(new JLabel("<html><div style='font-size:24px'><b>Request a staff account</b></div>"
                + "<div style='color:#64797c;margin-top:5px'>An administrator must approve every request.</div></html>"),c);
        JTextField name=UIFactory.textField("Full name"); JTextField user=UIFactory.textField("Username");
        JTextField contact=UIFactory.textField("07XXXXXXXX"); JPasswordField pass=UIFactory.passwordField("Minimum 8 characters");
        JPasswordField confirm=UIFactory.passwordField("Repeat password"); JComboBox<String> role=new JComboBox<>(new String[]{"Receptionist","Dentist","Cashier"});
        addPair(card,c,1,"Full name",name,"Requested role",role);
        addPair(card,c,3,"Username",user,"Contact number",contact);
        addPair(card,c,5,"Password",pass,"Confirm password",confirm);
        JLabel error=new JLabel(" "); error.setForeground(SunriseTheme.DANGER); c.gridx=0;c.gridy=7;c.gridwidth=2;card.add(error,c);
        JPanel buttons=new JPanel(); buttons.setOpaque(false);
        JButton back=UIFactory.secondaryButton("Back to Login"); JButton submit=UIFactory.primaryButton("Submit Request");
        back.addActionListener(e->navigate.accept("login"));
        submit.addActionListener(e->{
            String phone=contact.getText().trim();
            if(name.getText().trim().isEmpty()||user.getText().trim().isEmpty()){error.setText("Complete all required identity fields.");return;}
            if(!phone.matches("07\\d{8}")){error.setText("Use a valid Sri Lankan mobile number: 07XXXXXXXX.");return;}
            if(pass.getPassword().length<8){error.setText("Password must contain at least 8 characters.");return;}
            if(!Arrays.equals(pass.getPassword(),confirm.getPassword())){error.setText("Passwords do not match.");return;}
            error.setForeground(SunriseTheme.SUCCESS); error.setText("Request is valid and ready for backend submission.");
        });
        buttons.add(back);buttons.add(submit);c.gridy=8;card.add(buttons,c);add(card);
    }

    private void addPair(JPanel p, GridBagConstraints c, int row, String l1, JComponent f1, String l2, JComponent f2){
        c.gridwidth=1;c.weightx=.5;c.gridx=0;c.gridy=row;p.add(new JLabel(l1),c);c.gridx=1;p.add(new JLabel(l2),c);
        c.gridy=row+1;c.gridx=0;p.add(f1,c);c.gridx=1;p.add(f2,c);
    }
    @Override public String id(){return "signup";} @Override public JComponent view(){return this;}
}
