
package gui.components;

import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.Icon;

public class FolderIcon implements Icon {

    private final int width;
    private final int height;

    public FolderIcon() {
        this(48, 40);
    }

    public FolderIcon(int width, int height) {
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

        // Onglet du dossier
        g2.setColor(new Color(255, 190, 65));
        g2.fillRoundRect(x + 3, y + 3, 21, 12, 5, 5);

        // Corps du dossier
        g2.setColor(new Color(255, 205, 90));
        g2.fillRoundRect(x + 2, y + 11, 44, 27, 5, 5);

        // Partie supérieure
        g2.setColor(new Color(255, 218, 125));
        g2.fillRoundRect(x + 2, y + 11, 44, 8, 4, 4);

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
