
package gui.components;

import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.Icon;

public class ImageIcon implements Icon {

    private final int width;
    private final int height;

    public ImageIcon() {
        this(48, 40);
    }

    public ImageIcon(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        // Fond de l'image
        g2.setColor(new Color(225, 237, 250));
        g2.fillRoundRect(x, y, width, height, 6, 6);

        // Cadre
        g2.setColor(new Color(120, 155, 190));
        g2.drawRoundRect(x, y, width - 1, height - 1, 6, 6);

        // Soleil
        g2.setColor(new Color(255, 190, 65));
        g2.fillOval(x + width * 2 / 3, y + 5, 9, 9);

        // Montagnes
        int[] xPoints = {
            x + 5,
            x + width / 2,
            x + width - 5
        };

        int[] yPoints = {
            y + height - 7,
            y + height / 2,
            y + height - 7
        };

        g2.setColor(new Color(80, 145, 110));
        g2.fillPolygon(xPoints, yPoints, 3);

        g2.dispose();
    }

    @Override
    public int getIconWidth() {
        return width;
    }

    @Override
    public int getIconHeight() {
        return height;
    }
}
