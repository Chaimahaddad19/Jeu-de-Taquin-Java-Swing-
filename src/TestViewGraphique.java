import model.PuzzleModel;
import view.ViewGraphique;

/**
 * Pour la vue graphique, la méthode principale
 */

public class TestViewGraphique {

    public static void main(String[] args) {

        PuzzleModel modele = new PuzzleModel(4,4);

        new ViewGraphique(modele);

        modele.melanger();
    }
}
