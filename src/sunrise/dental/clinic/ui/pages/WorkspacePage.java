package sunrise.dental.clinic.ui.pages;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import sunrise.dental.clinic.ui.components.RoundedPanel;
import sunrise.dental.clinic.ui.components.UIFactory;
import sunrise.dental.clinic.ui.theme.SunriseTheme;

public class WorkspacePage extends JPanel implements Page {
    private final String id;
    public WorkspacePage(String id, String title, String description) {
        this.id=id;setLayout(new BorderLayout(0,18));setBorder(BorderFactory.createEmptyBorder(26,30,26,30));
        JPanel head=new JPanel(new BorderLayout());head.setOpaque(false);head.add(UIFactory.pageHeading(title,description),BorderLayout.CENTER);JButton action=UIFactory.primaryButton(primaryAction(id));head.add(action,BorderLayout.EAST);add(head,BorderLayout.NORTH);
        if(id.equals("help")||id.equals("settings")){add(informationPanel(id),BorderLayout.CENTER);return;}
        RoundedPanel content=new RoundedPanel(Color.WHITE,20);content.setLayout(new BorderLayout(0,14));content.setBorder(BorderFactory.createEmptyBorder(18,18,18,18));
        JPanel filters=new JPanel(new FlowLayout(FlowLayout.LEFT,8,0));filters.setOpaque(false);JTextField search=UIFactory.textField("Search records");search.setPreferredSize(new java.awt.Dimension(280,40));filters.add(search);filters.add(new JComboBox<>(new String[]{"All records","Today","This week"}));filters.add(UIFactory.secondaryButton("Search"));content.add(filters,BorderLayout.NORTH);
        String[] cols=columns(id);Object[][] data=sample(id);JTable table=new JTable(new DefaultTableModel(data,cols){@Override public boolean isCellEditable(int r,int c){return false;}});table.setFillsViewportHeight(true);content.add(new JScrollPane(table),BorderLayout.CENTER);add(content,BorderLayout.CENTER);
    }
    private String primaryAction(String key){return switch(key){case "patients"->"+ Register Patient";case "appointments"->"+ New Appointment";case "billing"->"Create Invoice";case "reports"->"Generate Report";case "settings"->"Save Settings";default->"Open Guide";};}
    private String[] columns(String key){return switch(key){case "patients"->new String[]{"Patient No.","Name","Contact","Last Visit","Status"};case "appointments"->new String[]{"Appointment","Date / Time","Patient","Dentist","Treatment","Status"};case "billing"->new String[]{"Invoice","Appointment","Patient","Total (LKR)","Payment","Status"};default->new String[]{"Report","Period","Generated","Owner","Status"};};}
    private Object[][] sample(String key){return switch(key){case "patients"->new Object[][]{{"PAT-00124","Nimal Perera","0771234567","20 Aug 2026","Active"},{"PAT-00125","S. Silva","0712345678","22 Aug 2026","Active"}};case "appointments"->new Object[][]{{"APT-260822-001","22 Aug, 08:30","N. Perera","Dr. Fernando","Consultation","Completed"},{"APT-260822-003","22 Aug, 10:00","M. Fawzan","Dr. Fernando","Cleaning","Scheduled"}};case "billing"->new Object[][]{{"INV-260822-001","APT-260822-001","N. Perera","6,500.00","Cash","Paid"},{"INV-260822-002","APT-260822-002","S. Silva","12,000.00","-","Pending"}};default->new Object[][]{{"Daily appointment schedule","22 Aug 2026","08:10","Administrator","Ready"},{"Revenue summary","August 2026","08:12","Administrator","Ready"}};};}
    private JPanel informationPanel(String key){RoundedPanel p=new RoundedPanel(Color.WHITE,20);p.setLayout(new GridBagLayout());p.setBorder(BorderFactory.createEmptyBorder(28,32,28,32));GridBagConstraints c=new GridBagConstraints();c.gridx=0;c.anchor=GridBagConstraints.WEST;c.fill=GridBagConstraints.HORIZONTAL;c.weightx=1;c.insets=new Insets(8,4,8,4);String[][] items=key.equals("help")?new String[][]{{"1. Sign in securely","Use your approved staff username and password."},{"2. Register or find the patient","Check existing records before creating a new patient."},{"3. Book an available time","Select an active dentist, treatment, date and time."},{"4. Complete and bill the visit","The dentist completes treatment before the cashier creates the invoice."},{"5. Logout safely","Use the profile menu and choose Logout when leaving the workstation."}}:new String[][]{{"Clinic","Sunrise Dental Clinic - Colombo"},{"Business hours","Monday to Saturday, 08:00 - 18:00"},{"Consultation fee","LKR 2,500.00"},{"Display language","English"},{"Session timeout","15 minutes"}};int y=0;for(String[] i:items){c.gridy=y++;p.add(new JLabel("<html><div style='font-size:15px'><b>"+i[0]+"</b></div><div style='color:#64797c;margin-top:4px'>"+i[1]+"</div></html>"),c);}return p;}
    @Override public String id(){return id;} @Override public JComponent view(){return this;}
}
