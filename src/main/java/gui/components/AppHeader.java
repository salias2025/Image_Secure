package gui.components;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;


public class AppHeader extends JPanel {

    private static final Color BORDEAUX_CLAIR= new Color(165, 83, 107);
    private static final String POLICE = "Segoe UI";

    public AppHeader(String titre) {

        setBackground(BORDEAUX_CLAIR);
        setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
        setPreferredSize(new Dimension(0, 90));

        // Logo cadenas
        JLabel logo = new JLabel(new LockIcon());

        // Titre personnalisé

        JLabel nom = new JLabel(titre);
        nom.setFont(new Font(POLICE, Font.BOLD, 21));
        nom.setForeground(Color.WHITE);

        // Centrage vertical

        logo.setAlignmentY(CENTER_ALIGNMENT);
        nom.setAlignmentY(CENTER_ALIGNMENT);

        add(Box.createHorizontalStrut(12));
        add(logo);
        add(Box.createHorizontalStrut(12));
        add(nom);

    }
}
