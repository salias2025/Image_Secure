package model;

import java.time.LocalDateTime;

/**
 * Représente les métadonnées d'une image : dimensions, présence d'un canal alpha,
 * informations sur l'appareil photo, date de prise de vue et position GPS.
 *
 * @version 1.0
 * @author HAMMOUTENE Saliha, REBAH Katia
 */
//les metadonnees son representees dans une classe a part 

public class ImageMetadata {
    private int largeur;
    private int hauteur;
    private boolean hasAlpha;
    private String marqueAppareil;
    private String modelAppareil;
    private LocalDateTime datePriseVue;
    private double latitude;
    private  double longitude;

    
    /**
     * Construit des métadonnées à partir de toutes leurs valeurs.
     *
     * @param largeur        largeur de l'image en pixels
     * @param hauteur        hauteur de l'image en pixels
     * @param hasAlpha       true si l'image possède un canal alpha
     * @param marqueAppareil marque de l'appareil photo (peut être null)
     * @param modelAppareil  modèle de l'appareil photo (peut être null)
     * @param datePriseVue   date de prise de vue (peut être null)
     * @param latitude       latitude GPS (0 si absente)
     * @param longitude      longitude GPS (0 si absente)
     */
    //constructeur 
    public ImageMetadata( int largeur, int hauteur, boolean hasAlpha,String marqueAppareil,String modelAppareil,
     LocalDateTime datePriseVue,double latitude,double longitude){
        this.largeur=largeur;
        this.hauteur=hauteur;
        this.hasAlpha=hasAlpha;
        this.marqueAppareil=marqueAppareil;
        this.modelAppareil=modelAppareil;
        this.datePriseVue=datePriseVue;
        this.latitude=latitude;
        this.longitude=longitude;
         }
//getters et setters selon le besoin 
         /**
          * Renvoie la largeur de l'image.
          *
          * @return la largeur en pixels
          */
         public int getLargeur(){
            return largeur;
         }
         /**
          * Renvoie la hauteur de l'image.
          *
          * @return la hauteur en pixels
          */
         public int getHauteur(){
            return hauteur;
         }
         /**
          * Indique si l'image possède un canal alpha (transparence).
          *
          * @return true si le canal alpha est présent
          */
         public boolean hasAlpha(){
            return hasAlpha;
         }
         /**
          * Renvoie la marque de l'appareil photo.
          *
          * @return la marque, ou null si inconnue
          */
         public String getMarqueAppareil(){
            return marqueAppareil;
         }
         /**
          * Renvoie le modèle de l'appareil photo.
          *
          * @return le modèle, ou null s'il est inconnu
          */
         public String getModelAppareil(){
            return modelAppareil;
         }
         /**
          * Renvoie la date de prise de vue.
          *
          * @return la date de prise de vue, ou null si inconnue
          */
         public LocalDateTime getDatePriseVue(){
            return datePriseVue;
         }
         /**
          * Renvoie la latitude GPS.
          *
          * @return la latitude (0 si absente)
          */
         public double getLatitude(){
            return latitude;
         }
         /**
          * Renvoie la longitude GPS.
          *
          * @return la longitude (0 si absente)
          */
         public double getLongitude(){
            return longitude;
         }

         /**
          * Modifie la largeur de l'image.
          *
          * @param largeur la nouvelle largeur en pixels
          */
         public void setLargeur(int largeur) {
            this.largeur = largeur;
         }

        /**
         * Modifie la hauteur de l'image.
         *
         * @param hauteur la nouvelle hauteur en pixels
         */
        public void setHauteur(int hauteur) {
          this.hauteur = hauteur;
        }

       /**
        * Modifie l'indicateur de présence du canal alpha.
        *
        * @param hasAlpha true si l'image possède un canal alpha
        */
       public void setHasAlpha(boolean hasAlpha) {
         this.hasAlpha = hasAlpha;
       }

      /**
       * Modifie la marque de l'appareil photo.
       *
       * @param marqueAppareil la nouvelle marque
       */
      public void setMarqueAppareil(String marqueAppareil) {
        this.marqueAppareil = marqueAppareil;
       }

     /**
      * Modifie le modèle de l'appareil photo.
      *
      * @param modelAppareil le nouveau modèle
      */
     public void setModelAppareil(String modelAppareil) {
       this.modelAppareil = modelAppareil;
    }

    /**
     * Modifie la date de prise de vue.
     *
     * @param datePriseVue la nouvelle date de prise de vue
     */
    public void setDatePriseVue(LocalDateTime datePriseVue) {
       this.datePriseVue = datePriseVue;
     }

   /**
    * Modifie la position GPS.
    *
    * @param latitude  la nouvelle latitude
    * @param longitude la nouvelle longitude
    */
   public void setPositionGps(double latitude ,double longitude){
    this.latitude=latitude;
    this.longitude=longitude;
   }
   /**
    * Indique si une position GPS est disponible.
    *
    * @return true si la latitude et la longitude sont différentes de 0
    */
   public boolean hasGps(){
            return latitude != 0 && longitude != 0;
   }
   
   
   /**
    * Renvoie une description textuelle des métadonnées
    * (appelée par la méthode toString de {@link ImageFile}).
    *
    * @return le texte décrivant les métadonnées
    */
   //un to string qui sera appelle par la methode toString de la classe ImageFile 
   @Override
public String toString() {
    StringBuilder sb = new StringBuilder();

    sb.append("Caractéristiques :\n");
    sb.append("  Dimensions  : ").append(largeur).append(" x ").append(hauteur).append(" px\n");
    sb.append("  Canal alpha : ").append(hasAlpha ? "oui" : "non").append("\n");
    sb.append("\n");

    sb.append("Appareil photo :\n");
    sb.append("  Marque      : ").append(marqueAppareil != null ? marqueAppareil : "—").append("\n");
    sb.append("  Modèle      : ").append(modelAppareil != null ? modelAppareil : "—").append("\n");
    sb.append("  Date prise  : ").append(datePriseVue != null ? datePriseVue : "—").append("\n");
    sb.append("\n");

    sb.append("Géolocalisation :\n");
    if (hasGps()) {
        sb.append("  Latitude    : ").append(latitude).append("\n");
        sb.append("  Longitude   : ").append(longitude).append("\n");
    } else {
        sb.append("  Aucune donnée GPS disponible\n");
    }

    return sb.toString();
}
    

         
}