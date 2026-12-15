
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
    private static final Color BLEU = new Color(0, 90, 170);
    private static final Color BLEU_CLAIR = new Color(225, 237, 250);
    private static final Color BLEU_FONCE = new Color(0, 60, 130);
    private static final Color GRIS = new Color(200, 205, 212);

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
                setBackground(BLEU);
                setForeground(Color.WHITE);
                setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
                break;

            case SECONDAIRE:
                setBackground(BLEU_CLAIR);
                setForeground(BLEU_FONCE);
                setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
                break;

            case NEUTRE:
                setBackground(Color.WHITE);
                setForeground(Color.DARK_GRAY);
                setBorder(BorderFactory.createLineBorder(GRIS));
                break;

            default:
                throw new IllegalArgumentException("Style de bouton inconnu.");
        }

        setOpaque(true);
    }
}
