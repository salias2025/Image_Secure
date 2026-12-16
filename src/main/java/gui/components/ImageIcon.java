
package gui.components;

import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.Icon;

/**
 * Représente une icône d'image personnalisée.
 * Dessine une illustration composée d'un fond, d'un cadre,
 * d'un soleil et de montagnes.
 * Permet également de définir les dimensions de l'icône.
 *
 * @version 1.0
 * @author HAMMOUTENE Saliha, REBAH Katia
 */
public class ImageIcon implements Icon {

    /**
     * Largeur de l'icône.
     */
    private final int width;

    /**
     * Hauteur de l'icône.
     */
    private final int height;

    /**
     * Construit une icône d'image avec des dimensions par défaut
     * de 48 pixels de largeur et 40 pixels de hauteur.
     */
    public ImageIcon() {
        this(48, 40);
    }

    /**
     * Construit une icône d'image avec les dimensions spécifiées.
     *
     * @param width largeur de l'icône
     * @param height hauteur de l'icône
     */
    public ImageIcon(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Dessine l'icône en utilisant des formes géométriques
     * et différentes couleurs.
     *
     * @param c composant sur lequel l'icône est dessinée
     * @param g contexte graphique utilisé pour le dessin
     * @param x position horizontale de l'icône
     * @param y position verticale de l'icône
     */
    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        /**
         * Dessine le fond de l'image avec une couleur bleu clair.
         */
        g2.setColor(new Color(225, 237, 250));
        g2.fillRoundRect(x, y, width, height, 6, 6);

        /**
         * Dessine le cadre qui délimite l'icône.
         */
        g2.setColor(new Color(120, 155, 190));
        g2.drawRoundRect(x, y, width - 1, height - 1, 6, 6);

        /**
         * Dessine le soleil dans la partie supérieure de l'image.
         */
        g2.setColor(new Color(255, 190, 65));
        g2.fillOval(x + width * 2 / 3, y + 5, 9, 9);

        /**
         * Définit les coordonnées des points qui forment les montagnes.
         */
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

        /**
         * Dessine les montagnes en utilisant un polygone vert.
         */
        g2.setColor(new Color(80, 145, 110));
        g2.fillPolygon(xPoints, yPoints, 3);

        g2.dispose();
    }

    /**
     * Retourne la largeur de l'icône.
     *
     * @return largeur de l'icône en pixels
     */
    @Override
    public int getIconWidth() {
        return width;
    }

    /**
     * Retourne la hauteur de l'icône.
     *
     * @return hauteur de l'icône en pixels
     */
    @Override
    public int getIconHeight() {
        return height;
    }
}
