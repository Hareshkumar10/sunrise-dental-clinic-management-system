package sunrise.dental.clinic.application;

import sunrise.dental.clinic.ui.frame.HomeFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/** Application entry point for the Sunrise Dental Clinic Management System. */
public class SunriseDentalClinic {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(SunriseDentalClinic.class.getName())
                    .log(
                            java.util.logging.Level.WARNING,
                            "Unable to apply Nimbus look and feel",
                            ex);
        }

        SwingUtilities.invokeLater(() -> new HomeFrame().setVisible(true));
    }
}
