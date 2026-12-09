import model.PuzzleModel;
import view.ViewConsole;
import controllers.ControllerPuzzle;

/**
 * Pour la vue console
 * Créer le modèle (4x4 par défaut)
 * Créer le contrôleur (branché sur le modèle)
 * Créer la vue console et lancer le jeu
 */
public class Main {
    public static void main(String[] args) {
   
        PuzzleModel modele = new PuzzleModel(4, 4);
        
        ControllerPuzzle controller = new ControllerPuzzle(modele);
        
        ViewConsole vue = new ViewConsole(modele);
        vue.jouer();
        
    }
}
