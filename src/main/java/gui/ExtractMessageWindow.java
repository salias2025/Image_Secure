
package gui;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import steganography.Steganography;
import gui.components.AppHeader;
import gui.components.ImageIcon;
import gui.components.ButtonApp;
import model.ImageFile;

/**
 * Fenêtre permettant d'extraire un message caché dans une image PNG.
 * Elle affiche l'image à analyser, le résultat de l'extraction
 * ainsi que le statut de l'opération.
 *
 * @version 1.0
 * @author HAMMOUTENE Saliha, REBAH Katia
 */
public class ExtractMessageWindow extends JFrame {

    /**
     * Couleur principale utilisée dans l'interface.
     */
	private static final Color BORDEAUX_CLAIR = new Color(165, 83, 107);

    /**
     * Couleur de fond de la fenêtre.
     */
	private static final Color BLANC_CASSE = new Color(250, 248, 247);

    /**
     * Couleur utilisée pour les bordures des composants.
     */
	private static final Color GRIS_ROSE = new Color(232, 226, 227);

    /**
     * Police utilisée dans l'interface graphique.
     */
    private static final String POLICE = "Segoe UI";

    /**
     * Image sur laquelle l'extraction du message sera effectuée.
     */
    private ImageFile image;

    /**
     * Zone de texte contenant le message extrait ou le résultat de l'opération.
     */
    private JTextArea resultat;

    /**
     * Indicateur visuel représentant l'état de l'extraction.
     */
    private JLabel indicateur;

    /**
     * Texte indiquant le statut de l'extraction.
     */
    private JLabel texteStatut;

