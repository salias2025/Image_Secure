
package cli;

import java.nio.file.Files;
import java.nio.file.Path;


import scanner.ImageFileFilter;
import model.ImageFile;
import model.ImageMetadata;
import metadata.ExtractorFactory;
import metadata.MetadataExtractor;
import scanner.ImageScanner;


import steganography.Steganography;
import model.JpegImage;
import model.PngImage;

/**
 * Représente l'interface en ligne de commande de l'application ImageSecure.
 * Permet de gérer les images, consulter leurs métadonnées et effectuer
 * des opérations de dissimulation et d'extraction de messages.
 *
 * @version 1.0
 * @author HAMMOUTENE Saliha, REBAH Katia
 */
public class CLI {

    /**
     * Point d'entrée du programme en ligne de commande.
     * Analyse les arguments fournis par l'utilisateur et exécute
     * l'opération correspondante.
     *
     * @param args arguments transmis au programme
     */
    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Erreur : aucun paramètre fourni.");
            System.out.println("Utilisez -h ou --help pour afficher l'aide.");
            return;
        }

        if (args[0].equals("-h") || args[0].equals("--help")) {
            afficherAide();
            return;
        }

        if (args[0].equals("-d")) {
            if (args.length < 2) {
                System.out.println("Le paramètre -d nécessite un chemin de dossier.");
                return;
            }
            listerImages(Path.of(args[1]));
            return;
        }

        if (args[0].equals("-f")) {

            if (args.length < 2) {
                erreur("Le paramètre -f nécessite un chemin de fichier.");
            }

            Path fichier = Path.of(args[1]);

            if (args.length >= 4 && args[2].equals("-s")) {
                cacherMessage(fichier, args[3]);
                return;
            }

            if (args.length >= 3 && args[2].equals("-e")) {
                extraireMessage(fichier);
                return;
            }

            if (args.length == 2) {
                afficherMetadonnees(fichier);
                return;
            }

            System.out.println("Option inconnue après -f. Utilisez -s \"message\" ou -e.");
            return;
        }

        /**
         * Affiche un message lorsque l'option fournie
         * ne correspond à aucune commande reconnue.
         */
        System.out.println("Option inconnue : " + args[0]);
    }

/**
 * Affiche les différentes commandes disponibles dans l'application
 * ainsi que leur syntaxe et leur rôle.
 */
    private static void afficherAide() {
        System.out.println("PHOTO MANAGER - MODE CONSOLE");
        System.out.println();
        System.out.println("Utilisation :");
        System.out.println();
        System.out.println("  java -jar cli.jar -h | --help");
        System.out.println("      Affiche cette aide.");
        System.out.println();
        System.out.println("  java -jar cli.jar -d <dossier>");
        System.out.println("      Parcourt le dossier (et sous-dossiers) et liste");
        System.out.println("      tous les fichiers PNG et JPEG trouvés.");
        System.out.println();
        System.out.println("  java -jar cli.jar -f <fichier>");
        System.out.println("      Affiche les métadonnées de l'image (dimensions,");
        System.out.println("      appareil, date, GPS, etc.).");
        System.out.println();
        System.out.println("  java -jar cli.jar -f <fichier> -s \"texte\"");
        System.out.println("      Cache le texte ASCII dans l'image (PNG avec alpha).");
        System.out.println("      Une copie est créée à côté du fichier original.");
        System.out.println();
        System.out.println("  java -jar cli.jar -f <fichier> -e");
        System.out.println("      Extrait le texte dissimulé dans l'image.");
        System.out.println();
        System.out.println("  java -jar gui.jar");
        System.out.println("      Lance l'interface graphique.");
    }

/**
 * Parcourt un dossier et affiche la liste des images PNG et JPEG
 * trouvées dans ce dossier et ses sous-dossiers.
 *
 * @param dossier chemin du dossier à parcourir
 */
    private static void listerImages(Path dossier) {

    if (!Files.isDirectory(dossier)) {
        erreur("Le chemin n'est pas un dossier valide : " + dossier);
    }

    ImageScanner scanner = new ImageScanner();
    System.out.print(scanner.listerImages(dossier));
}

    
/**
 * Affiche un message d'erreur et rappelle à l'utilisateur
 * comment accéder à l'aide de l'application.
 *
 * @param message description de l'erreur à afficher
 */
    private static void erreur(String message) {
        System.err.println("Erreur : " + message);
        System.err.println("Utilisez -h ou --help pour afficher l'aide.");
        System.exit(1);
    }

