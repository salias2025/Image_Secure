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


public class Steganography {
	
	//on definit les tags de debut et de fin

    public static final String TAG_DEBUT="START";
    public static final String TAG_FIN="END";

    
    
// 1.methode responsable de cacher un Message dans une image 
public  ImageFile cacherMessage(ImageFile image,String message){
    try{
    	
    	//on cree une copie d'un message 
     ImageFile copie=copierImage(image);
     //on la lit grace a bufferedImage 
   BufferedImage bf =ImageIO.read(copie.getPath().toFile());
   
   //on rajoute au message le tag de debut et le tag de fin 
   String messageComplet = TAG_DEBUT + message + TAG_FIN;
   //on transforme chaque caractere du message en byte grace au code ascii de celui ci decimal-->binaire 
   byte[] donnees = messageComplet.getBytes(StandardCharsets.US_ASCII);

   long capacite = (long) bf.getWidth() * bf.getHeight();
     //si il ya plus de caractere que de pixel alors on ne peut pas cacher le message 
   if (donnees.length > capacite) {
            throw new IllegalArgumentException("Image trop petite pour cacher ce message.");
        }
   
    
    if (!bf.getColorModel().hasAlpha()) {
            throw new IllegalArgumentException("L'image doit posséder une composante Alpha.");
    }

    for (int i = 0; i < donnees.length; i++) {

            int octet = donnees[i] & 0xFF;
            ecrireSurPixel(bf, i, octet); // on fait appel a la mehode qui fait l'ecriture du caractere sur le pixel 

        }
    ImageIO.write(bf, "png", copie.getPath().toFile());
  

    return copie;
    }
    catch (IOException e) {
        throw new RuntimeException("Impossible de cacher le message.", e);
    }
    
      
}
//2.methode responsable d'extraire le  Message cache
public String extraireMessage(ImageFile imageFile) {

    try {
    	//lecture de l'image grace a bufferedImage
        BufferedImage bufferedImage = ImageIO.read(imageFile.getPath().toFile());

        if (bufferedImage == null) {
            throw new IllegalArgumentException("Image illisible.");
        }
         //algorithme permettant de  construire le caractere  a partir de pixels lu 
        StringBuilder resultat = new StringBuilder(); // contiendra le message final extrait 
        StringBuilder fenetre = new StringBuilder();  // un emplacement temporaire ou on effectue des operations sur le string extrait  a chaque fois 

        boolean debutTrouve = false;    //indicateur du debut trouve 

        long nombrePixels = (long) bufferedImage.getWidth() * bufferedImage.getHeight();

        for (int i = 0; i < nombrePixels; i++) {
            
        	//on fait appel a la methode lireDuPixel qui permet  de lire le caractere present dans un pixel 
            int octet = lireDuPixel(bufferedImage, i);
            char caractere = (char) octet;

            if (!debutTrouve) {

                fenetre.append(caractere);

                if (fenetre.length() > TAG_DEBUT.length()) {
                    fenetre.deleteCharAt(0);
                }

                if (fenetre.toString().equals(TAG_DEBUT)) {
                    debutTrouve = true;
                    fenetre.setLength(0);
                }

            } else {

                resultat.append(caractere);
                fenetre.append(caractere);

                if (fenetre.length() > TAG_FIN.length()) {
                    fenetre.deleteCharAt(0);
                }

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

//3.une helper methode qui permet d'ecrire un caracter dans un pixel grace a quelques operations logique 
private  void ecrireSurPixel(BufferedImage image,int position,int octet){

    int largeur = image.getWidth();

    int x = position % largeur;
    int y = position / largeur;

    int pixel = image.getRGB(x, y);

    int alpha = (pixel >> 24) & 0xFF;
    int rouge = (pixel >> 16) & 0xFF;
    int vert = (pixel >> 8) & 0xFF;
    int bleu = pixel & 0xFF;

    
    int bitsAlpha = (octet >> 6) & 3;  
    int bitsRouge = (octet >> 4) & 3;     
    int bitsVert = (octet >> 2) & 3;   
    int bitsBleu = octet & 3;

    alpha = (alpha & 252) | bitsAlpha;
    rouge = (rouge & 252) | bitsRouge;
    vert = (vert & 252) | bitsVert;
    bleu = (bleu & 252) | bitsBleu;

    pixel = (alpha << 24) | (rouge << 16) | (vert << 8) | bleu;
    image.setRGB(x, y, pixel);



}//4.une helper methode qui permet de lire  un caracter dans un pixel grace a quelques operations logique 
private int lireDuPixel(BufferedImage image,int position){
       
    int largeur = image.getWidth();

    int x = position % largeur;
    int y = position / largeur;

    int pixel = image.getRGB(x, y);

    int alpha = (pixel >> 24) & 0xFF;
    int rouge = (pixel >> 16) & 0xFF;
    int vert = (pixel >> 8) & 0xFF;
    int bleu = pixel & 0xFF;

    int bitsAlpha = alpha & 3;
    int bitsRouge = rouge & 3;
    int bitsVert = vert & 3;
    int bitsBleu = bleu & 3;

   int resultat = (bitsAlpha << 6) | (bitsRouge << 4) | (bitsVert << 2)| bitsBleu;
      
       return resultat;
}


//5.une methode qui produit une copie de l'image qu'on veut modifier pour avoir garder l'original et modifier la copie ainsi on pourra faire la comparaison
private ImageFile copierImage(ImageFile image){

    Path chemin=image.getPath();
    Path nouveauChemin = chemin.resolveSibling("copie_" + chemin.getFileName());
    try{
         Files.copy(chemin, nouveauChemin);
        ImageFileFilter filtre = new ImageFileFilter();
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

