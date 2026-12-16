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


public class MainWindow extends JFrame {


	
	// Couleurs de l'application
	private static final Color BORDEAUX = new Color(132, 45, 67);
	private static final Color BORDEAUX_CLAIR = new Color(165, 83, 107);
	private static final Color ROSE_POUDRE = new Color(240, 223, 226);
	private static final Color BLANC_CASSE = new Color(250, 248, 247);
	private static final Color GRIS_ROSE = new Color(232, 226, 227);



    private JTextField txtDossier;
    private JButton btnParcourir;
    private JPanel panelGrille;
    private JLabel lblStatut;
    
    private static final DateTimeFormatter FORMAT_DATE =
    	    DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private ImageScanner scanner = new ImageScanner();
    private JPanel ligneSelectionnee = null;
    private History history = new History();
    private ButtonApp btnHistorique;

    public MainWindow() {
        // Configuration de la fenêtre
    	
        setTitle("ImageSecure");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(880, 640);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ---------- HAUT : bandeau réutilisable ----------

        add(new AppHeader("Image Secure"), BorderLayout.NORTH);



        // ---------- CENTRE ----------

        JPanel centre = new JPanel(new BorderLayout(10, 12));
        centre.setBackground(BLANC_CASSE);
        centre.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 10, 15)
        );



        // Ligne de sélection du dossier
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



        // ---------- LISTE DES IMAGES ----------

        JPanel gauche = new JPanel(new BorderLayout(0, 6));
        gauche.setOpaque(false);
        JLabel lblContenu = new JLabel("Contenu du dossier");
        lblContenu.setFont(
           lblContenu.getFont().deriveFont(Font.BOLD, 14f)
        );

        lblContenu.setForeground(BORDEAUX_CLAIR);

        gauche.add(lblContenu, BorderLayout.NORTH);

        panelGrille = new JPanel(new GridLayout(0, 1, 0, 8)); // 1 colonne = une ligne par élément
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



        // ---------- PANNEAU DROIT ----------

        JPanel carte = new JPanel(new BorderLayout());
        carte.setBackground(BORDEAUX_CLAIR);
        carte.setPreferredSize(new Dimension(220, 0));
        carte.setBorder(BorderFactory.createLineBorder(GRIS_ROSE ));

        JPanel contenu = new JPanel(new GridLayout(2, 1, 0, 10));
        contenu.setBackground(BORDEAUX_CLAIR);



        // Cadenas blanc
        contenu.add(
            new JLabel(new  FolderIcon(), SwingConstants.CENTER)
        );



        // Message d'invitation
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
        // ---------- BAS : BARRE D'ETAT ----------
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

      

        EcouteurParcourir ecouteur = new EcouteurParcourir();
        btnParcourir.addActionListener(ecouteur);
        txtDossier.addActionListener(ecouteur);
        btnHistorique.addActionListener(new EcouteurHistorique());

    }



 
    // Lit le dossier tapé, scanne les images et les affiche
    private void parcourir() {
        String texte = txtDossier.getText().trim();
        // 1. Vérifier que le dossier existe
        try {
            if (texte.isEmpty() || !Files.isDirectory(Path.of(texte))) {
                erreur("Ce dossier n'existe pas : " + texte);
                return;
            }

        } catch (RuntimeException e) {
            erreur("Chemin invalide : " + texte);
            return;

        }

        // 2. Le scanner cherche les images (sous-dossiers inclus, filtre PNG/JPEG)
        ArrayList<ImageFile> images = scanner.scannerDossier(Path.of(texte));
         // 3. Vider l'ancienne liste

        panelGrille.removeAll();
        ligneSelectionnee = null;
        // 4. Une ligne par image trouvée
        for (ImageFile image : images) {
            panelGrille.add(creerLigne(image));
        }



        // 5. Redessiner et mettre à jour la barre d'état

        panelGrille.revalidate();
        panelGrille.repaint();
        lblStatut.setText(images.size() + " image(s) trouvée(s) dans ce dossier");

    }



    // Affiche une boîte d'erreur
    private void erreur(String message) {
        JOptionPane.showMessageDialog(this, message, "Erreur", JOptionPane.ERROR_MESSAGE);
    }

    

 // Affiche les images contenant un message caché (lues depuis le CSV)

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

    

 //// Enregistre la copie dans l'historique CSV et l'ajoute à la liste

    public void ajouterImage(ImageFile copie, ImageFile original) {

        history.add(copie, original);
        panelGrille.add(creerLigne(copie));
        panelGrille.revalidate();
        panelGrille.repaint();
        lblStatut.setText(panelGrille.getComponentCount() + " image(s) dans ce dossier");

    }

    

    // Crée une ligne : icône à gauche, infos de l'image à droite

    private JPanel creerLigne(ImageFile image) {

        JPanel ligne = new JPanel(new BorderLayout(15, 0));
        ligne.setPreferredSize(new Dimension(0, 80));
        ligne.setToolTipText(image.getPath().toString()); // chemin complet au survol



        // Gauche : icône

        JLabel icone = new JLabel(new ImageIcon());
        icone.setPreferredSize(new Dimension(90, 0));
        icone.setHorizontalAlignment(SwingConstants.CENTER);
        ligne.add(icone, BorderLayout.WEST);



        // Droite : nom + détails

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



        // Clic simple : surbrillance / double-clic : détails
        ligne.addMouseListener(new EcouteurLigne(ligne, image));
        return ligne;

    }

    

    // Surligne la ligne cliquée et retire la surbrillance de l'ancienne

    private void selectionner(JPanel ligne) {

        if (ligneSelectionnee != null) {
            appliquerStyle(ligneSelectionnee, false, false);
        }
        ligneSelectionnee = ligne;
        appliquerStyle(ligne, true, false);
    }

    

    

    // Style d'une ligne : sélectionnée (bleu + bordure), survolée (bleu clair), normale (blanc)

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

    

    // Classe interne : réagit au clic sur "Parcourir" et à la touche Entrée

    private class EcouteurParcourir implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            parcourir(); // appelle la méthode de MainWindow
        }
    }

    

    

    private class EcouteurLigne extends MouseAdapter {

        private JPanel ligne;
        private ImageFile image;

        public EcouteurLigne(JPanel ligne, ImageFile image) {

            this.ligne = ligne;
            this.image = image;

        }

        @Override

        public void mouseClicked(MouseEvent e) {
            selectionner(ligne);
            if (e.getClickCount() == 2) {
            	new DetailsWindow(image, MainWindow.this).setVisible(true);
            }

        }

       
        @Override
        public void mouseEntered(MouseEvent e) {
            // la souris entre : on surligne, sauf si la ligne est déjà sélectionnée
            if (ligne != ligneSelectionnee) {
                appliquerStyle(ligne, false, true);
            }
        }

        @Override
        public void mouseExited(MouseEvent e) {
            // la souris sort : retour au style normal, sauf si la ligne est sélectionnée
            if (ligne != ligneSelectionnee) {
                appliquerStyle(ligne, false, false);
            }
        }
    }

 // Classe interne : bouton "Historique"
    private class EcouteurHistorique implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            afficherHistorique();
        }
    }

    

}



