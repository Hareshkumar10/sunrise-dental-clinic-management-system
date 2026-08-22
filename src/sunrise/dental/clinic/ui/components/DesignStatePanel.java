package sunrise.dental.clinic.ui.components;
import java.awt.*;

/** Reusable empty, loading, error, and no-results state design. */
public class DesignStatePanel extends javax.swing.JPanel {
 public enum State{EMPTY,LOADING,ERROR,NO_RESULTS}
 public DesignStatePanel(){initComponents();showState(State.EMPTY);}
 // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
 private void initComponents(){iconLabel=new javax.swing.JLabel("○");titleLabel=new javax.swing.JLabel();messageLabel=new javax.swing.JLabel();actionButton=new javax.swing.JButton("Try again");setBackground(Color.WHITE);iconLabel.setFont(new Font("Segoe UI",Font.BOLD,42));iconLabel.setForeground(new Color(239,124,69));titleLabel.setFont(new Font("Segoe UI",Font.BOLD,19));titleLabel.setForeground(new Color(16,63,70));messageLabel.setForeground(new Color(99,111,112));actionButton.setBackground(new Color(16,63,70));actionButton.setForeground(Color.WHITE);actionButton.setBorderPainted(false);javax.swing.GroupLayout l=new javax.swing.GroupLayout(this);setLayout(l);l.setHorizontalGroup(l.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(iconLabel).addComponent(titleLabel).addComponent(messageLabel).addComponent(actionButton,120,120,120));l.setVerticalGroup(l.createSequentialGroup().addGap(55).addComponent(iconLabel).addGap(12).addComponent(titleLabel).addGap(8).addComponent(messageLabel).addGap(20).addComponent(actionButton,36,36,36).addGap(55));}
 // </editor-fold>//GEN-END:initComponents
 public final void showState(State state){switch(state){case LOADING:titleLabel.setText("Loading records…");messageLabel.setText("Please wait while the latest information is retrieved.");actionButton.setVisible(false);break;case ERROR:titleLabel.setText("Something went wrong");messageLabel.setText("The information could not be loaded. Check the connection and retry.");actionButton.setText("Try again");actionButton.setVisible(true);break;case NO_RESULTS:titleLabel.setText("No matching results");messageLabel.setText("Try changing the search term or filters.");actionButton.setText("Clear filters");actionButton.setVisible(true);break;default:titleLabel.setText("Nothing here yet");messageLabel.setText("Create the first record to get started.");actionButton.setText("Create record");actionButton.setVisible(true);}}
 // Variables declaration - do not modify//GEN-BEGIN:variables
 private javax.swing.JButton actionButton;private javax.swing.JLabel iconLabel,messageLabel,titleLabel;
 // End of variables declaration//GEN-END:variables
}
