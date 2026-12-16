
package gui.components;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import model.ImageFile;

/**
 * Classe permettant de charger une image depuis le disque
 * et de la redimensionner pour son affichage.
 *
 * @version 1.0
 * @author HAMMOUTENE Saliha, REBAH Katia
 */
public class ImageLoader {

    /**
     * Charge une image depuis son chemin et la redimensionne
     * dans les dimensions maximales indiquées, tout en conservant
     * ses proportions.
     *
     * @param image image à charger
     * @param largeurMax largeur maximale de l'image
     * @param hauteurMax hauteur maximale de l'image
     * @return une icône contenant l'image redimensionnée,
     *         ou null si l'image est illisible
     */
    public static javax.swing.ImageIcon charger(ImageFile image, int largeurMax, int hauteurMax) {
        try {
            BufferedImage originale = ImageIO.read(new File(image.getPath().toString()));
            if (originale == null) {
                return null;
            }

            /**
             * On conserve les proportions de l'image originale.
             */
            double ratio = Math.min(
                (double) largeurMax / originale.getWidth(),
                (double) hauteurMax / originale.getHeight()
            );
            if (ratio > 1) {
                ratio = 1; 
            }

            int largeur = (int) (originale.getWidth() * ratio);
            int hauteur = (int) (originale.getHeight() * ratio);

            Image reduite = originale.getScaledInstance(largeur, hauteur, Image.SCALE_SMOOTH);
            return new javax.swing.ImageIcon(reduite);

        } catch (IOException e) {
            return null;
        }
    }
}
