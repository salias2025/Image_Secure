package gui.components;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import model.ImageFile;

// Charge une image du disque et la redimensionne pour l'affichage
public class ImageLoader {

    // Renvoie l'image redimensionnée dans une boîte largeurMax x hauteurMax,
    // ou null si l'image est illisible
    public static javax.swing.ImageIcon charger(ImageFile image, int largeurMax, int hauteurMax) {
        try {
            BufferedImage originale = ImageIO.read(new File(image.getPath().toString()));
            if (originale == null) {
                return null;
            }

            // On garde les proportions
            double ratio = Math.min(
                (double) largeurMax / originale.getWidth(),
                (double) hauteurMax / originale.getHeight()
            );
            if (ratio > 1) {
                ratio = 1; // on n'agrandit pas les petites images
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