
package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.FlowLayout;


import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;


import gui.components.AppHeader;
import gui.components.ButtonApp;
import gui.components.ImageIcon;
import gui.components.LockIcon;
import gui.components.FolderIcon;


import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import model.ImageFile;
import scanner.ImageScanner;
import steganography.History;

/**
 * Fenêtre principale de l'application ImageSecure.
 * Elle permet de sélectionner un dossier, de scanner les images,
 * d'afficher les résultats et d'accéder aux détails des images
 * ainsi qu'à l'historique des images contenant un message caché.
 *
 * @version 1.0
 * @author HAMMOUTENE Saliha, REBAH Katia
 */
public class MainWindow extends JFrame {


	
	/**
	 * Couleur principale de l'application.
	 */
	private static final Color BORDEAUX = new Color(132, 45, 67);

	/**
	 * Couleur bordeaux claire utilisée dans l'interface.
	 */
	private static final Color BORDEAUX_CLAIR = new Color(165, 83, 107);

	/**
	 * Couleur rose poudré utilisée pour la sélection des lignes.
	 */
	private static final Color ROSE_POUDRE = new Color(240, 223, 226);

	/**
	 * Couleur de fond de l'application.
	 */
	private static final Color BLANC_CASSE = new Color(250, 248, 247);

	/**
	 * Couleur des bordures des composants.
	 */
	private static final Color GRIS_ROSE = new Color(232, 226, 227);



    /**
     * Champ de texte contenant le chemin du dossier sélectionné.
     */
    private JTextField txtDossier;

    /**
     * Bouton permettant de parcourir le dossier.
     */
    private JButton btnParcourir;

    /**
     * Panneau contenant la liste des images trouvées.
     */
    private JPanel panelGrille;

    /**
     * Étiquette affichant le statut des opérations.
     */
    private JLabel lblStatut;
    
    /**
     * Format utilisé pour afficher les dates de modification des images.
     */
    private static final DateTimeFormatter FORMAT_DATE =
    	    DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    /**
     * Scanner chargé de rechercher les images dans un dossier.
     */
    private ImageScanner scanner = new ImageScanner();

    /**
     * Ligne actuellement sélectionnée dans la liste des images.
     */
    private JPanel ligneSelectionnee = null;

    /**
     * Gestionnaire de l'historique des images contenant un message caché.
     */
    private History history = new History();

    /**
     * Bouton permettant d'afficher l'historique.
     */
    private ButtonApp btnHistorique;

