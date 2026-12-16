package model;

import scanner.ImageFileFilter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.nio.file.attribute.FileTime;

/**
 * Représente un fichier image (PNG ou JPEG) avec ses informations de base :
 * chemin, format, taille, date de modification et métadonnées éventuelles.
 *
 * @version 1.0
 * @author HAMMOUTENE Saliha, REBAH Katia
 */
// la classe ImageFile qui representra le fichier image 
public class ImageFile{
   private Path path;
   private String format ;
   private long size;
   private  LocalDateTime dateModification;
   private ImageMetadata metadata;

   /**
    * Construit une image à partir de tous ses attributs.
    *
    * @param path             chemin du fichier image
    * @param format           format de l'image ("PNG" ou "JPEG")
    * @param size             taille du fichier en octets
    * @param dateModification date de dernière modification du fichier
    * @param metadata         métadonnées de l'image (peut être null)
    */
   //constrcuteur avec touts les attributs 
   public  ImageFile(Path path,String format , long size,LocalDateTime dateModification, ImageMetadata metadata){
           this.path=path;
           this.format=format;
           this.size=size;
           this.dateModification=dateModification;
           this.metadata=metadata;

        }
   /**
    * Construit une image à partir de son seul chemin : le format, la taille
    * et la date de modification sont déterminés automatiquement.
    *
    * @param path chemin du fichier image
    * @throws RuntimeException si le fichier ne peut pas être lu
    */
   //constructeur qui prend juste le chemin et s'ocuppe du reste 

 public ImageFile(Path path) {
        this.path = path;

        ImageFileFilter filtre = new ImageFileFilter();
        String typeMime = filtre.detecterTypeMime(path);
        if ("image/png".equals(typeMime)){
                 this.format="PNG";
        }else if ("image/jpeg".equals(typeMime)){
                 this.format="JPEG"; 
        }
       

        try {
            this.size = Files.size(path);
            FileTime date = Files.getLastModifiedTime(path);
            this.dateModification = LocalDateTime.ofInstant(date.toInstant(), ZoneId.systemDefault());
        } catch (Exception e) {
            throw new RuntimeException("Impossible de lire le fichier : " + e.getMessage(), e);
        }

        this.metadata = null;
    }
 
 //setters et getters pour chaque attribut selon le besoin 

        /**
         * Définit les métadonnées de l'image.
         *
         * @param metadata les nouvelles métadonnées
         */
        public void setMetadata(ImageMetadata metadata) {
            this.metadata = metadata;
        }
        /**
         * Renvoie le chemin du fichier.
         *
         * @return le chemin du fichier image
         */
        public Path getPath(){
                  return path;
        }
        /**
         * Renvoie le format de l'image.
         *
         * @return "PNG" ou "JPEG"
         */
        public String getFormat(){
                  return format;
        }
        /**
         * Renvoie la taille du fichier.
         *
         * @return la taille en octets
         */
        public long getSize(){
                  return size;
        }
        /**
         * Renvoie la date de dernière modification du fichier.
         *
         * @return la date de modification
         */
        public LocalDateTime getDateModification(){
                  return dateModification;
        }
        /**
         * Renvoie les métadonnées de l'image.
         *
         * @return les métadonnées, ou null si elles n'ont pas été extraites
         */
        public ImageMetadata getMetadata(){
                  return metadata;
        }

        /**
         * Indique si les métadonnées ont été extraites.
         *
         * @return true si les métadonnées sont présentes, false sinon
         */
        public boolean hasMetadata(){
            if (metadata!=null){
                return true;
            }else {
                return  false;
            }
        }
        /**
         * Renvoie le nom du fichier (sans le dossier).
         *
         * @return le nom du fichier
         */
        public String getFileName() {
          return path.getFileName().toString();
        }
        /**
         * Renvoie la taille du fichier dans une forme lisible
         * (octets, Ko ou Mo selon la taille).
         *
         * @return la taille formatée, par exemple "2,40 Mo"
         */
        public String getFormattedSize() {
          double taille = size;

            if (size < 1024) {
               return size + " octets";
           } else if (size < 1024 * 1024) {
                return String.format("%.2f Ko", taille / 1024);
           } else {
                return String.format("%.2f Mo", taille / (1024 * 1024));
           }
         }
        
 //une methode to string qui nous permet de realiser un joli display pour le mode cli
          /**
           * Renvoie une description textuelle de l'image (utilisée par le mode console).
           *
           * @return le texte décrivant le fichier et ses métadonnées
           */
          @Override
         
public String toString() {
    StringBuilder sb = new StringBuilder();

    sb.append("Fichier       : ").append(getFileName()).append("\n");
    sb.append("Chemin        : ").append(path).append("\n");
    sb.append("Format        : ").append(format).append("\n");
    sb.append("Taille        : ").append(getFormattedSize()).append("\n");
    sb.append("Modifié le    : ").append(dateModification).append("\n");
    sb.append("\n");

    if (metadata != null) {
        sb.append(metadata);
    } else {
        sb.append("(aucune métadonnée extraite)\n");
    }

    return sb.toString();
    
  //les methodes hashCode et equals pour la comparaison 
}
          
           /**
            * Compare cette image à un autre objet.
            *
            * @param obj l'objet à comparer
            * @return true si les deux images ont les mêmes attributs, false sinon
            */
           @Override
        public boolean equals(Object obj) {

            if (this == obj) {
             return true;
            }

            if (obj == null) {
              return false;
            }

            if (!(obj instanceof ImageFile)) {
             return false;
           }

            ImageFile image = (ImageFile) obj;

           return path.equals(image.path)
               && format.equals(image.format)  && size == image.size && dateModification.equals(image.dateModification)  && (metadata == null
                ? image.metadata == null
                : metadata.equals(image.metadata));
            }
          
          
        /**
         * Calcule le code de hachage de l'image, cohérent avec equals.
         *
         * @return le code de hachage
         */
        @Override
        public int hashCode() {
         return java.util.Objects.hash(
        path, format, size, dateModification, metadata
       );
}
             
         
        }