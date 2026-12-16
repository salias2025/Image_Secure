package model ;

import java.nio.file.Path;
import java.time.LocalDateTime;

/**
 * Sous-classe de {@link ImageFile} qui représente une image au format PNG.
 *
 * @version 1.0
 * @author HAMMOUTENE Saliha, REBAH Katia
 */
//sous classe de la Classe ImageFile qui represente une image PNG
public class PngImage  extends  ImageFile{
       /**
        * Construit une image PNG à partir de tous ses attributs.
        *
        * @param path             chemin du fichier
        * @param format           format de l'image
        * @param size             taille du fichier en octets
        * @param dateModification date de dernière modification
        * @param metadata         métadonnées de l'image (peut être null)
        */
       public PngImage(Path path,String format , long size,LocalDateTime dateModification, ImageMetadata metadata){
                 super( path,format ,  size, dateModification, metadata);
       }

       /**
        * Construit une image PNG à partir de son seul chemin.
        *
        * @param path chemin du fichier
        */
       public PngImage(Path path){
              super(path);
       }
}