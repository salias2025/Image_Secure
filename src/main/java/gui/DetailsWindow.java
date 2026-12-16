
package gui;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import gui.components.AppHeader;
import gui.components.ImageIcon;
import gui.components.ButtonApp;
import java.time.format.DateTimeFormatter;
import metadata.ExtractorFactory;
import metadata.MetadataExtractor;
import model.ImageFile;
import model.ImageMetadata;

/**
 * Fenêtre affichant les détails d'une image sélectionnée,
 * son aperçu, ses informations générales et ses métadonnées.
 *
 * @version 1.0
 * @author HAMMOUTENE Saliha, REBAH Katia
 */
public class DetailsWindow extends JFrame {

    /**
     * Couleurs utilisées dans l'interface de la fenêtre.
     */
    private static final Color BORDEAUX_CLAIR = new Color(165, 83, 107);
    private static final Color BLANC_CASSE = new Color(250, 248, 247);
    private static final Color GRIS_ROSE = new Color(232, 226, 227);

    /**
     * Police utilisée dans l'interface graphique.
     */
    private static final String POLICE = "Segoe UI";

    /**
     * Image dont les informations sont affichées.
     */
    private ImageFile image;

    /**
     * Métadonnées extraites de l'image.
     */
    private ImageMetadata metadata;

    /**
     * Fenêtre principale de l'application.
     */
    private MainWindow principale;

