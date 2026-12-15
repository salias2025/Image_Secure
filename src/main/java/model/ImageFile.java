package model;

import scanner.ImageFileFilter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.nio.file.attribute.FileTime;

// la classe ImageFile qui representra le fichier image 
public class ImageFile{
   private Path path;
   private String format ;
   private long size;
   private  LocalDateTime dateModification;
   private ImageMetadata metadata;

   //constrcuteur avec touts les attributs 
   public  ImageFile(Path path,String format , long size,LocalDateTime dateModification, ImageMetadata metadata){
           this.path=path;
           this.format=format;
           this.size=size;
           this.dateModification=dateModification;
           this.metadata=metadata;

        }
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

        public void setMetadata(ImageMetadata metadata) {
            this.metadata = metadata;
        }
        public Path getPath(){
                  return path;
        }
        public String getFormat(){
                  return format;
        }
        public long getSize(){
                  return size;
        }
        public LocalDateTime getDateModification(){
                  return dateModification;
        }
        public ImageMetadata getMetadata(){
                  return metadata;
        }

        public boolean hasMetadata(){
            if (metadata!=null){
                return true;
            }else {
                return  false;
            }
        }
        public String getFileName() {
          return path.getFileName().toString();
        }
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
          
          
        @Override
        public int hashCode() {
         return java.util.Objects.hash(
        path, format, size, dateModification, metadata
       );
}
             
         
        }