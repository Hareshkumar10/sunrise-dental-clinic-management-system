package sunrise.dental.clinic.ui.components;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.Icon;

/** Clinic logo icon used by the Swing interface. */
public final class ClinicLogoIcon implements Icon {
    private final int size;

    public ClinicLogoIcon(int size) {
        this.size = size;
    }

    @Override
    public int getIconWidth() {
        return size;
    }

    @Override
    public int getIconHeight() {
        return size;
    }

    @Override
    public void paintIcon(Component component, Graphics graphics, int x, int y) {
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.translate(x, y);
        g.setColor(Color.WHITE);
        g.fillOval(size / 8, size / 8, size * 3 / 4, size * 3 / 4);
        g.setColor(new Color(16, 63, 70));
        g.setStroke(
                new BasicStroke(
                        Math.max(2f, size / 18f), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        int mid = size / 2;
        g.drawArc(size / 3, size / 4, size / 3, size / 2, 190, 160);
        g.drawLine(mid, size / 3, mid, size * 2 / 3);
        g.setColor(new Color(239, 124, 69));
        g.fillOval(mid - size / 12, mid - size / 12, size / 6, size / 6);
        g.dispose();
    }
}
