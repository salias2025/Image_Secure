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
public class ExtractMessageWindow extends JFrame {


	private static final Color BORDEAUX_CLAIR = new Color(165, 83, 107);
	private static final Color BLANC_CASSE = new Color(250, 248, 247);
	private static final Color GRIS_ROSE = new Color(232, 226, 227);
    private static final String POLICE = "Segoe UI";

   
    private ImageFile image;
    private JTextArea resultat;
    private JLabel indicateur;
    private JLabel texteStatut;



    public ExtractMessageWindow(ImageFile image) {

    	 this.image = image;



        setTitle("ImageSecure - Extraire un message");
        setSize(950, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BLANC_CASSE);


        // En-tête

        add(new AppHeader("Extraire un message"), BorderLayout.NORTH);



        // Contenu principal

        JPanel contenu = new JPanel(new BorderLayout(20, 15));
        contenu.setBackground(BLANC_CASSE);
        contenu.setBorder(new EmptyBorder(20, 25, 20, 25));



        // Zone centrale

        JPanel centre = new JPanel(new GridLayout(1, 2, 20, 0));
        centre.setBackground(BLANC_CASSE);



        // Panneau de l'image

        JPanel panneauImage = new JPanel(new BorderLayout(0, 12));
        panneauImage.setBackground(Color.WHITE);
        panneauImage.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GRIS_ROSE),
            new EmptyBorder(15, 15, 15, 15)
        ));


        JLabel titreImage = new JLabel("Image à analyser");
        titreImage.setFont(new Font(POLICE, Font.BOLD, 16));
        titreImage.setForeground( BORDEAUX_CLAIR);

     // Nom de l'image analysée, affiché sous le titre

        JLabel nomImage = new JLabel(image.getFileName());
        nomImage.setFont(new Font(POLICE, Font.PLAIN, 13));
        nomImage.setForeground(Color.DARK_GRAY);
        nomImage.setToolTipText(image.getPath().toString()); // chemin complet au survol



        JPanel enteteImage = new JPanel(new GridLayout(2, 1, 0, 2));
        enteteImage.setBackground(Color.WHITE);
        enteteImage.add(titreImage);
        enteteImage.add(nomImage);
        panneauImage.add(enteteImage, BorderLayout.NORTH);



        JPanel zoneImage = new JPanel(new BorderLayout());
        zoneImage.setBackground(new Color(248, 250, 253));
        zoneImage.setBorder(BorderFactory.createLineBorder(GRIS_ROSE));



        JLabel placeholder = new JLabel("", SwingConstants.CENTER);
        javax.swing.ImageIcon apercuImage = gui.components.ImageLoader.charger(image, 380, 380);
        if (apercuImage != null) {
            placeholder.setIcon(apercuImage);
        } else {
            placeholder.setIcon(new ImageIcon()); // ton icône par défaut si l'image est illisible
        }



        zoneImage.add(placeholder, BorderLayout.CENTER);
        panneauImage.add(zoneImage, BorderLayout.CENTER);



        // Panneau du résultat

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


        // Statut de l'extraction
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



        // Boutons en bas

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

    

 // Classe interne : bouton "Annuler"

    private class EcouteurAnnuler implements ActionListener {
        @Override

        public void actionPerformed(ActionEvent e) {
            dispose();
        }

    }

    

 // Classe interne : bouton "Extraire le message"

    private class EcouteurExtraire implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            // Vérification : l'extraction n'a de sens que sur un PNG

            if (!"PNG".equalsIgnoreCase(image.getFormat())) {
                afficherEchec("Aucun message : seules les images PNG peuvent contenir un message.");
                return;
            }

            try {

                Steganography steganographie = new Steganography();
                String message = steganographie.extraireMessage(image);

                // Succès

                resultat.setText(message);
                indicateur.setForeground(new Color(40, 160, 70));
                texteStatut.setText("Message trouvé (" + message.length() + " caractère(s))");

            } catch (IllegalArgumentException ex) {

                // Aucun message valide dans l'image

                afficherEchec("Aucun message trouvé dans cette image.");

            } catch (RuntimeException ex) {
                // Problème technique (lecture du fichier)
                afficherEchec("Erreur lors de l'extraction : " + ex.getMessage());

            }
        }
    }



    // Affiche un échec dans la zone de résultat et dans le statut

    private void afficherEchec(String texte) {
        resultat.setText(texte);
        indicateur.setForeground(new Color(200, 50, 50));
        texteStatut.setText(texte);

    }

}

