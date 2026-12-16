package gui.components;

import java.awt.Color;
import java.awt.Font;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.BorderFactory;


public class ButtonApp extends JButton {

    // Les trois styles disponibles
    public static final int PRINCIPAL = 1;
    public static final int SECONDAIRE = 2;
    public static final int NEUTRE = 3;


 // Couleurs de l'application
 private static final Color BORDEAUX = new Color(132, 45, 67);
 private static final Color BORDEAUX_CLAIR = new Color(165, 83, 107);
 private static final Color ROSE_POUDRE = new Color(240, 223, 226);
 private static final Color BLANC_CASSE = new Color(250, 248, 247);
 private static final Color GRIS_ROSE  = new Color(232, 226, 227);

    // Constructeur : style principal par défaut

    public ButtonApp(String texte) {
   
        this(texte, PRINCIPAL);

    }


    // Constructeur avec choix du style

    public ButtonApp(String texte, int style) {

        super(texte);

        setFont(new Font("Segoe UI", Font.BOLD, 13));
        setFocusPainted(false);
        setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        setMargin(new Insets(8, 15, 8, 15));

        switch (style) {
            case PRINCIPAL:
                setBackground(BORDEAUX);
                setForeground(Color.WHITE);
                setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
                break;

            case SECONDAIRE:
                setBackground(ROSE_POUDRE);
                setForeground(BORDEAUX_CLAIR );
                setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));

                break;

            case NEUTRE:
                setBackground(Color.WHITE);
                setForeground(Color.DARK_GRAY);
                setBorder(BorderFactory.createLineBorder(GRIS_ROSE));

                break;

            default:
                throw new IllegalArgumentException("Style de bouton inconnu.");

        }
        setOpaque(true);

    }
}
