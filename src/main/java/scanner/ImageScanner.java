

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
//une classe responsable de scanner un dossier et de garder que les fichiers avec le format recherche 
import model.JpegImage;
import model.PngImage;

public class ImageScanner {

    private ImageFileFilter filtre;

    public ImageScanner() {
        filtre = new ImageFileFilter();
    }

    public ArrayList<ImageFile> scannerDossier(Path path) {

        ArrayList<ImageFile> images = new ArrayList<>();

        // Vérifier que le chemin correspond à un dossier
        if (path == null || !Files.isDirectory(path)) {
            return images;
        }

        // Parcourir le dossier et tous ses sous-dossiers
        try  {
                 Stream<Path> fichiers = Files.walk(path);
            // Convertir le Stream en liste pour utiliser la boucle for
            for (Path fichier : fichiers.toList()) {

                // Vérifier si le fichier est une image acceptée
                if (filtre.accepter(fichier)) {

                    try {

                        // Récupérer la taille du fichier
                        long taille = Files.size(fichier);

                        // Récupérer la date de modification
                        FileTime date = Files.getLastModifiedTime(fichier);

                        LocalDateTime dateModification =
                            LocalDateTime.ofInstant(
                                date.toInstant(),
                                ZoneId.systemDefault()
                            );

                        // Convertir le type MIME en format simple
                        String typeMime = filtre.detecterTypeMime(fichier);

                        String format;
                        ImageFile image;

                        if ("image/png".equals(typeMime)) {
                            format = "PNG";
                            // Créer l'objet ImageFile
                         image = new PngImage(
                            fichier,
                            format,
                            taille,
                            dateModification,
                            null
                        );
                        } else {
                            format = "JPEG";
                             // Créer l'objet ImageFile
                        image = new JpegImage(
                            fichier,
                            format,
                            taille,
                            dateModification,
                            null
                        );
                        }

                        
                        

                        // Ajouter l'image à la liste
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
