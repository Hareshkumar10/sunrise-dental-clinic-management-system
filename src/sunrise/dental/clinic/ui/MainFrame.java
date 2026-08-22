package sunrise.dental.clinic.ui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import sunrise.dental.clinic.ui.components.UIFactory;
import sunrise.dental.clinic.ui.pages.DashboardPage;
import sunrise.dental.clinic.ui.pages.HomePage;
import sunrise.dental.clinic.ui.pages.LoginPage;
import sunrise.dental.clinic.ui.pages.Page;
import sunrise.dental.clinic.ui.pages.SignupPage;
import sunrise.dental.clinic.ui.pages.WorkspacePage;
import sunrise.dental.clinic.ui.theme.SunriseTheme;

public class MainFrame extends JFrame {
    private final CardLayout cards = new CardLayout();
    private final JPanel content = new JPanel(cards);
    private final JPanel sidebar = new JPanel();
    private final Map<String, JButton> navigationButtons = new LinkedHashMap<>();

    public MainFrame() {
        super("Sunrise Dental Clinic Management System");
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setMinimumSize(new Dimension(1180, 720));
        setSize(1360, 820);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        buildSidebar();
        registerPages();
        add(sidebar, BorderLayout.WEST);
        add(content, BorderLayout.CENTER);
        addWindowListener(new WindowAdapter(){@Override public void windowClosing(WindowEvent e){confirmExit();}});
        showPage("home");
    }

    private void registerPages() {
        addPage(new HomePage(this::showPage));
        addPage(new LoginPage(this::showPage));
        addPage(new SignupPage(this::showPage));
        addPage(new DashboardPage(this::showPage));
        addPage(new WorkspacePage("patients","Patients","Register, find and manage patient details."));
        addPage(new WorkspacePage("appointments","Appointments","Plan visits without double bookings."));
        addPage(new WorkspacePage("billing","Billing & Payments","Prepare accurate invoices and receipts."));
        addPage(new WorkspacePage("reports","Reports","Turn clinic activity into useful decisions."));
        addPage(new WorkspacePage("help","Help Centre","Step-by-step guidance for every staff role."));
        addPage(new WorkspacePage("settings","Clinic Settings","Manage safe, role-controlled preferences."));
    }

    private void addPage(Page page) { content.add(page.view(), page.id()); }

    private void buildSidebar() {
        sidebar.setPreferredSize(new Dimension(245, 0));
        sidebar.setBackground(SunriseTheme.TEAL_DARK);
        sidebar.setLayout(new BorderLayout());
        sidebar.setBorder(BorderFactory.createEmptyBorder(24,16,18,16));
        JLabel brand=new JLabel("<html><div style='color:#ffb184;font-size:13px'>SUNRISE</div><div style='color:white;font-size:19px'><b>Dental Clinic</b></div><div style='color:#a9cbce'>Management System</div></html>");
        brand.setBorder(BorderFactory.createEmptyBorder(0,10,24,0));sidebar.add(brand,BorderLayout.NORTH);
        JPanel menu=new JPanel();menu.setOpaque(false);menu.setLayout(new javax.swing.BoxLayout(menu,javax.swing.BoxLayout.Y_AXIS));
        nav(menu,"dashboard","Dashboard");nav(menu,"patients","Patients");nav(menu,"appointments","Appointments");nav(menu,"billing","Billing & Payments");nav(menu,"reports","Reports");nav(menu,"help","Help Centre");nav(menu,"settings","Settings");sidebar.add(menu,BorderLayout.CENTER);
        JPanel profile=new JPanel(new BorderLayout(6,5));profile.setOpaque(false);profile.setBorder(BorderFactory.createMatteBorder(1,0,0,0,new Color(255,255,255,35)));
        JLabel user=new JLabel("<html><div style='color:white;margin-top:12px'><b>Prototype User</b></div><div style='color:#a9cbce'>Administrator preview</div></html>");profile.add(user,BorderLayout.CENTER);
        JPanel actions=new JPanel(new FlowLayout(FlowLayout.LEFT,0,6));actions.setOpaque(false);JButton logout=UIFactory.button("Logout",new Color(255,255,255,25),Color.WHITE);logout.addActionListener(e->showPage("home"));actions.add(logout);profile.add(actions,BorderLayout.SOUTH);sidebar.add(profile,BorderLayout.SOUTH);
    }

    private void nav(JPanel menu,String id,String label){JButton button=new JButton(label);button.setMaximumSize(new Dimension(Integer.MAX_VALUE,46));button.setHorizontalAlignment(JButton.LEFT);button.setFont(new Font("Segoe UI",Font.BOLD,14));button.setForeground(new Color(220,239,239));button.setBackground(SunriseTheme.TEAL_DARK);button.setBorder(BorderFactory.createEmptyBorder(11,14,11,14));button.setFocusPainted(false);button.addActionListener(e->showPage(id));menu.add(button);menu.add(javax.swing.Box.createVerticalStrut(5));navigationButtons.put(id,button);}

    public final void showPage(String id) {
        cards.show(content,id);
        boolean publicPage=id.equals("home")||id.equals("login")||id.equals("signup");
        sidebar.setVisible(!publicPage);
        navigationButtons.forEach((key,button)->button.setBackground(key.equals(id)?SunriseTheme.TEAL:SunriseTheme.TEAL_DARK));
        revalidate();repaint();
    }

    private void confirmExit(){int result=JOptionPane.showConfirmDialog(this,"Close the clinic management system?","Confirm Exit",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);if(result==JOptionPane.YES_OPTION)dispose();}
}
