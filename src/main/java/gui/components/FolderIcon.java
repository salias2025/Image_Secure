
package gui.components;

import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.Icon;

/**
 * Représente une icône de dossier personnalisée.
 * Dessine un dossier avec différentes nuances de jaune
 * et permet de définir ses dimensions.
 *
 * @version 1.0
 * @author HAMMOUTENE Saliha, REBAH Katia
 */
public class FolderIcon implements Icon {

    /**
     * Largeur de l'icône.
     */
    private final int width;

    /**
     * Hauteur de l'icône.
     */
    private final int height;

    /**
     * Construit une icône de dossier avec des dimensions par défaut
     * de 60 pixels de largeur et 50 pixels de hauteur.
     */
    public FolderIcon() {
        this(60, 50);
    }

    /**
     * Construit une icône de dossier avec les dimensions spécifiées.
     *
     * @param width largeur de l'icône
     * @param height hauteur de l'icône
     */
    public FolderIcon(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Dessine l'icône du dossier en utilisant plusieurs formes
     * arrondies et différentes couleurs.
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
         * Dessine l'onglet supérieur du dossier.
         */
        g2.setColor(new Color(255, 190, 65));
        g2.fillRoundRect(x + 3, y + 3, 21, 12, 5, 5);

        /**
         * Dessine le corps principal du dossier.
         */
        g2.setColor(new Color(255, 205, 90));
        g2.fillRoundRect(x + 2, y + 11, 44, 27, 5, 5);

        /**
         * Dessine la partie supérieure du dossier
         * avec une nuance de jaune plus claire.
         */
        g2.setColor(new Color(255, 218, 125));
        g2.fillRoundRect(x + 2, y + 11, 44, 8, 4, 4);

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
