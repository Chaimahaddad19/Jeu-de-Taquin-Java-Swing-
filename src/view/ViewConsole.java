package view;

import java.util.Scanner;
import model.PuzzleModel;
import utils.EcouteurModele;

public class ViewConsole implements EcouteurModele {
    private PuzzleModel modele;
    private Scanner scanner;
    
    public ViewConsole(PuzzleModel modele) {
        this.modele = modele;
        this.scanner = new Scanner(System.in);
        // S'enregistrer comme écouteur
        this.modele.ajoutEcouteur(this);
    }
    /**
     * Est appelé quand on résoud le jeu
     */
    @Override
    public void modeleMisAJour(Object source) {
        afficherGrille();
        
        if (modele.estResolu()) {
            System.out.println("   BRAVO ! Vous avez gagné !");
            System.out.println("   Nombre total de Coups : " + modele.getNbCoups());
            System.out.println("   Temps de jeux : " + modele.getTempsEcoule() + " secondes ");
        }
    }
    /**
     * Méthode qui affiche la grille selon le nombre de lignes et de colonnes mis
     * Bien sûr ici c'est la vue console donc en terminal
     */
    public void afficherGrille() {
        System.out.println("\n┌───┬───┬───┬───┐");
        for (int i = 0; i < modele.getLignes(); i++) {
            System.out.print("│");
            for (int j = 0; j < modele.getColonnes(); j++) {
                int val = modele.getValeur(i, j);
                if (val == 0) System.out.print("   │");
                else System.out.printf(" %2d│", val);
            }
            System.out.println();
            if (i < modele.getLignes() - 1) System.out.println("├───┼───┼───┼───┤");
        }
        System.out.println("└───┴───┴───┴───┘");
        System.out.println("Coups: " + modele.getNbCoups());
    }
    
    /**
     * Méthode qui permet de jouer
     * Elle appelle à chaque fois la méthode adéquate selon le caractère entré
     * h = deplacerHaut(), b= deplacerBas(), g= deplacerGauche, d= deplacerDroite()
     * m = melanger(), q=quitter
     */
    public void jouer() {
        System.out.println("=== JEU DE TAQUIN ===");
        System.out.println("Contrôles :");
        System.out.println("  [h] Haut | [b] Bas | [g] Gauche | [d] Droite");
        System.out.println("  [m] Mélanger | [q] Quitter");
        
        modele.melanger(); // Lance le jeu
        
        boolean continuer = true;
        while (continuer && !modele.estResolu()) {
            System.out.print("Action > ");
            String input = scanner.nextLine().trim().toLowerCase();
            
            if (input.isEmpty()) continue;

            switch (input) {
                case "b": modele.deplacerHaut();   break;
                case "h": modele.deplacerBas();    break;
                case "d": modele.deplacerGauche(); break;
                case "g": modele.deplacerDroite(); break;
                case "m": modele.melanger();       break;
                case "q": 
                    continuer = false; 
                    System.out.println("Partie abandonnée."); 
                    break;
                default:
                    System.out.println("Touche invalide ! (h, b, g, d, m, q)");
            }
        }
        
        scanner.close(); 
    }
}