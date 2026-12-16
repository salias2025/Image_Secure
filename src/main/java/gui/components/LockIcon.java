
package gui.components;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import java.awt.geom.RoundRectangle2D;

import javax.swing.Icon;

/**
 * Classe représentant le logo ImageSecure sous la forme
 * d'un bouclier coloré contenant un cadenas blanc.
 *
 * @version 1.0
 * @author HAMMOUTENE Saliha, REBAH Katia
 */
public class LockIcon implements Icon {

    /**
     * Couleur supérieure du dégradé du bouclier.
     */
    private static final Color BLEU_HAUT = new Color(112, 40, 60);

    /**
     * Couleur inférieure du dégradé du bouclier.
     */
    private static final Color BLEU_BAS = new Color(132, 45, 67);

    /**
     * Largeur de l'icône.
     */
    private final int width;

    /**
     * Hauteur de l'icône.
     */
    private final int height;

    /**
     * Construit une icône avec des dimensions par défaut de 40 x 48 pixels.
     */
    public LockIcon() {

        this(40, 48);
        }

    /**
     * Construit une icône avec les dimensions spécifiées.
     *
     * @param width largeur de l'icône
     * @param height hauteur de l'icône
     */
    public LockIcon(int width, int height) {

        this.width = width;
        this.height = height;

    }

    /**
     * Dessine le bouclier et le cadenas à la position indiquée.
     * Le dessin utilise un dégradé de couleurs et des formes géométriques.
     *
     * @param c composant sur lequel l'icône est affichée
     * @param g contexte graphique utilisé pour le dessin
     * @param x position horizontale de l'icône
     * @param y position verticale de l'icône
     */
    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
        g2.translate(x, y);

        double w = width;
        double h = height;

        /**
         * Création et dessin du bouclier à l'aide d'un tracé personnalisé.
         */
        Path2D bouclier = new Path2D.Double();
        bouclier.moveTo(w * 0.06, h * 0.08);
        bouclier.quadTo(w * 0.50, h * -0.02, w * 0.94, h * 0.08);
        bouclier.lineTo(w * 0.94, h * 0.50);
        bouclier.curveTo(w * 0.94, h * 0.78, w * 0.72, h * 0.92, w * 0.50, h * 0.99);
        bouclier.curveTo(w * 0.28, h * 0.92, w * 0.06, h * 0.78, w * 0.06, h * 0.50);

        bouclier.closePath();

        g2.setPaint(new GradientPaint(0, 0, BLEU_HAUT, 0, (float) h, BLEU_BAS));
        g2.fill(bouclier);


        /**
         * Définition des dimensions et de la position du corps du cadenas.
         */
        double cx = w / 2;
        double corpsL = w * 0.46;
        double corpsH = h * 0.30;
        double corpsX = cx - corpsL / 2;
        double corpsY = h * 0.42;

        /**
         * Création de l'anse du cadenas à l'aide de deux montants
         * et d'un arrondi supérieur.
         */
        double epaisseur = Math.max(2.0, w * 0.085);
        double gauche = cx - corpsL * 0.30;
        double droite = cx + corpsL * 0.30;
        double rayon = (droite - gauche) / 2;
        double hautArrondi = h * 0.30 + rayon;

        Path2D anse = new Path2D.Double();
        anse.moveTo(gauche, corpsY + 1);
        anse.lineTo(gauche, hautArrondi);
        anse.curveTo(gauche, hautArrondi - rayon * 1.33, droite, hautArrondi - rayon * 1.33, droite, hautArrondi);
        anse.lineTo(droite, corpsY + 1);

        g2.setColor(Color.WHITE);
        g2.setStroke(new BasicStroke((float) epaisseur, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.draw(anse);

        /**
         * Dessin du corps rectangulaire du cadenas avec des coins arrondis.
         */
        g2.fill(new RoundRectangle2D.Double(corpsX, corpsY, corpsL, corpsH, w * 0.10, w * 0.10));
       
        /**
         * Création du trou de serrure composé d'un cercle et d'une tige.
         */
        g2.setColor(BLEU_BAS);
        double r = corpsL * 0.13;
        double cy = corpsY + corpsH * 0.38;
        g2.fill(new Ellipse2D.Double(cx - r, cy - r, 2 * r, 2 * r));
        Path2D tige = new Path2D.Double();
        tige.moveTo(cx - r * 0.55, cy + r * 0.4);
        tige.lineTo(cx + r * 0.55, cy + r * 0.4);
        tige.lineTo(cx + r * 0.85, cy + corpsH * 0.38);
        tige.lineTo(cx - r * 0.85, cy + corpsH * 0.38);
        tige.closePath();
        g2.fill(tige);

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
