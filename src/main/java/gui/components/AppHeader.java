
package gui.components;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Représente l'en-tête de l'application ImageSecure.
 * Affiche un logo cadenas et un titre personnalisé
 * sur un panneau avec une couleur de fond bordeaux.
 *
 * @version 1.0
 * @author HAMMOUTENE Saliha, REBAH Katia
 */
public class AppHeader extends JPanel {

    /**
     * Couleur de fond utilisée pour l'en-tête.
     */
    private static final Color BORDEAUX_CLAIR= new Color(165, 83, 107);

    /**
     * Nom de la police utilisée pour le titre.
     */
    private static final String POLICE = "Segoe UI";

    /**
     * Construit un en-tête contenant un logo cadenas
     * et un titre personnalisé.
     *
     * @param titre texte à afficher dans l'en-tête
     */
    public AppHeader(String titre) {

        setBackground(BORDEAUX_CLAIR);
        setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
        setPreferredSize(new Dimension(0, 90));

        /**
         * Crée et ajoute le logo cadenas à l'en-tête.
         */
        JLabel logo = new JLabel(new LockIcon());

        /**
         * Crée le titre personnalisé et définit
         * sa police ainsi que sa couleur.
         */
        JLabel nom = new JLabel(titre);
        nom.setFont(new Font(POLICE, Font.BOLD, 21));
        nom.setForeground(Color.WHITE);

        /**
         * Centre verticalement le logo et le titre
         * dans le panneau.
         */
        logo.setAlignmentY(CENTER_ALIGNMENT);
        nom.setAlignmentY(CENTER_ALIGNMENT);

        add(Box.createHorizontalStrut(12));
        add(logo);
        add(Box.createHorizontalStrut(12));
        add(nom);

    }
}
