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

// Garde dans un fichier CSV la liste des images contenant un message caché
public class History {

    private static final String SEPARATEUR = ";";

    // Le fichier CSV est créé dans le dossier de travail (racine du projet sous Eclipse)
    private String fichier = "imagesecure_history.csv";

    // Chaque ligne du fichier : "chemin_copie;chemin_original"
    private ArrayList<String> lignes = new ArrayList<>();

    // Au démarrage, on relit le fichier s'il existe
    public History() {
        charger();
    }

    // Lecture du fichier avec BufferedReader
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
            // premier lancement : pas encore de fichier, ce n'est pas une erreur
        } catch (IOException e) {
            System.out.println("Impossible de lire l'historique : " + e.getMessage());
        }
    }

    // Écriture de tout le fichier avec BufferedWriter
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

    // Ajoute une copie à l'historique et sauvegarde le fichier
    public void add(ImageFile copie, ImageFile original) {
        lignes.add(copie.getPath().toAbsolutePath() + SEPARATEUR + original.getPath().toAbsolutePath());
        sauvegarder();
    }

    // Renvoie les images de l'historique qui existent encore sur le disque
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