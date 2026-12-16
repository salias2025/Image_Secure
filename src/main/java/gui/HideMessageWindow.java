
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

public class HideMessageWindow extends JFrame {

	private static final Color BORDEAUX_CLAIR = new Color(165, 83, 107);
	private static final Color BLANC_CASSE = new Color(250, 248, 247);
	private static final Color GRIS_ROSE = new Color(232, 226, 227);
    private static final String POLICE = "Segoe UI";

    private ImageFile image;
    private JTextArea message;
    private MainWindow principale;

    public HideMessageWindow(ImageFile image, MainWindow principale) {
    	this.image = image;
    	this.principale = principale;

        setTitle("ImageSecure - Cacher un message");
        setSize(950, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BLANC_CASSE);
        
        // En-tête

        add(new AppHeader("Cacher un message"), BorderLayout.NORTH);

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

        JLabel titreImage = new JLabel("Image à utiliser");
        titreImage.setFont(new Font(POLICE, Font.BOLD, 16));
        titreImage.setForeground(BORDEAUX_CLAIR);
        panneauImage.add(titreImage, BorderLayout.NORTH);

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

        // Panneau du message

        JPanel panneauMessage = new JPanel(new BorderLayout(0, 12));
        panneauMessage.setBackground(Color.WHITE);
        panneauMessage.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GRIS_ROSE),

            new EmptyBorder(15, 15, 15, 15)

        ));

        JLabel titreMessage = new JLabel("Message secret");
        titreMessage.setFont(new Font(POLICE, Font.BOLD, 16));
        titreMessage.setForeground(BORDEAUX_CLAIR);
        panneauMessage.add(titreMessage, BorderLayout.NORTH);

        JPanel contenuMessage = new JPanel(new BorderLayout(0, 12));
        contenuMessage.setBackground(Color.WHITE);

        JLabel instruction = new JLabel(
            "Saisissez le message que vous souhaitez cacher :"

        );
        instruction.setFont(new Font(POLICE, Font.PLAIN, 13));
        instruction.setForeground(Color.DARK_GRAY);
        
        message = new JTextArea();
        message.setFont(new Font(POLICE, Font.PLAIN, 14));
        message.setLineWrap(true);
        message.setWrapStyleWord(true);
        message.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane zoneMessage = new JScrollPane(message);
        zoneMessage.setBorder(BorderFactory.createLineBorder(GRIS_ROSE));

        JLabel compteur = new JLabel("0 caractère");

        compteur.setFont(new Font(POLICE, Font.PLAIN, 12));
        compteur.setForeground(Color.GRAY);

        message.getDocument().addDocumentListener(
            new javax.swing.event.DocumentListener() {

    private void actualiser() {
          compteur.setText(

          message.getText().length() + " caractère(s)");

                }

                public void insertUpdate(javax.swing.event.DocumentEvent e) {
                    actualiser();

                }

                public void removeUpdate(javax.swing.event.DocumentEvent e) {

                    actualiser();

                }
                public void changedUpdate(javax.swing.event.DocumentEvent e) {

                    actualiser();

                }

            }

        );

        contenuMessage.add(instruction, BorderLayout.NORTH);
        contenuMessage.add(zoneMessage, BorderLayout.CENTER);
        contenuMessage.add(compteur, BorderLayout.SOUTH);

        panneauMessage.add(contenuMessage, BorderLayout.CENTER);

        centre.add(panneauImage);
        centre.add(panneauMessage);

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

        ButtonApp cacher = new ButtonApp(

            "Cacher le message", ButtonApp.PRINCIPAL

        );
        annuler.addActionListener(new EcouteurAnnuler());
        cacher.addActionListener(new EcouteurCacher());

        pied.add(annuler);
        pied.add(cacher);

        add(pied, BorderLayout.SOUTH);

    }

 // Classe interne : bouton "Annuler"

    private class EcouteurAnnuler implements ActionListener {

        @Override

        public void actionPerformed(ActionEvent e) {
            dispose();

        }

    }
    // Classe interne : bouton "Cacher le message"

    private class EcouteurCacher implements ActionListener {

        @Override

        public void actionPerformed(ActionEvent e) {
            String texte = message.getText();
            // Vérification du message avant d'appeler la stéganographie

            if (texte.isEmpty()) {
                erreur("Veuillez saisir un message.");

                return;
            }

            for (int i = 0; i < texte.length(); i++) {
                if (texte.charAt(i) > 127) {
                    erreur("Le message doit contenir uniquement des caractères ASCII (pas d'accents).");

                    return;

                }
            }

            try {

                Steganography steganographie = new Steganography();
                ImageFile copie = steganographie.cacherMessage(image, texte);
                
                JOptionPane.showMessageDialog(HideMessageWindow.this,
                    "Message caché avec succès !\n\nCopie créée :\n" + copie.getPath(),
                    "Succès", JOptionPane.INFORMATION_MESSAGE);
                
                principale.ajouterImage(copie, image);

                dispose();

            } catch (RuntimeException ex) {

                // IllegalArgumentException (image trop petite, pas d'alpha...) ou erreur de fichier

                erreur(ex.getMessage());
            }
        }
    }
    // Affiche une boîte d'erreur

    private void erreur(String texte) {
        JOptionPane.showMessageDialog(this, texte, "Impossible de cacher le message", JOptionPane.ERROR_MESSAGE);
    }
}