    /**
     * Construit la fenêtre d'extraction d'un message caché.
     * Initialise les composants graphiques et les boutons d'action.
     *
     * @param image image à analyser pour extraire un éventuel message
     */
    public ExtractMessageWindow(ImageFile image) {

    	 this.image = image;

        setTitle("ImageSecure - Extraire un message");
        setSize(950, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BLANC_CASSE);


        /**
         * Ajout de l'en-tête de la fenêtre.
         */
        add(new AppHeader("Extraire un message"), BorderLayout.NORTH);


        /**
         * Création du panneau contenant le contenu principal.
         */
        JPanel contenu = new JPanel(new BorderLayout(20, 15));
        contenu.setBackground(BLANC_CASSE);
        contenu.setBorder(new EmptyBorder(20, 25, 20, 25));


        /**
         * Création de la zone centrale divisée en deux panneaux.
         */
        JPanel centre = new JPanel(new GridLayout(1, 2, 20, 0));
        centre.setBackground(BLANC_CASSE);


        /**
         * Création du panneau affichant l'image à analyser.
         */
        JPanel panneauImage = new JPanel(new BorderLayout(0, 12));
        panneauImage.setBackground(Color.WHITE);
        panneauImage.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GRIS_ROSE),
            new EmptyBorder(15, 15, 15, 15)
        ));


        JLabel titreImage = new JLabel("Image à analyser");
        titreImage.setFont(new Font(POLICE, Font.BOLD, 16));
        titreImage.setForeground( BORDEAUX_CLAIR);

        /**
         * Affichage du nom de l'image analysée sous le titre.
         */
        JLabel nomImage = new JLabel(image.getFileName());
        nomImage.setFont(new Font(POLICE, Font.PLAIN, 13));
        nomImage.setForeground(Color.DARK_GRAY);
        nomImage.setToolTipText(image.getPath().toString());

        JPanel enteteImage = new JPanel(new GridLayout(2, 1, 0, 2));
        enteteImage.setBackground(Color.WHITE);
        enteteImage.add(titreImage);
        enteteImage.add(nomImage);
        panneauImage.add(enteteImage, BorderLayout.NORTH);


        JPanel zoneImage = new JPanel(new BorderLayout());
        zoneImage.setBackground(new Color(248, 250, 253));
        zoneImage.setBorder(BorderFactory.createLineBorder(GRIS_ROSE));


        /**
         * Chargement et affichage de l'aperçu de l'image.
         * Une icône par défaut est utilisée si l'image est illisible.
         */
        JLabel placeholder = new JLabel("", SwingConstants.CENTER);
        javax.swing.ImageIcon apercuImage = gui.components.ImageLoader.charger(image, 380, 380);
        if (apercuImage != null) {
            placeholder.setIcon(apercuImage);
        } else {
            placeholder.setIcon(new ImageIcon());
        }


        zoneImage.add(placeholder, BorderLayout.CENTER);
        panneauImage.add(zoneImage, BorderLayout.CENTER);


        /**
         * Création du panneau affichant le résultat de l'extraction.
         */
        JPanel panneauResultat = new JPanel(new BorderLayout(0, 12));
        panneauResultat.setBackground(Color.WHITE);
        panneauResultat.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GRIS_ROSE),
            new EmptyBorder(15, 15, 15, 15)
        ));


        JLabel titreResultat = new JLabel("Message extrait");
        titreResultat.setFont(new Font(POLICE, Font.BOLD, 16));
        titreResultat.setForeground( BORDEAUX_CLAIR);
        panneauResultat.add(titreResultat, BorderLayout.NORTH);


        JPanel contenuResultat = new JPanel(new BorderLayout(0, 12));
        contenuResultat.setBackground(Color.WHITE);
        JLabel instruction = new JLabel(
            "Le message récupéré apparaîtra ci-dessous :"
        );


        instruction.setFont(new Font(POLICE, Font.PLAIN, 13));
        instruction.setForeground(Color.DARK_GRAY);


        /**
         * Zone de texte destinée à afficher le message extrait.
         */
         resultat = new JTextArea();
        resultat.setFont(new Font(POLICE, Font.PLAIN, 14));
        resultat.setLineWrap(true);
        resultat.setWrapStyleWord(true);
        resultat.setEditable(false);
        resultat.setBackground(new Color(248, 250, 253));
        resultat.setBorder(new EmptyBorder(10, 10, 10, 10));
        resultat.setText("Aucun message extrait pour le moment.");


        JScrollPane zoneResultat = new JScrollPane(resultat);
        zoneResultat.setBorder(BorderFactory.createLineBorder(GRIS_ROSE));


        /**
         * Création de la zone indiquant le statut de l'extraction.
         */
        JPanel statut = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 5, 0)
        );


        statut.setBackground(Color.WHITE);


        indicateur = new JLabel("●");
        indicateur.setForeground(new Color(180, 180, 180));
        texteStatut = new JLabel("En attente d'une extraction");
        texteStatut.setFont(new Font(POLICE, Font.PLAIN, 12));
        texteStatut.setForeground(Color.GRAY);


        statut.add(indicateur);
        statut.add(texteStatut);
        contenuResultat.add(instruction, BorderLayout.NORTH);
        contenuResultat.add(zoneResultat, BorderLayout.CENTER);
        contenuResultat.add(statut, BorderLayout.SOUTH);
        panneauResultat.add(contenuResultat, BorderLayout.CENTER);
        centre.add(panneauImage);
        centre.add(panneauResultat);

        contenu.add(centre, BorderLayout.CENTER);
        add(contenu, BorderLayout.CENTER);


        /**
         * Création du panneau inférieur contenant les boutons d'action.
         */
        JPanel pied = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 12, 12)
        );

         pied.setBackground(BLANC_CASSE);

        ButtonApp annuler = new ButtonApp(
            "Annuler", ButtonApp.SECONDAIRE
        );


        ButtonApp extraire = new ButtonApp(
            "Extraire le message", ButtonApp.PRINCIPAL
        );


        annuler.addActionListener(new EcouteurAnnuler());
        extraire.addActionListener(new EcouteurExtraire());
        pied.add(annuler);
        pied.add(extraire);
        add(pied, BorderLayout.SOUTH);

    }

    /**
     * Classe interne gérant le clic sur le bouton « Annuler ».
     * Elle permet de fermer la fenêtre d'extraction.
     */
    private class EcouteurAnnuler implements ActionListener {
        @Override

        /**
         * Ferme la fenêtre d'extraction.
         *
         * @param e événement déclenché par le clic sur le bouton
         */
        public void actionPerformed(ActionEvent e) {
            dispose();
        }

    }

    /**
     * Classe interne gérant le clic sur le bouton « Extraire le message ».
     * Elle vérifie le format de l'image, lance l'extraction
     * et affiche le résultat ou un message d'échec.
     */
    private class EcouteurExtraire implements ActionListener {

        @Override

        /**
         * Effectue l'extraction du message caché dans l'image.
         * Vérifie d'abord que l'image est au format PNG,
         * puis traite les éventuelles erreurs d'extraction.
         *
         * @param e événement déclenché par le clic sur le bouton
         */
        public void actionPerformed(ActionEvent e) {

            /**
             * Vérification du format de l'image :
             * seules les images PNG sont acceptées.
             */
            if (!"PNG".equalsIgnoreCase(image.getFormat())) {
                afficherEchec("Aucun message : seules les images PNG peuvent contenir un message.");
                return;
            }

            try {

                Steganography steganographie = new Steganography();
                String message = steganographie.extraireMessage(image);

                /**
                 * Mise à jour de l'interface après une extraction réussie.
                 */
                resultat.setText(message);
                indicateur.setForeground(new Color(40, 160, 70));
                texteStatut.setText("Message trouvé (" + message.length() + " caractère(s))");

            } catch (IllegalArgumentException ex) {

                /**
                 * Affichage d'un échec lorsqu'aucun message valide
                 * n'est trouvé dans l'image.
                 */
                afficherEchec("Aucun message trouvé dans cette image.");

            } catch (RuntimeException ex) {
                /**
                 * Affichage d'une erreur technique survenue pendant
                 * la lecture du fichier ou l'extraction.
                 */
                afficherEchec("Erreur lors de l'extraction : " + ex.getMessage());

            }
        }
    }


    /**
     * Affiche un message d'échec dans la zone de résultat
     * et met à jour le statut de l'extraction.
     *
     * @param texte texte décrivant l'échec rencontré
     */
    private void afficherEchec(String texte) {
        resultat.setText(texte);
        indicateur.setForeground(new Color(200, 50, 50));
        texteStatut.setText(texte);

    }

}
