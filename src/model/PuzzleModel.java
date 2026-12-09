package model;

import java.util.Random;
import utils.AbstractModeleEcoutable;

/**
 * Classe moteur qui gère le modele avec les méthodes de déplacement
 */

public class PuzzleModel extends AbstractModeleEcoutable {
    private int[][] grille;      
    private int lignes;
    private int colonnes;
    private int nbCoups;
    private static final int CASE_VIDE = 0; 
    private long tempsDebut;
    private long tempsFin;

    /**
     * COnstructeur
     * @param lignes = nombre de lignes du puzzle
     * @param colonnes = nombre  de colonnes
     * @requires  lignes>=2 et colonnes >=2
     */
    
    public PuzzleModel(int lignes, int colonnes) {
        this.lignes = lignes;
        this.colonnes = colonnes;
        this.grille = new int[lignes][colonnes];
        this.nbCoups = 0;

        int valeur = 1;
        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < colonnes; j++) {
                if (i == lignes - 1 && j == colonnes - 1) {
                    grille[i][j] = CASE_VIDE; 
                } else {
                    grille[i][j] = valeur++;
                }
            }
        }
    }
    
    public PuzzleModel() {
        this(4, 4);
    }
    
    /**
     * Déplace la pièce à la position (l, c) si possible (pour le joueur)
     * @param l ligne de la pièce à déplacer
     * @param c colonne de la pièce à déplacer
     * @requires   l >= 0 et l < getLignes() et c >= 0 et c < getColonnes()
     * @ensures   le nombre de coups augmente de 1 si le mouvement est valide.
     * @return true si déplacement effectué, false sinon
     */
    public boolean deplacer(int l, int c) {
        if (!estDeplacable(l, c)) {
            return false;
        }
        
        int[] posVide = trouverPositionVide();
        int lVide = posVide[0];
        int cVide = posVide[1];
        
        // Échanger les valeurs
        grille[lVide][cVide] = grille[l][c];
        grille[l][c] = CASE_VIDE;
        
        nbCoups++;
        
        return true;
    }
    
    /**
     * Vérifie si la pièce à (l, c) est déplaçable
     * c = colonnes de la case vide
     * c<colonnes-1 (colonnes = nombre de colonnes du puzzle)
     * déplace la case vide à gauche
     */
    public void gauche() 
    {
        int[] posVide = trouverPositionVide();
        int l = posVide[0];
        int c = posVide[1];

        if (c < colonnes - 1) {
            deplacer(l, c + 1);
        }
    }
    /**
     * Vérifie si la pièce à (l, c) est déplaçable
     *  c>0 (0 car colonnes de position 0 à 3)
     * déplace la case vide à droite 
     */
    public void droite() {
        int[] posVide = trouverPositionVide();
        int l = posVide[0];
        int c = posVide[1];

        if (c > 0) {
            deplacer(l, c - 1);
        }
    }
    /**
     * Vérifie si la pièce à (l, c) est déplaçable
     * déplace la case vide en haut
     */
    public void haut() {
        int[] posVide = trouverPositionVide();
        int l = posVide[0];
        int c = posVide[1];

        if (l < lignes - 1) {
            deplacer(l + 1, c);
        }
    }
    /**
     * Vérifie si la pièce à (l, c) est déplaçable
     * déplace la case vide en bas
     */
    public void bas() {
        int[] posVide = trouverPositionVide();
        int l = posVide[0];
        int c = posVide[1];

        if (l > 0) {
            deplacer(l - 1, c);
        }
    }


    public void deplacerGauche() { gauche(); fireChangement(); }
    public void deplacerDroite() { droite(); fireChangement(); }
    public void deplacerHaut()   { haut();   fireChangement(); }
    public void deplacerBas()    { bas();    fireChangement(); }

    /**
     * Mélanger les positions
     * On capture le temps de fin du mélange comme le temps de début d'un nouveau jeu
     * pour calculer la durée de résolution du puzzle
     */
    public void melanger() 
    {
        Random rand = new Random();

        int nbMelanges = lignes * colonnes * 20;

        for (int i = 0; i < nbMelanges; i++) {

            int direction = rand.nextInt(4);

            switch (direction) {

                case 0:
                    gauche();
                    break;

                case 1:
                    droite();
                    break;

                case 2:
                    haut();
                    break;

                case 3:
                    bas();
                    break;
            }
        }
        nbCoups = 0;
        this.tempsDebut = System.currentTimeMillis();
        fireChangement();
    }
    /**
     * Savoir si la case où se trouve la position vide est déplaçable
     * @param l la ligne de la case vide
     * @param c colonne de la case vide
     * @return  1 si c'est oui et 0 sinon
     */
    public boolean estDeplacable(int l, int c) {
        if (l < 0 || l >= lignes || c < 0 || c >= colonnes) {
            return false;
        }
        
        int[] posVide = trouverPositionVide();
        int lVide = posVide[0];
        int cVide = posVide[1];
        
        // Vérifier si la case est adjacente à la case vide
        return (Math.abs(l - lVide) + Math.abs(c - cVide)) == 1;
    }
    
    /**
     * Vérifie si le puzzle est résolu
     * C'est résolu si les cases sont ordonnées
     * @return  1 si le jeu est fini, 0 sinon
     */
    public boolean estResolu() {
        int valeurAttendue = 1;
        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < colonnes; j++) {
                if (i == lignes - 1 && j == colonnes - 1) {
                    return grille[i][j] == CASE_VIDE;
                }
                if (grille[i][j] != valeurAttendue) {
                    return false;
                }
                valeurAttendue++;
            }
        }
        return true;
    }
    /**
     * Calculer le temps écoulé pour finir
     * on prend le temps auquel le jeu est résolu - temps de début du jeu
     * @return le temps de résolution du jeu
     */
    public long getTempsEcoule() {
        if (estResolu()) {
            return (System.currentTimeMillis() - tempsDebut) / 1000; 
        }
        return (System.currentTimeMillis() - tempsDebut) / 1000;
    }
    /**
     * Trouver à chaque fois les coordonnées de la case vide
     * @return un tableau où on a la ligne et la colonne de la case vide
     */
    public int[] trouverPositionVide() {
        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < colonnes; j++) {
                if (grille[i][j] == CASE_VIDE) {
                    return new int[]{i, j};
                }
            }
        }
        return null; // Normalement jamais
    }
    
    /**
     * On veut returner la valeur de la grille
     * @param l ligne
     * @param c colonne
     * @return un entier si vrai, -1 sinon
     */
    public int getValeur(int l, int c) {
        if (l >= 0 && l < lignes && c >= 0 && c < colonnes) {
            return grille[l][c];
        }
        return -1;
    }
    
    public int getLignes() {
        return lignes;
    }
    
    public int getColonnes() {
        return colonnes;
    }
    
    public int getNbCoups() {
        return nbCoups;
    }
    
    public void resetNbCoups() {
        this.nbCoups = 0;
        fireChangement();
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < colonnes; j++) {
                if (grille[i][j] == CASE_VIDE) {
                    sb.append("   ");
                } else {
                    sb.append(String.format("%2d ", grille[i][j]));
                }
            }
            sb.append("\n");
        }
        return sb.toString();
    }

}

