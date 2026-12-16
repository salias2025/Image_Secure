
package scanner;

import java.nio.file.Path;
import java.nio.file.Files;
import java.util.ArrayList;
import java.io.InputStream;
import java.io.IOException;

/**
 * Vérifie si un fichier est une image PNG ou JPEG en contrôlant son extension
 * et sa signature réelle afin de rejeter les fichiers dans un autre format.
 *
 * @version 1.0
 * @author HAMMOUTENE Saliha, REBAH Katia
 */
public class ImageFileFilter {

    private ArrayList<String> setExtensions;

    /**
     * Construit un filtre contenant les extensions d'images acceptées :
     * JPG, JPEG et PNG.
     */
    public ImageFileFilter() {

        setExtensions = new ArrayList<>();

        setExtensions.add(".jpg");
        setExtensions.add(".jpeg");
        setExtensions.add(".png");
    }

    /**
     * Vérifie si un fichier est une image acceptée en contrôlant son extension
     * et la correspondance avec sa signature réelle.
     *
     * @param path chemin du fichier à vérifier
     * @return true si le fichier possède une extension et une signature valides,
     *         false sinon
     */
    public boolean accepter(Path path) {

        if (path == null || !Files.isRegularFile(path)) {
            return false;
        }

        /**
         * Récupère le nom du fichier en minuscules pour faciliter
         * la vérification de son extension.
         */
        String nomFichier = path.getFileName().toString().toLowerCase();

        /**
         * Vérifie si l'extension du fichier appartient à la liste
         * des extensions acceptées.
         */
        boolean extensionValide = false;

        for (String extension : setExtensions) {

            if (nomFichier.endsWith(extension)) {
                extensionValide = true;
                break;
            }
        }

        if (!extensionValide) {
            return false;
        }

        /**
         * Détecte le type MIME du fichier à partir de sa signature.
         */
        String typeMime = detecterTypeMime(path);

        /**
         * Vérifie que le type MIME correspond à l'extension du fichier.
         */
        if (nomFichier.endsWith(".jpg") || nomFichier.endsWith(".jpeg")) {
            return "image/jpeg".equals(typeMime);
        }

        if (nomFichier.endsWith(".png")) {
            return "image/png".equals(typeMime);
        }

        return false;
    }

    /**
     * Détecte le type MIME d'un fichier en analysant sa signature.
     * Les formats reconnus sont JPEG et PNG.
     *
     * @param path chemin du fichier à analyser
     * @return "image/jpeg" si le fichier est au format JPEG,
     *         "image/png" s'il est au format PNG,
     *         "application/octet-stream" si la signature est inconnue,
     *         ou null si le fichier ne peut pas être lu
     */
    public String detecterTypeMime(Path path) {

        if (path == null || !Files.isRegularFile(path)) {
            return null;
        }

        /**
         * Définit les signatures caractéristiques des formats JPEG et PNG.
         */
        byte[] signatureJPEG = { (byte) 0xFF , (byte) 0xD8, (byte) 0xFF };

        byte[] signaturePNG = { (byte) 0x89,0x50, 0x4E,0x47,0x0D,0x0A,0x1A, 0x0A};

        try (InputStream flux = Files.newInputStream(path)) {

            /**
             * Lit les huit premiers octets du fichier pour identifier
             * sa signature.
             */
            byte[] premiersOctets = new byte[8];

            int nombreOctetsLus = flux.read(premiersOctets);

            /**
             * Vérifie que le fichier contient suffisamment d'octets
             * pour permettre l'identification d'une signature JPEG.
             */
            if (nombreOctetsLus < 3) {
                return null;
            }

            /**
             * Compare les premiers octets du fichier avec la signature JPEG.
             */
            boolean estJPEG = true;

            for (int i = 0; i < signatureJPEG.length; i++) {

                if (premiersOctets[i] != signatureJPEG[i]) {
                    estJPEG = false;
                    break;
                }
            }

            if (estJPEG) {
                return "image/jpeg";
            }

            /**
             * Vérifie la signature PNG lorsque le fichier contient
             * au moins huit octets.
             */
            if (nombreOctetsLus >= 8) {

                boolean estPNG = true;

                for (int i = 0; i < signaturePNG.length; i++) {

                    if (premiersOctets[i] != signaturePNG[i]) {
                        estPNG = false;
                        break;
                    }
                }

                if (estPNG) {
                    return "image/png";
                }
            }

            /**
             * Retourne un type MIME générique lorsque la signature
             * ne correspond à aucun des formats reconnus.
             */
            return "application/octet-stream";

        } catch (IOException e) {

            return null;
        }
    }
}
