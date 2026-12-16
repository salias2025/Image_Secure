package metadata;

import model.ImageMetadata;
import model.ImageFile;

/**
 * Interface commune à tous les extracteurs de métadonnées d'images.
 *
 * @version 1.0
 * @author HAMMOUTENE Saliha, REBAH Katia
 */
//une interface  qui fait appelle a la methode extraire 

public interface MetadataExtractor {
    /**
     * Extrait les métadonnées d'une image.
     *
     * @param image l'image à analyser
     * @return les métadonnées extraites
     */
    public ImageMetadata extraire(ImageFile image);

    
}