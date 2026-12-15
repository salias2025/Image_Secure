package model ;

import java.nio.file.Path;
import java.time.LocalDateTime;

//sous classe de la Classe ImageFile qui represente une image PNG
public class PngImage  extends  ImageFile{
       public PngImage(Path path,String format , long size,LocalDateTime dateModification, ImageMetadata metadata){
                 super( path,format ,  size, dateModification, metadata);
       }

       public PngImage(Path path){
              super(path);
       }
}