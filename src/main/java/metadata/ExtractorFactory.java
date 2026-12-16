package metadata;
import scanner.ImageFileFilter;
import model.ImageFile;


/**
 * Fabrique qui choisit le bon extracteur de métadonnées
 * ({@link JpegMetadataExtractor} ou {@link PngMetadataExtractor})
 * selon le vrai type de l'image, détecté grâce à sa signature.
 *
 * @version 1.0
 * @author HAMMOUTENE Saliha, REBAH Katia
 */
//une classe qui choisit le bon extracteur selon le vrai type de l'image
public class ExtractorFactory {
    
    private ImageFileFilter filtre;

    /**
     * Construit une fabrique d'extracteurs avec son filtre d'images.
     */
    public  ExtractorFactory(){
      filtre =new ImageFileFilter();
    }
    /**
     * Crée l'extracteur adapté au format de l'image donnée.
     *
     * @param image l'image dont on veut extraire les métadonnées
     * @return l'extracteur JPEG ou PNG, ou null si l'image est invalide
     *         ou si son format n'est pas supporté
     */
    public MetadataExtractor creer(ImageFile image){
        
     try{
        if (image == null || image.getPath() == null) {
            throw new IllegalArgumentException("Image invalide");
        }

        if (!filtre.accepter(image.getPath())) {
            throw new IllegalArgumentException("Format d'image invalide");
        }
            //on detecte le format du fichier image donne 
         String typeMime = filtre.detecterTypeMime(image.getPath());
         
         //on retourne le bon extracteur selon le format de l'image 

         if ("image/jpeg".equals(typeMime)) {
            return new JpegMetadataExtractor();
        }

        if ("image/png".equals(typeMime)) {
            return new PngMetadataExtractor();
        }

        throw new IllegalArgumentException("Format non supporté");

     }
     catch (IllegalArgumentException e) {

        System.out.println("Erreur : " + e.getMessage());
        return null;
    }

    }

}