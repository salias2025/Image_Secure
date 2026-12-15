package metadata;

import model.ImageMetadata;
import model.ImageFile;


//une interface  qui fait appelle a la methode extraire 

public interface MetadataExtractor {
    public ImageMetadata extraire(ImageFile image);

    
}
