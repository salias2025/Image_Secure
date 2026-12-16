
package gui;

/**
 * Classe principale permettant de lancer l'interface graphique
 * de l'application ImageSecure.
 *
 * @version 1.0
 * @author HAMMOUTENE Saliha, REBAH Katia
 */
public class GUI {

    /**
     * Point d'entrée de l'application graphique.
     * Crée et affiche la fenêtre principale.
     *
     * @param args arguments passés au programme lors de son lancement
     */
    public static void main(String[] args) {
        new MainWindow().setVisible(true);
    }
}
