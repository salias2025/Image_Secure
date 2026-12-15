package metadata;
import scanner.ImageFileFilter;
import model.ImageFile;


//une classe qui choisit le bon extracteur selon le vrai type de l'image
public class ExtractorFactory {
    
    private ImageFileFilter filtre;

    public  ExtractorFactory(){
      filtre =new ImageFileFilter();
    }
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
