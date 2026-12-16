
package steganography;
import java.nio.file.Path;
import model.ImageFile;
import model.JpegImage;
import model.PngImage;
import scanner.ImageFileFilter;

import java.nio.file.Files;
import java.nio.charset.StandardCharsets;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.IOException;

/**
 * Permet de cacher un message dans une image et de l'extraire
 * ultérieurement grâce à la stéganographie.
 * Le message est enregistré dans les composantes de couleur et d'alpha
 * des pixels de l'image.
 *
 * @version 1.0
 * @author HAMMOUTENE Saliha, REBAH Katia
 */
public class Steganography {
    
    /**
     * Définit les tags utilisés pour identifier le début et la fin
     * du message caché dans l'image.
     */
    public static final String TAG_DEBUT="START";
    public static final String TAG_FIN="END";

    /**
     * Cache un message dans une copie de l'image fournie.
     * Le message est encadré par un tag de début et un tag de fin,
     * puis converti en octets avant d'être enregistré dans les pixels.
     *
     * @param image image dans laquelle le message doit être caché
     * @param message texte à dissimuler dans l'image
     * @return une copie de l'image contenant le message caché
     * @throws IllegalArgumentException si l'image est trop petite
     *         ou ne possède pas de composante Alpha
     * @throws RuntimeException si une erreur survient lors de la lecture
     *         ou de l'écriture de l'image
     */
public  ImageFile cacherMessage(ImageFile image,String message){
    try{
        
     /**
      * Crée une copie de l'image afin de conserver l'image originale
      * sans modification.
      */
     ImageFile copie=copierImage(image);

     /**
      * Charge la copie de l'image dans un objet BufferedImage
      * pour pouvoir accéder à ses pixels.
      */
   BufferedImage bf =ImageIO.read(copie.getPath().toFile());
   
   /**
    * Encadre le message avec les tags de début et de fin,
    * puis convertit le texte complet en tableau d'octets
    * en utilisant le codage ASCII.
    */
   String messageComplet = TAG_DEBUT + message + TAG_FIN;
   byte[] donnees = messageComplet.getBytes(StandardCharsets.US_ASCII);

   /**
    * Calcule la capacité maximale de l'image en fonction
    * du nombre total de pixels disponibles.
    */
   long capacite = (long) bf.getWidth() * bf.getHeight();

   /**
    * Vérifie que le nombre d'octets du message ne dépasse pas
    * le nombre de pixels disponibles dans l'image.
    */
   if (donnees.length > capacite) {
            throw new IllegalArgumentException("Image trop petite pour cacher ce message.");
        }
   
    
    /**
     * Vérifie que l'image possède une composante Alpha,
     * nécessaire pour enregistrer une partie du message.
     */
    if (!bf.getColorModel().hasAlpha()) {
            throw new IllegalArgumentException("L'image doit posséder une composante Alpha.");
    }

    /**
     * Parcourt les octets du message et les écrit successivement
     * dans les pixels de l'image.
     */
    for (int i = 0; i < donnees.length; i++) {

            int octet = donnees[i] & 0xFF;
            ecrireSurPixel(bf, i, octet);

        }

    /**
     * Enregistre l'image modifiée au format PNG afin de conserver
     * les données cachées dans les pixels.
     */
    ImageIO.write(bf, "png", copie.getPath().toFile());
  

    return copie;
    }
    catch (IOException e) {
        throw new RuntimeException("Impossible de cacher le message.", e);
    }
    
      
}

/**
 * Extrait le message caché dans une image en parcourant ses pixels
 * jusqu'à retrouver les tags de début et de fin.
 *
 * @param imageFile image contenant potentiellement un message caché
 * @return le message extrait sans les tags de début et de fin
 * @throws IllegalArgumentException si l'image est illisible
 *         ou si aucun message valide n'est trouvé
 * @throws RuntimeException si une erreur survient lors de la lecture de l'image
 */
public String extraireMessage(ImageFile imageFile) {

    try {
        /**
         * Charge l'image dans un BufferedImage afin de pouvoir lire
         * les informations enregistrées dans ses pixels.
         */
        BufferedImage bufferedImage = ImageIO.read(imageFile.getPath().toFile());

        if (bufferedImage == null) {
            throw new IllegalArgumentException("Image illisible.");
        }

        /**
         * Initialise les chaînes utilisées pour reconstruire le message.
         * resultat contient le message extrait et fenetre permet de rechercher
         * progressivement les tags de début et de fin.
         */
        StringBuilder resultat = new StringBuilder();
        StringBuilder fenetre = new StringBuilder();

        /**
         * Indique si le tag de début du message a été trouvé.
         */
        boolean debutTrouve = false;

        long nombrePixels = (long) bufferedImage.getWidth() * bufferedImage.getHeight();

        /**
         * Parcourt les pixels de l'image et récupère l'octet enregistré
         * dans chacun d'eux afin de reconstruire le message.
         */
        for (int i = 0; i < nombrePixels; i++) {
            
            /**
             * Lit l'octet enregistré dans le pixel courant
             * et le convertit en caractère.
             */
            int octet = lireDuPixel(bufferedImage, i);
            char caractere = (char) octet;

            if (!debutTrouve) {

                fenetre.append(caractere);

                /**
                 * Conserve uniquement les derniers caractères nécessaires
                 * pour rechercher le tag de début.
                 */
                if (fenetre.length() > TAG_DEBUT.length()) {
                    fenetre.deleteCharAt(0);
                }

                /**
                 * Vérifie si le tag de début a été retrouvé.
                 * Si c'est le cas, la reconstruction du message commence.
                 */
                if (fenetre.toString().equals(TAG_DEBUT)) {
                    debutTrouve = true;
                    fenetre.setLength(0);
                }

            } else {

                resultat.append(caractere);
                fenetre.append(caractere);

                /**
                 * Conserve uniquement les derniers caractères nécessaires
                 * pour rechercher le tag de fin.
                 */
                if (fenetre.length() > TAG_FIN.length()) {
                    fenetre.deleteCharAt(0);
                }

                /**
                 * Vérifie si le tag de fin a été retrouvé.
                 * Il est retiré du résultat avant de retourner le message extrait.
                 */
                if (fenetre.toString().equals(TAG_FIN)) {
                    resultat.setLength(resultat.length() - TAG_FIN.length());
                    return resultat.toString();
                }
            }
        }

        throw new IllegalArgumentException("Aucun message valide trouvé.");

    } catch (IOException e) {
        throw new RuntimeException("Impossible de lire l'image.", e);
    }
}

/**
 * Écrit un caractère dans un pixel en répartissant ses huit bits
 * entre les composantes Alpha, Rouge, Verte et Bleue.
 * Les deux bits de poids faible de chaque composante sont utilisés.
 *
 * @param image image dans laquelle le caractère doit être enregistré
 * @param position position du pixel dans l'image
 * @param octet valeur du caractère à enregistrer sous forme d'octet
 */
private  void ecrireSurPixel(BufferedImage image,int position,int octet){

    int largeur = image.getWidth();

    /**
     * Calcule les coordonnées horizontales et verticales du pixel
     * à partir de sa position dans l'image.
     */
    int x = position % largeur;
    int y = position / largeur;

    int pixel = image.getRGB(x, y);

    /**
     * Récupère les quatre composantes du pixel :
     * Alpha, Rouge, Vert et Bleu.
     */
    int alpha = (pixel >> 24) & 0xFF;
    int rouge = (pixel >> 16) & 0xFF;
    int vert = (pixel >> 8) & 0xFF;
    int bleu = pixel & 0xFF;

    /**
     * Répartit les huit bits de l'octet en quatre groupes de deux bits,
     * chacun destiné à une composante du pixel.
     */
    int bitsAlpha = (octet >> 6) & 3;  
    int bitsRouge = (octet >> 4) & 3;     
    int bitsVert = (octet >> 2) & 3;   
    int bitsBleu = octet & 3;

    /**
     * Remplace les deux bits de poids faible de chaque composante
     * par les bits correspondants du caractère à cacher.
     */
    alpha = (alpha & 252) | bitsAlpha;
    rouge = (rouge & 252) | bitsRouge;
    vert = (vert & 252) | bitsVert;
    bleu = (bleu & 252) | bitsBleu;

    /**
     * Reconstruit le pixel avec les nouvelles composantes
     * puis l'enregistre dans l'image.
     */
    pixel = (alpha << 24) | (rouge << 16) | (vert << 8) | bleu;
    image.setRGB(x, y, pixel);



}

/**
 * Lit un octet enregistré dans un pixel en récupérant les deux bits
 * de poids faible de ses composantes Alpha, Rouge, Verte et Bleue.
 *
 * @param image image contenant le message caché
 * @param position position du pixel à lire dans l'image
 * @return l'octet reconstitué à partir des quatre composantes du pixel
 */
private int lireDuPixel(BufferedImage image,int position){
       
    int largeur = image.getWidth();

    /**
     * Calcule les coordonnées horizontales et verticales du pixel
     * à partir de sa position dans l'image.
     */
    int x = position % largeur;
    int y = position / largeur;

    int pixel = image.getRGB(x, y);

    /**
     * Récupère les quatre composantes du pixel :
     * Alpha, Rouge, Vert et Bleu.
     */
    int alpha = (pixel >> 24) & 0xFF;
    int rouge = (pixel >> 16) & 0xFF;
    int vert = (pixel >> 8) & 0xFF;
    int bleu = pixel & 0xFF;

    /**
     * Extrait les deux bits de poids faible de chaque composante
     * pour récupérer les quatre groupes de bits du caractère.
     */
    int bitsAlpha = alpha & 3;
    int bitsRouge = rouge & 3;
    int bitsVert = vert & 3;
    int bitsBleu = bleu & 3;

   /**
    * Assemble les quatre groupes de deux bits afin de reconstruire
    * l'octet correspondant au caractère enregistré.
    */
   int resultat = (bitsAlpha << 6) | (bitsRouge << 4) | (bitsVert << 2)| bitsBleu;
      
       return resultat;
}

/**
 * Crée une copie de l'image afin de conserver l'original intact
 * et de réaliser les modifications uniquement sur la copie.
 * Détecte le format de la copie et construit l'objet correspondant.
 *
 * @param image image originale à copier
 * @return une nouvelle image correspondant à la copie créée
 * @throws IllegalArgumentException si le type du fichier n'est pas supporté
 * @throws RuntimeException si une erreur survient lors de la copie du fichier
 */
private ImageFile copierImage(ImageFile image){

    /**
     * Récupère le chemin de l'image originale et construit
     * le chemin de la copie dans le même dossier.
     */
    Path chemin=image.getPath();
    Path nouveauChemin = chemin.resolveSibling("copie_" + chemin.getFileName());
    try{
         Files.copy(chemin, nouveauChemin);
        ImageFileFilter filtre = new ImageFileFilter();

        /**
         * Détecte le type MIME de la copie afin de déterminer
         * son format et de créer l'objet ImageFile correspondant.
         */
        String typeMime = filtre.detecterTypeMime(nouveauChemin);

        long taille = Files.size(nouveauChemin);

        if ("image/png".equals(typeMime)) {
            return new PngImage(
                nouveauChemin,
                "PNG",
                taille,
                image.getDateModification(),
                image.getMetadata()
            );
        } else if ("image/jpeg".equals(typeMime)) {
            return new JpegImage(
                nouveauChemin,
                "JPEG",
                taille,
                image.getDateModification(),
                image.getMetadata()
            );
        } else {
            Files.deleteIfExists(nouveauChemin);
            throw new IllegalArgumentException("Type de fichier non supporté : " + typeMime);
        }

            

    }catch(IOException e){
        throw new RuntimeException("Impossible de copier l'image.", e);
    }
}
    
}