    /**
     * Construit la fenêtre des détails d'une image.
     *
     * @param image image dont les détails doivent être affichés
     * @param principale fenêtre principale de l'application
     */
    public DetailsWindow(ImageFile image, MainWindow principale) {
             this.image = image;
             this.principale = principale;


        setTitle("ImageSecure - Détails de l'image");
        setSize(950, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BLANC_CASSE);


        /**
         * Ajout de l'en-tête de la fenêtre.
         */
       add(new AppHeader("Détails de l'image"), BorderLayout.NORTH);

        /**
         * Création du panneau contenant le contenu principal.
         */
       JPanel contenu = new JPanel(new BorderLayout(20, 15));
       contenu.setBackground(BLANC_CASSE);
       contenu.setBorder(new EmptyBorder(20, 25, 20, 25));


        /**
         * Création de la zone centrale divisée en deux parties.
         */
        JPanel centre = new JPanel(new GridLayout(1, 2, 20, 0));
        centre.setBackground(BLANC_CASSE);

        /**
         * Création de la zone d'aperçu de l'image.
         */
        JPanel apercu = new JPanel(new BorderLayout(0, 12));
        apercu.setBackground(Color.WHITE);
        apercu.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(GRIS_ROSE),
            new EmptyBorder(15, 15, 15, 15)
        ));

        JLabel titreApercu = new JLabel("Aperçu de l'image");
        titreApercu.setFont(new Font(POLICE, Font.BOLD, 16));
        titreApercu.setForeground(BORDEAUX_CLAIR);
        apercu.add(titreApercu, BorderLayout.NORTH);
        JPanel zoneApercu = new JPanel(new BorderLayout());
        zoneApercu.setBackground(Color.WHITE);
        zoneApercu.setBorder(BorderFactory.createLineBorder(GRIS_ROSE));
        JLabel placeholder = new JLabel("", SwingConstants.CENTER);
        javax.swing.ImageIcon apercuImage = gui.components.ImageLoader.charger(image, 380, 380);


        if (apercuImage != null) {
            placeholder.setIcon(apercuImage);
        } else {
            placeholder.setIcon(new ImageIcon());
        }

        zoneApercu.add(placeholder, BorderLayout.CENTER);
        apercu.add(zoneApercu, BorderLayout.CENTER);


        /**
         * Création du panneau contenant les informations de l'image.
         */
        JPanel informationsPanel = new JPanel(new BorderLayout(0, 12));
        informationsPanel.setBackground(Color.WHITE);
        informationsPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GRIS_ROSE),
            new EmptyBorder(15, 15, 15, 15)
        ));

        JLabel titreInformations = new JLabel("Informations générales");
        titreInformations.setFont(new Font(POLICE, Font.BOLD, 16));
        titreInformations.setForeground(BORDEAUX_CLAIR);
        JPanel informations = new JPanel();
        informations.setBackground(Color.WHITE);
        informations.setLayout(new BoxLayout(informations, BoxLayout.Y_AXIS));
        informations.setBorder(new EmptyBorder(10, 5, 10, 5));
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        /**
         * Récupération des informations générales de l'image.
         */
        String[][] donnees = {

                {"Nom du fichier", image.getFileName()},
                {"Chemin", image.getPath().toString()},
                {"Format", image.getFormat()},
                {"Taille", image.getFormattedSize()},
                {"Date de modification", image.getDateModification().format(fmt)}
        };

        /**
         * Affichage des informations générales sous forme de lignes.
         */
        for (String[] donnee : donnees) {

            JLabel labelTitre = new JLabel(donnee[0]);
            labelTitre.setFont(new Font(POLICE, Font.BOLD, 13));
            labelTitre.setForeground(BORDEAUX_CLAIR);
            JLabel labelValeur = new JLabel(donnee[1]);
            labelValeur.setFont(new Font(POLICE, Font.PLAIN, 13));
            labelValeur.setForeground(Color.DARK_GRAY);
            JPanel ligne = new JPanel();
            ligne.setLayout(new BoxLayout(ligne, BoxLayout.Y_AXIS));
            ligne.setBackground(Color.WHITE);
            ligne.setBorder(new EmptyBorder(0, 0, 12, 0));
            ligne.add(labelTitre);
            ligne.add(Box.createVerticalStrut(5));
            ligne.add(labelValeur);
            informations.add(ligne);

        }


        /**
         * Création du titre de la section des métadonnées.
         */
        JLabel titreMetadonnees = new JLabel("Métadonnées de l'image");
        titreMetadonnees.setFont(new Font(POLICE, Font.BOLD, 16));
        titreMetadonnees.setForeground(BORDEAUX_CLAIR);
        titreMetadonnees.setBorder(new EmptyBorder(10, 0, 12, 0));
        informations.add(titreMetadonnees);


        /**
         * Extraction des métadonnées à l'aide de la fabrique,
         * qui sélectionne l'extracteur adapté au format de l'image.
         */
        ImageMetadata m = null;
        try {
            MetadataExtractor extracteur = new ExtractorFactory().creer(image);

            if (extracteur != null) {
                m = extracteur.extraire(image);
            }
        } catch (RuntimeException e) {
            System.out.println("Métadonnées illisibles : " + e.getMessage());

        }

        this.metadata = m;

        /**
         * Préparation des métadonnées à afficher.
         * Si aucune métadonnée n'est disponible, un message l'indique.
         */
        String[][] metadonnees;
        if (m == null) {
            metadonnees = new String[][] { {"Métadonnées", "Indisponibles"} };
        } else {
            metadonnees = new String[][] {
                {"Largeur", m.getLargeur() + " pixels"},
                {"Hauteur", m.getHauteur() + " pixels"},
                {"Transparence (Alpha)", m.hasAlpha() ? "Oui" : "Non"},
                {"Marque de l'appareil", m.getMarqueAppareil() != null ? m.getMarqueAppareil() : "—"},
                {"Modèle de l'appareil", m.getModelAppareil() != null ? m.getModelAppareil() : "—"},
                {"Date de prise de vue", m.getDatePriseVue() != null ? m.getDatePriseVue().format(fmt) : "—"},
                {"Latitude", m.hasGps() ? String.valueOf(m.getLatitude()) : "—"},
                {"Longitude", m.hasGps() ? String.valueOf(m.getLongitude()) : "—"}

            };
        }

        /**
         * Affichage des métadonnées sous forme de lignes.
         */
        for (String[] donnee : metadonnees) {

            JLabel labelTitre = new JLabel(donnee[0]);
            labelTitre.setFont(new Font(POLICE, Font.BOLD, 13));
            labelTitre.setForeground(BORDEAUX_CLAIR);
            JLabel labelValeur = new JLabel(donnee[1]);
            labelValeur.setFont(new Font(POLICE, Font.PLAIN, 13));
            labelValeur.setForeground(Color.DARK_GRAY);
            JPanel ligne = new JPanel();
            ligne.setLayout(new BoxLayout(ligne, BoxLayout.Y_AXIS));
            ligne.setBackground(Color.WHITE);
            ligne.setBorder(new EmptyBorder(0, 0, 12, 0));
            ligne.add(labelTitre);
            ligne.add(Box.createVerticalStrut(5));
            ligne.add(labelValeur);
            informations.add(ligne);
        }

        informationsPanel.add(titreInformations, BorderLayout.NORTH);
        informationsPanel.add(new JScrollPane(informations), BorderLayout.CENTER);
        centre.add(apercu);
        centre.add(informationsPanel);
        contenu.add(centre, BorderLayout.CENTER);
        add(contenu, BorderLayout.CENTER);

        /**
         * Création du panneau inférieur contenant les boutons d'action.
         */
        JPanel pied = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 12, 12)
        );

        pied.setBackground(BLANC_CASSE);
        ButtonApp retour = new ButtonApp(
            "Retour", ButtonApp.SECONDAIRE
        );

        ButtonApp cacher = new ButtonApp(
            "Cacher un message", ButtonApp.PRINCIPAL
        );
        ButtonApp extraire = new ButtonApp(
            "Extraire un message", ButtonApp.PRINCIPAL
        );

        retour.addActionListener(new EcouteurRetour());
        cacher.addActionListener(new EcouteurCacher());
        extraire.addActionListener(new EcouteurExtraire());
        pied.add(retour);
        pied.add(cacher);
        pied.add(extraire);
        add(pied, BorderLayout.SOUTH);

    }

    /**
     * Classe interne gérant le clic sur le bouton « Retour ».
     * Elle ferme la fenêtre des détails.
     */
    private class EcouteurRetour implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            dispose();
        }
    }

    /**
     * Classe interne gérant le clic sur le bouton « Cacher un message ».
     * Elle vérifie les conditions nécessaires avant d'ouvrir
     * la fenêtre de dissimulation.
     */
    private class EcouteurCacher implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            /**
             * Vérification : seul le format PNG est accepté.
             */
            if (!"PNG".equalsIgnoreCase(image.getFormat())) {
                erreur("La dissimulation n'est possible que sur les images PNG avec canal alpha.");
                return;
            }

            /**
             * Vérification : l'image PNG doit posséder un canal alpha.
             */
            if (metadata == null || !metadata.hasAlpha()) {

                erreur("Cette image PNG n'a pas de canal alpha, elle ne peut pas contenir de message.");

                return;
            }
            new HideMessageWindow(image, principale).setVisible(true);
        }
    }


    /**
     * Classe interne gérant le clic sur le bouton « Extraire un message ».
     * Elle ouvre la fenêtre permettant d'extraire un message caché.
     */
    private class EcouteurExtraire implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {

            /**
             * Aucune vérification préalable n'est effectuée ici.
             * La fenêtre d'extraction affiche un message si aucun
             * message caché n'est trouvé.
             */
            new ExtractMessageWindow(image).setVisible(true);
        }

    }

    /**
     * Affiche une boîte de dialogue signalant une erreur.
     *
     * @param message message d'erreur à afficher
     */
    private void erreur(String message) {
        JOptionPane.showMessageDialog(this, message, "Opération impossible", JOptionPane.ERROR_MESSAGE);

    }

}