    /**
     * Construit la fenêtre principale de l'application.
     * Initialise les composants graphiques, les panneaux
     * et les écouteurs associés aux boutons.
     */
    public MainWindow() {
        /**
         * Configuration générale de la fenêtre.
         */
    	
        setTitle("ImageSecure");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(880, 640);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        /**
         * Ajout du bandeau supérieur réutilisable.
         */
        add(new AppHeader("Image Secure"), BorderLayout.NORTH);



        /**
         * Création du panneau central de l'application.
         */
        JPanel centre = new JPanel(new BorderLayout(10, 12));
        centre.setBackground(BLANC_CASSE);
        centre.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 10, 15)
        );



        /**
         * Création de la ligne permettant de sélectionner un dossier.
         */
        JPanel ligneDossier = new JPanel(new BorderLayout(10, 0));
        ligneDossier.setOpaque(false);
        txtDossier = new JTextField();
        txtDossier.setEditable(true);
        btnParcourir = new ButtonApp("Parcourir...");
        btnParcourir.setPreferredSize(new Dimension(120, 30));
        JLabel lblDossier = new JLabel("Dossier sélectionné :");
        lblDossier.setFont(
            lblDossier.getFont().deriveFont(Font.BOLD)
        );

        ligneDossier.add(lblDossier, BorderLayout.WEST);
        ligneDossier.add(txtDossier, BorderLayout.CENTER);
        btnHistorique = new ButtonApp("Historique", ButtonApp.SECONDAIRE);
        btnHistorique.setPreferredSize(new Dimension(120, 30));



        JPanel boutons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        boutons.setOpaque(false);
        boutons.add(btnParcourir);
        boutons.add(btnHistorique);
        ligneDossier.add(boutons, BorderLayout.EAST);

        centre.add(ligneDossier, BorderLayout.NORTH);



        /**
         * Création de la zone contenant la liste des images.
         */
        JPanel gauche = new JPanel(new BorderLayout(0, 6));
        gauche.setOpaque(false);
        JLabel lblContenu = new JLabel("Contenu du dossier");
        lblContenu.setFont(
           lblContenu.getFont().deriveFont(Font.BOLD, 14f)
        );

        lblContenu.setForeground(BORDEAUX_CLAIR);

        gauche.add(lblContenu, BorderLayout.NORTH);

        /**
         * Création de la grille contenant les images.
         * Une seule colonne est utilisée pour afficher une image par ligne.
         */
        panelGrille = new JPanel(new GridLayout(0, 1, 0, 8));
        panelGrille.setBackground(Color.WHITE);
        panelGrille.setBorder(
            BorderFactory.createEmptyBorder(12, 12, 12, 12)
        );



        JPanel conteneur = new JPanel(new BorderLayout());
        conteneur.setBackground(Color.WHITE);
        conteneur.add(panelGrille, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(conteneur);
        scroll.setBorder(BorderFactory.createLineBorder(GRIS_ROSE ));

        gauche.add(scroll, BorderLayout.CENTER);
        centre.add(gauche, BorderLayout.CENTER);



        /**
         * Création du panneau latéral droit.
         */
        JPanel carte = new JPanel(new BorderLayout());
        carte.setBackground(BORDEAUX_CLAIR);
        carte.setPreferredSize(new Dimension(220, 0));
        carte.setBorder(BorderFactory.createLineBorder(GRIS_ROSE ));

        JPanel contenu = new JPanel(new GridLayout(2, 1, 0, 10));
        contenu.setBackground(BORDEAUX_CLAIR);



        /**
         * Affichage de l'icône représentant un dossier.
         */
        contenu.add(
            new JLabel(new  FolderIcon(), SwingConstants.CENTER)
        );



        /**
         * Affichage du message invitant l'utilisateur à sélectionner une image.
         */
        JLabel lblInvite = new JLabel(
            "<html><div style='text-align:center'>" +
            "Sélectionnez une image<br>" +
            "pour voir ses détails" +
            "</div></html>",

            SwingConstants.CENTER

        );



        lblInvite.setForeground(Color.WHITE);
        contenu.add(lblInvite);
        carte.add(contenu, BorderLayout.CENTER);
        centre.add(carte, BorderLayout.EAST);
        add(centre, BorderLayout.CENTER);

        /**
         * Création de la barre d'état située en bas de la fenêtre.
         */
        lblStatut = new JLabel(
        		"Choisissez un dossier puis cliquez sur Parcourir"
        );

        lblStatut.setOpaque(true);
        lblStatut.setBackground(Color.WHITE);
        lblStatut.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(
                    1, 0, 0, 0, GRIS_ROSE
                ),
                BorderFactory.createEmptyBorder(
                    6, 15, 6, 15
                )
            )
        );
        add(lblStatut, BorderLayout.SOUTH);

      

        /**
         * Association des écouteurs aux boutons et au champ de texte.
         */
        EcouteurParcourir ecouteur = new EcouteurParcourir();
        btnParcourir.addActionListener(ecouteur);
        txtDossier.addActionListener(ecouteur);
        btnHistorique.addActionListener(new EcouteurHistorique());

    }



 
    /**
     * Lit le chemin saisi, vérifie le dossier, lance le scan des images
     * et affiche les résultats dans la grille.
     */
    private void parcourir() {
        String texte = txtDossier.getText().trim();

        /**
         * Vérification de l'existence et de la validité du dossier.
         */
        try {
            if (texte.isEmpty() || !Files.isDirectory(Path.of(texte))) {
                erreur("Ce dossier n'existe pas : " + texte);
                return;
            }

        } catch (RuntimeException e) {
            erreur("Chemin invalide : " + texte);
            return;

        }

        /**
         * Recherche des images dans le dossier et ses sous-dossiers.
         * Le scanner prend en charge les formats PNG et JPEG.
         */
        ArrayList<ImageFile> images = scanner.scannerDossier(Path.of(texte));

        /**
         * Suppression de l'ancienne liste d'images affichée.
         */
        panelGrille.removeAll();
        ligneSelectionnee = null;

        /**
         * Création d'une ligne pour chaque image trouvée.
         */
        for (ImageFile image : images) {
            panelGrille.add(creerLigne(image));
        }



        /**
         * Actualisation de la grille et mise à jour de la barre d'état.
         */
        panelGrille.revalidate();
        panelGrille.repaint();
        lblStatut.setText(images.size() + " image(s) trouvée(s) dans ce dossier");

    }



    /**
     * Affiche une boîte de dialogue contenant un message d'erreur.
     *
     * @param message message d'erreur à afficher
     */
    private void erreur(String message) {
        JOptionPane.showMessageDialog(this, message, "Erreur", JOptionPane.ERROR_MESSAGE);
    }

    

    /**
     * Affiche les images contenant un message caché,
     * récupérées depuis l'historique CSV.
     */
    private void afficherHistorique() {
        ArrayList<ImageFile> images = history.getImages();
        panelGrille.removeAll();
        ligneSelectionnee = null;

        for (ImageFile image : images) {
            panelGrille.add(creerLigne(image));
        }



        panelGrille.revalidate();
        panelGrille.repaint();
        lblStatut.setText(images.size() + " image(s) contenant un message caché");

    }

    

    /**
     * Enregistre une copie d'image dans l'historique CSV
     * et l'ajoute à la liste affichée.
     *
     * @param copie copie de l'image contenant le message caché
     * @param original image originale utilisée pour la dissimulation
     */
    public void ajouterImage(ImageFile copie, ImageFile original) {

        history.add(copie, original);
        panelGrille.add(creerLigne(copie));
        panelGrille.revalidate();
        panelGrille.repaint();
        lblStatut.setText(panelGrille.getComponentCount() + " image(s) dans ce dossier");

    }

    

    /**
     * Crée une ligne représentant une image dans la liste.
     * La ligne contient une icône, le nom du fichier
     * et ses principales informations.
     *
     * @param image image dont les informations doivent être affichées
     * @return panneau représentant la ligne de l'image
     */
    private JPanel creerLigne(ImageFile image) {

        JPanel ligne = new JPanel(new BorderLayout(15, 0));
        ligne.setPreferredSize(new Dimension(0, 80));
        ligne.setToolTipText(image.getPath().toString());



        /**
         * Création de la partie gauche contenant l'icône de l'image.
         */
        JLabel icone = new JLabel(new ImageIcon());
        icone.setPreferredSize(new Dimension(90, 0));
        icone.setHorizontalAlignment(SwingConstants.CENTER);
        ligne.add(icone, BorderLayout.WEST);



        /**
         * Création de la partie droite contenant le nom et les détails de l'image.
         */
        JPanel infos = new JPanel(new GridLayout(2, 1));
        infos.setOpaque(false);



        JLabel lblNom = new JLabel(image.getFileName());
        lblNom.setFont(lblNom.getFont().deriveFont(Font.BOLD, 14f));
        JLabel lblDetails = new JLabel(
            "Taille : " + image.getFormattedSize()
            + "   |   Format : " + image.getFormat()
            + "   |   Modifié le : " + image.getDateModification().format(FORMAT_DATE)

        );

        lblDetails.setForeground(Color.GRAY);
        infos.add(lblNom);
        infos.add(lblDetails);
        ligne.add(infos, BorderLayout.CENTER);

        appliquerStyle(ligne, false, false);



        /**
         * Ajout d'un écouteur permettant de gérer la sélection
         * et l'ouverture des détails par double-clic.
         */
        ligne.addMouseListener(new EcouteurLigne(ligne, image));
        return ligne;

    }

    

    /**
     * Sélectionne une ligne et retire la surbrillance de l'ancienne ligne sélectionnée.
     *
     * @param ligne panneau correspondant à la ligne à sélectionner
     */
    private void selectionner(JPanel ligne) {

        if (ligneSelectionnee != null) {
            appliquerStyle(ligneSelectionnee, false, false);
        }
        ligneSelectionnee = ligne;
        appliquerStyle(ligne, true, false);
    }

    

    

    /**
     * Applique un style graphique à une ligne selon son état :
     * sélectionnée, survolée ou normale.
     *
     * @param ligne panneau auquel appliquer le style
     * @param selectionnee indique si la ligne est sélectionnée
     * @param survol indique si la souris survole la ligne
     */
    private void appliquerStyle(JPanel ligne, boolean selectionnee, boolean survol) {
        if (selectionnee) {
            ligne.setBackground(ROSE_POUDRE);
            ligne.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDEAUX, 2),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));
        } else if (survol) {

            ligne.setBackground(ROSE_POUDRE);
            ligne.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDEAUX, 1),
                BorderFactory.createEmptyBorder(6, 6, 6, 6)));
        } else {

            ligne.setBackground(Color.WHITE);
            ligne.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GRIS_ROSE, 1),
                BorderFactory.createEmptyBorder(6, 6, 6, 6)));
        }
    }

    

    /**
     * Classe interne gérant le clic sur le bouton « Parcourir »
     * ainsi que l'appui sur la touche Entrée dans le champ de texte.
     */
    private class EcouteurParcourir implements ActionListener {

        /**
         * Déclenche le parcours du dossier.
         *
         * @param e événement déclenché par le bouton ou le champ de texte
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            parcourir();
        }
    }

    

    /**
     * Classe interne gérant les interactions avec une ligne de la liste.
     * Elle permet de sélectionner une image, de modifier son apparence
     * au survol et d'ouvrir ses détails par double-clic.
     */
    private class EcouteurLigne extends MouseAdapter {

        /**
         * Ligne sur laquelle les interactions sont effectuées.
         */
        private JPanel ligne;

        /**
         * Image associée à la ligne.
         */
        private ImageFile image;

        /**
         * Construit un écouteur associé à une ligne et à son image.
         *
         * @param ligne panneau représentant la ligne de l'image
         * @param image image associée à cette ligne
         */
        public EcouteurLigne(JPanel ligne, ImageFile image) {

            this.ligne = ligne;
            this.image = image;

        }

        /**
         * Gère le clic sur une ligne.
         * Un clic simple sélectionne la ligne et un double-clic
         * ouvre la fenêtre contenant les détails de l'image.
         *
         * @param e événement de clic de la souris
         */
        @Override

        public void mouseClicked(MouseEvent e) {
            selectionner(ligne);
            if (e.getClickCount() == 2) {
            	new DetailsWindow(image, MainWindow.this).setVisible(true);
            }

        }

       
        /**
         * Gère l'entrée de la souris sur une ligne.
         * Applique un style de survol si la ligne n'est pas sélectionnée.
         *
         * @param e événement d'entrée de la souris
         */
        @Override
        public void mouseEntered(MouseEvent e) {
            if (ligne != ligneSelectionnee) {
                appliquerStyle(ligne, false, true);
            }
        }

        /**
         * Gère la sortie de la souris d'une ligne.
         * Restaure son style normal si elle n'est pas sélectionnée.
         *
         * @param e événement de sortie de la souris
         */
        @Override
        public void mouseExited(MouseEvent e) {
            if (ligne != ligneSelectionnee) {
                appliquerStyle(ligne, false, false);
            }
        }
    }

    /**
     * Classe interne gérant le clic sur le bouton « Historique ».
     */
    private class EcouteurHistorique implements ActionListener {

        /**
         * Affiche les images enregistrées dans l'historique.
         *
         * @param e événement déclenché par le clic sur le bouton
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            afficherHistorique();
        }
    }

    

}
