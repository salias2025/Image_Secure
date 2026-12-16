
package steganography;
import java.nio.file.Path;
import model.ImageFile;
import java.time.ZoneId;
import java.nio.file.Files;

/**
 * Permet de tester le fonctionnement de la classe Steganography
 * en vérifiant le masquage et l'extraction d'un message dans une image.
 *
 * @version 1.0
 * @author HAMMOUTENE Saliha, REBAH Katia
 */
public class TestSteganography {

    /**
     * Point d'entrée du programme de test.
     * Vérifie qu'un message peut être caché dans une image,
     * puis correctement extrait de sa copie.
     *
     * @param args arguments de la ligne de commande
     */
    public static void main(String[] args) {

        try {
           
            /**
             * Définit le chemin de l'image utilisée pour effectuer le test.
             */
            Path chemin = Path.of("D:/cy cergy paris universite/cat.png");

            /**
             * Vérifie que le fichier image existe et qu'il s'agit
             * d'un fichier régulier.
             */
            if (!Files.isRegularFile(chemin)) {
                System.out.println("Image introuvable !");
                return;
            }

            /**
             * Crée un objet ImageFile à partir des informations
             * récupérées sur le fichier image.
             */
            ImageFile image = new ImageFile(
                
                chemin,
                Files.probeContentType(chemin),
                Files.size(chemin),
                Files.getLastModifiedTime(chemin).toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime(),
                null
            );

            /**
             * Affiche le format détecté pour l'image.
             */
            System.out.println("Format détecté : " + image.getFormat());

            /**
             * Crée un objet Steganography pour effectuer
             * les opérations de masquage et d'extraction.
             */
            Steganography steganography = new Steganography();

            /**
             * Définit le message qui sera caché dans l'image.
             */
            String message = "Bonjour, ceci est un test !";

            /**
             * Cache le message dans une copie de l'image originale.
             */
            ImageFile copie = steganography.cacherMessage(image, message);

            System.out.println("Message caché avec succès !");
            System.out.println("Chemin de la copie : " + copie.getPath());

            /**
             * Extrait le message caché dans la copie de l'image.
             */
            String messageExtrait = steganography.extraireMessage(copie);

            /**
             * Affiche le message original et le message extrait
             * afin de pouvoir les comparer.
             */
            System.out.println("Message original : " + message);
            System.out.println("Message extrait  : " + messageExtrait);

            /**
             * Compare les deux messages pour vérifier
             * que l'opération de stéganographie a réussi.
             */
            if (message.equals(messageExtrait)) {
                System.out.println("TEST REUSSI !");
            } else {
                System.out.println("TEST ECHOUE !");
            }

        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
