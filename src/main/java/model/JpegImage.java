package model;

import java.nio.file.Path;
import java.time.LocalDateTime;


/**
 * Sous-classe de {@link ImageFile} qui représente une image au format JPEG.
 *
 * @version 1.0
 * @author HAMMOUTENE Saliha, REBAH Katia
 */
//sous classe de la Classe ImageFile qui represente une image JPEG 
public class JpegImage extends ImageFile{
     /**
      * Construit une image JPEG à partir de tous ses attributs.
      *
      * @param path             chemin du fichier
      * @param format           format de l'image
      * @param size             taille du fichier en octets
      * @param dateModification date de dernière modification
      * @param metadata         métadonnées de l'image (peut être null)
      */
     public  JpegImage(Path path,String format , long size,LocalDateTime dateModification, ImageMetadata metadata){
        super( path, format ,  size,dateModification,  metadata);
     }
     /**
      * Construit une image JPEG à partir de son seul chemin.
      *
      * @param path chemin du fichier
      */
     public JpegImage(Path path){
      super(path);
     }
}