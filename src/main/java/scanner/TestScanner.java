
package scanner;


import model.ImageFile;
import java.nio.file.Path;
import java.util.ArrayList;

/**
 * Classe de test permettant de vérifier le fonctionnement du scanner
 * en parcourant un dossier et en affichant les images trouvées
 * ainsi que leurs informations.
 *
 * @version 1.0
 * @author HAMMOUTENE Saliha, REBAH Katia
 */
public class TestScanner {

    /**
     * Point d'entrée du programme de test.
     * Crée un scanner, parcourt le dossier indiqué et affiche
     * le nombre d'images trouvées ainsi que leurs informations.
     *
     * @param args arguments passés au programme
     */
    public static void main(String[] args) {

        /**
         * Crée un objet ImageScanner pour effectuer le parcours du dossier.
         */
        ImageScanner scanner = new ImageScanner();

        /**
         * Définit le chemin du dossier contenant les images à scanner.
         */
        Path dossier = Path.of(
            "D:/cy cergy paris universite/CATI L2"
        );

        /**
         * Lance le scan du dossier et récupère la liste des images trouvées.
         */
        ArrayList<ImageFile> images = scanner.scannerDossier(dossier);

        /**
         * Affiche le nombre d'images trouvées à la fin du scan.
         */
        System.out.println("================================");
        System.out.println("       RESULTAT DU SCAN");
        System.out.println("================================");

        System.out.println("Dossier scanné : " + dossier);
        System.out.println("Nombre d'images trouvées : " + images.size());

        System.out.println("--------------------------------");

        /**
         * Parcourt la liste des images et affiche les informations
         * de chaque fichier trouvé.
         */
        for (ImageFile image : images) {
            System.out.println(image);
        }

        System.out.println("================================");
        System.out.println("          FIN DU SCAN");
        System.out.println("================================");
    }
}
