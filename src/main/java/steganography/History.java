
package steganography;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Iterator;

import model.ImageFile;
import model.PngImage;

/**
 * Gère l'historique des images contenant un message caché en enregistrant
 * leurs chemins dans un fichier CSV.
 *
 * @version 1.0
 * @author HAMMOUTENE Saliha, REBAH Katia
 */
public class History {

    private static final String SEPARATEUR = ";";

    /**
     * Définit le nom du fichier CSV utilisé pour conserver l'historique.
     * Le fichier est créé dans le dossier de travail du projet.
     */
    private String fichier = "imagesecure_history.csv";

    /**
     * Contient les lignes de l'historique.
     * Chaque ligne comporte le chemin de la copie et celui de l'image originale,
     * séparés par un point-virgule.
     */
    private ArrayList<String> lignes = new ArrayList<>();

    /**
     * Construit l'historique et charge les données déjà enregistrées
     * dans le fichier CSV, s'il existe.
     */
    public History() {
        charger();
    }

    /**
     * Charge les lignes du fichier CSV dans la liste de l'historique.
     * Si le fichier n'existe pas encore, aucune donnée n'est chargée.
     */
    private void charger() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(fichier));
            String ligne = br.readLine();
            while (ligne != null) {
                lignes.add(ligne);
                ligne = br.readLine();
            }
            br.close();
        } catch (FileNotFoundException e) {
            /**
             * Lors du premier lancement, le fichier n'existe pas encore.
             * Cette situation ne constitue pas une erreur.
             */
        } catch (IOException e) {
            System.out.println("Impossible de lire l'historique : " + e.getMessage());
        }
    }

    /**
     * Enregistre toutes les lignes de la liste de l'historique
     * dans le fichier CSV à l'aide d'un BufferedWriter.
     */
    private void sauvegarder() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(fichier));
            Iterator<String> it = lignes.iterator();
            while (it.hasNext()) {
                bw.write(it.next());
                bw.newLine();
            }
            bw.close();
        } catch (IOException e) {
            System.out.println("Impossible d'enregistrer l'historique : " + e.getMessage());
        }
    }

    /**
     * Ajoute une image copiée à l'historique en enregistrant son chemin
     * ainsi que celui de l'image originale, puis sauvegarde les données.
     *
     * @param copie image contenant le message caché
     * @param original image originale correspondante
     */
    public void add(ImageFile copie, ImageFile original) {
        lignes.add(copie.getPath().toAbsolutePath() + SEPARATEUR + original.getPath().toAbsolutePath());
        sauvegarder();
    }

    /**
     * Récupère les images enregistrées dans l'historique qui existent
     * toujours sur le disque.
     *
     * @return la liste des images existantes dans l'historique
     */
    public ArrayList<ImageFile> getImages() {
        ArrayList<ImageFile> images = new ArrayList<>();
        Iterator<String> it = lignes.iterator();
        while (it.hasNext()) {
            String ligne = it.next();
            Path chemin = Path.of(ligne.split(SEPARATEUR)[0]);
            if (Files.isRegularFile(chemin)) {
                images.add(new PngImage(chemin));
            }
        }
        return images;
    }
}
