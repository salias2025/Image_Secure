
package scanner;

import java.util.ArrayList;
import java.nio.file.Path;
import java.nio.file.Files;
import java.nio.file.attribute.FileTime;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.io.IOException;
import java.util.stream.Stream;

import model.ImageFile;
import model.JpegImage;
import model.PngImage;

/**
 * Parcourt un dossier et ses sous-dossiers afin de rechercher les fichiers
 * images correspondant aux formats acceptés (PNG et JPEG).
 *
 * @version 1.0
 * @author HAMMOUTENE Saliha, REBAH Katia
 */
public class ImageScanner {

    private ImageFileFilter filtre;

    /**
     * Construit un scanner en initialisant le filtre utilisé pour vérifier
     * les fichiers images.
     */
    public ImageScanner() {
        filtre = new ImageFileFilter();
    }

    /**
     * Parcourt un dossier et tous ses sous-dossiers pour rechercher
     * les images PNG et JPEG acceptées.
     * Pour chaque image trouvée, récupère sa taille, sa date de modification
     * et son format, puis crée l'objet correspondant.
     *
     * @param path chemin du dossier à scanner
     * @return la liste des images trouvées, ou une liste vide si le chemin
     *         ne correspond pas à un dossier valide
     */
    public ArrayList<ImageFile> scannerDossier(Path path) {

        ArrayList<ImageFile> images = new ArrayList<>();

        /**
         * Vérifie que le chemin fourni correspond bien à un dossier.
         */
        if (path == null || !Files.isDirectory(path)) {
            return images;
        }

        /**
         * Parcourt le dossier et l'ensemble de ses sous-dossiers
         * afin de récupérer les fichiers qu'ils contiennent.
         */
        try  {
                 Stream<Path> fichiers = Files.walk(path);
            /**
             * Convertit le flux de fichiers en liste afin de pouvoir
             * parcourir les chemins avec une boucle for.
             */
            for (Path fichier : fichiers.toList()) {

                /**
                 * Vérifie si le fichier correspond à une image acceptée
                 * par le filtre.
                 */
                if (filtre.accepter(fichier)) {

                    try {

                        /**
                         * Récupère la taille du fichier en octets.
                         */
                        long taille = Files.size(fichier);

                        /**
                         * Récupère la date de dernière modification du fichier.
                         */
                        FileTime date = Files.getLastModifiedTime(fichier);

                        LocalDateTime dateModification =
                            LocalDateTime.ofInstant(
                                date.toInstant(),
                                ZoneId.systemDefault()
                            );

                        /**
                         * Détecte le type MIME du fichier afin de déterminer
                         * son format.
                         */
                        String typeMime = filtre.detecterTypeMime(fichier);

                        String format;
                        ImageFile image;

                        if ("image/png".equals(typeMime)) {
                            format = "PNG";
                            /**
                             * Crée un objet PngImage contenant les informations
                             * récupérées sur le fichier.
                             */
                         image = new PngImage(
                            fichier,
                            format,
                            taille,
                            dateModification,
                            null
                        );
                        } else {
                            format = "JPEG";
                            /**
                             * Crée un objet JpegImage contenant les informations
                             * récupérées sur le fichier.
                             */
                        image = new JpegImage(
                            fichier,
                            format,
                            taille,
                            dateModification,
                            null
                        );
                        }

                        /**
                         * Ajoute l'image trouvée à la liste des images scannées.
                         */
                        images.add(image);

                    } catch (IOException e) {

                        System.out.println(
                            "Impossible de lire le fichier : " + fichier
                        );
                    }
                }
            }

        } catch (IOException e) {

            System.out.println(
                "Erreur lors du parcours du dossier : " + path
            );
        }

        return images;
    }

    /**
     * Génère une liste textuelle des images trouvées dans un dossier,
     * avec leurs principales informations : nom, chemin, format,
     * taille et date de modification.
     *
     * @param dossier chemin du dossier à parcourir
     * @return une représentation textuelle de la liste des images trouvées
     * @throws IllegalArgumentException si le chemin ne correspond pas
     *         à un dossier valide
     */
    public String listerImages(Path dossier) {

    if (!Files.isDirectory(dossier)) {
        throw new IllegalArgumentException("Le chemin n'est pas un dossier valide : " + dossier);
    }

    ArrayList<ImageFile> images = scannerDossier(dossier);

    StringBuilder sb = new StringBuilder();

    sb.append("LISTE DES IMAGES\n");
    sb.append("\n");
    sb.append("Dossier  : ").append(dossier).append("\n");
    sb.append("Trouvées : ").append(images.size()).append(" image(s)\n");
    sb.append("\n");

    if (images.isEmpty()) {
        sb.append("Aucune image PNG ou JPEG trouvée.\n");
    } else {
        int i = 1;
        for (ImageFile image : images) {
            sb.append(i).append(". ").append(image.getFileName()).append("\n");
            sb.append("   Chemin : ").append(image.getPath()).append("\n");
            sb.append("   Format : ").append(image.getFormat())
              .append("  |  Taille : ").append(image.getFormattedSize())
              .append("  |  Modifié le : ").append(image.getDateModification())
              .append("\n");
            sb.append("\n");
            i++;
        }
    }

    return sb.toString();
}
}
