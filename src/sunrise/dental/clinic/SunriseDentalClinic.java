/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sunrise.dental.clinic;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import sunrise.dental.clinic.ui.MainFrame;
import sunrise.dental.clinic.ui.theme.SunriseTheme;

/**
 * Application entry point for the Sunrise Dental Clinic Management System.
 */
public class SunriseDentalClinic {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UIManager.put("Button.focusPainted", false);
            UIManager.put("Component.focusWidth", 0);
            SunriseTheme.install();
            new MainFrame().setVisible(true);
        });
    }
    
}