/**
 * Crée un objet ImageFile adapté au format du fichier fourni.
 * Détecte le type MIME et utilise la classe correspondante
 * pour représenter l'image.
 *
 * @param fichier chemin du fichier image
 * @return un objet PngImage ou JpegImage selon le format détecté
 * @throws IllegalArgumentException si le format du fichier n'est pas supporté
 */
    private static ImageFile creerImage(Path fichier) {

    ImageFileFilter filtre = new ImageFileFilter();
    String typeMime = filtre.detecterTypeMime(fichier);

    if ("image/png".equals(typeMime)) {
        return new PngImage(fichier);
    } else if ("image/jpeg".equals(typeMime)) {
        return new JpegImage(fichier);
    } else {
        throw new IllegalArgumentException("Type de fichier non supporté : " + typeMime);
    }
}

    
/**
 * Vérifie le fichier image, extrait ses métadonnées et les affiche
 * dans la console.
 *
 * @param fichier chemin du fichier image à analyser
 */
private static void afficherMetadonnees(Path fichier) {

    if (!Files.isRegularFile(fichier)) {
        erreur("Fichier introuvable : " + fichier);
    }

    ImageFileFilter filtre = new ImageFileFilter();
    if (!filtre.accepter(fichier)) {
        erreur("Format non supporté (JPEG ou PNG attendu) : " + fichier);
    }

    ImageFile image;
    try {
        image = creerImage(fichier);
    } catch (RuntimeException e) {
        erreur(e.getMessage());
        return;
    }

    ExtractorFactory factory = new ExtractorFactory();
    MetadataExtractor extractor = factory.creer(image);

    if (extractor == null) {
        erreur("Aucun extracteur disponible pour ce format.");
    }

    try {
        ImageMetadata metadata = extractor.extraire(image);
        image.setMetadata(metadata);

        System.out.println("MÉTADONNÉES DE L'IMAGE");
        System.out.println();
        System.out.println(image);

    } catch (RuntimeException e) {
        erreur("Erreur lors de l'extraction des métadonnées : " + e.getMessage());
    }
}
        
/**
 * Cache un message dans une image PNG après avoir vérifié
 * l'existence du fichier et la compatibilité de son format.
 * Une copie de l'image est créée pour conserver l'original.
 *
 * @param fichier chemin du fichier image dans lequel cacher le message
 * @param message texte à dissimuler dans l'image
 */
   private static void cacherMessage(Path fichier, String message) {

    if (!Files.isRegularFile(fichier)) {
        erreur("Fichier introuvable : " + fichier);
    }

    ImageFileFilter filtre = new ImageFileFilter();
    if (!filtre.accepter(fichier)) {
        erreur("Format non supporté (JPEG ou PNG attendu) : " + fichier);
    }

    ImageFile image;
    try {
        image = creerImage(fichier);
    } catch (RuntimeException e) {
        erreur(e.getMessage());
        return;
    }

    if (!"PNG".equalsIgnoreCase(image.getFormat())) {
        erreur("Le fichier doit être une image PNG (composante Alpha requise).");
    }

    Steganography steganography = new Steganography();

    System.out.println("DISSIMULATION DE MESSAGE");
    System.out.println();

    try {
        ImageFile copie = steganography.cacherMessage(image, message);

        System.out.println("Message caché avec succès !");
        System.out.println();
        System.out.println("Fichier original : " + image.getPath());
        System.out.println("Copie créée      : " + copie.getPath());
        System.out.println("Longueur message : " + message.length() + " caractère(s)");

    } catch (IllegalArgumentException e) {
        erreur("Impossible de cacher le message : " + e.getMessage());
    } catch (RuntimeException e) {
        erreur("Erreur : " + e.getMessage());
    }
}

/**
 * Extrait le message dissimulé dans un fichier image après avoir
 * vérifié son existence et la compatibilité de son format.
 * Affiche ensuite le message extrait dans la console.
 *
 * @param fichier chemin du fichier image contenant potentiellement un message
 */
   private static void extraireMessage(Path fichier) {

    if (!Files.isRegularFile(fichier)) {
        erreur("Fichier introuvable : " + fichier);
    }

    ImageFileFilter filtre = new ImageFileFilter();
    if (!filtre.accepter(fichier)) {
        erreur("Format non supporté (JPEG ou PNG attendu) : " + fichier);
    }

    ImageFile image;
    try {
        image = creerImage(fichier);
    } catch (RuntimeException e) {
        erreur(e.getMessage());
        return;
    }

    Steganography steganography = new Steganography();

    System.out.println("EXTRACTION DE MESSAGE");
    System.out.println();

    try {
        String message = steganography.extraireMessage(image);

        System.out.println("Message extrait avec succès !");
        System.out.println();
        System.out.println("Contenu du message :");
        System.out.println();
        System.out.println(message);
        System.out.println();
        System.out.println("Longueur : " + message.length() + " caractère(s)");

    } catch (IllegalArgumentException e) {
        erreur("Aucun message trouvé : " + e.getMessage());
    } catch (RuntimeException e) {
        erreur("Erreur lors de l'extraction : " + e.getMessage());
    }
}
}
