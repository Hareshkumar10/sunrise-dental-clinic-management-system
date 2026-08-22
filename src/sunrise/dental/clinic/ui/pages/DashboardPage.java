package sunrise.dental.clinic.ui.pages;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.util.function.Consumer;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import sunrise.dental.clinic.ui.components.RoundedPanel;
import sunrise.dental.clinic.ui.components.UIFactory;
import sunrise.dental.clinic.ui.theme.SunriseTheme;

public class DashboardPage extends JPanel implements Page {
    public DashboardPage(Consumer<String> navigate) {
        setLayout(new BorderLayout(0,20)); setBorder(BorderFactory.createEmptyBorder(26,30,26,30));
        JPanel head=new JPanel(new BorderLayout());head.setOpaque(false);
        head.add(UIFactory.pageHeading("Good morning", "Here is today's clinic overview for Colombo."),BorderLayout.CENTER);
        JButton add=UIFactory.primaryButton("+ New Appointment");add.addActionListener(e->navigate.accept("appointments"));head.add(add,BorderLayout.EAST);add(head,BorderLayout.NORTH);
        JPanel body=new JPanel(new BorderLayout(0,20));body.setOpaque(false);
        JPanel stats=new JPanel(new GridLayout(1,4,14,0));stats.setOpaque(false);
        stats.add(stat("18","Appointments","4 waiting",SunriseTheme.PALE_ORANGE));stats.add(stat("06","Completed","33% today",SunriseTheme.PALE_TEAL));stats.add(stat("03","Dentists","All available",new Color(239,244,252)));stats.add(stat("LKR 84,500","Revenue","Today",new Color(246,240,250)));body.add(stats,BorderLayout.NORTH);
        String[] cols={"Time","Appointment","Patient","Dentist","Treatment","Status"};
        Object[][] rows={{"08:30","APT-260822-001","N. Perera","Dr. Fernando","Consultation","Completed"},{"09:15","APT-260822-002","S. Silva","Dr. Jayasinghe","Filling","Checked in"},{"10:00","APT-260822-003","M. Fawzan","Dr. Fernando","Cleaning","Scheduled"},{"10:45","APT-260822-004","K. Nadarajah","Dr. Perera","Root canal","Scheduled"}};
        JTable table=new JTable(new DefaultTableModel(rows,cols){@Override public boolean isCellEditable(int r,int c){return false;}});table.setFillsViewportHeight(true);
        RoundedPanel schedule=new RoundedPanel(Color.WHITE,20);schedule.setLayout(new BorderLayout(0,12));schedule.setBorder(BorderFactory.createEmptyBorder(18,18,18,18));schedule.add(new JLabel("<html><b style='font-size:15px'>Today's schedule</b><br><span style='color:#64797c'>Sample data for UI preview</span></html>"),BorderLayout.NORTH);schedule.add(new JScrollPane(table),BorderLayout.CENTER);body.add(schedule,BorderLayout.CENTER);add(body,BorderLayout.CENTER);
    }
    private JPanel stat(String value,String title,String note,Color color){RoundedPanel p=new RoundedPanel(color,18);p.setBorder(BorderFactory.createEmptyBorder(16,18,16,18));p.setLayout(new BorderLayout());p.add(new JLabel("<html><div style='font-size:22px'><b>"+value+"</b></div><div style='margin-top:5px'>"+title+"</div><div style='color:#64797c;margin-top:4px'>"+note+"</div></html>"));return p;}
    @Override public String id(){return "dashboard";} @Override public JComponent view(){return this;}
}
