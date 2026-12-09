package controllers;

import java.awt.event.*;
import model.PuzzleModel;
import utils.AbstractModeleEcoutable;
/**
 * Controlleur  implemente KeyListener, ActionLIstener
 * KeyLIstener  pour gérer le clavier pour se déplacer
 * ActionListener  pour la souris et les autres
 * A chaque fois on notifie les vues avec le fireChangement
 */

public class ControllerPuzzle implements KeyListener, ActionListener {

    private PuzzleModel modele;

    public ControllerPuzzle(PuzzleModel modele){
        this.modele = modele;
    }

    /**
     * @param e c'est à dire l'evenement du fait de cliquer sur une touche du clavier
     * on appelle nos méthodes de déplacement selon les touches du clavier ou les touche h,b,g,d
     */
    @Override
    public void keyPressed(KeyEvent e) {

        int key = e.getKeyCode();
        
        if(key == KeyEvent.VK_H || key == KeyEvent.VK_UP){
            modele.deplacerBas();
        }

        if(key == KeyEvent.VK_B || key == KeyEvent.VK_DOWN){
            modele.deplacerHaut();
        }

        if(key == KeyEvent.VK_G || key == KeyEvent.VK_LEFT){
            modele.deplacerDroite();
        }

        if(key == KeyEvent.VK_D || key == KeyEvent.VK_RIGHT){
            modele.deplacerGauche();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    /**
     * Gestion des boutons
     * @param  e évènement , une action
     * ici si on déplace avec les souris on notifie les vues
     */
    @Override
    public void actionPerformed(ActionEvent e){

        String cmd = e.getActionCommand();

        // Si la commande est "restart" on mélange le puzzle et on remet les coups à 0
        if(cmd.equals("restart")){
            modele.melanger();
            modele.resetNbCoups();
            return;
        }

        // bouton d'une case de la grille
        String[] pos = cmd.split(",");

        int l = Integer.parseInt(pos[0]);
        int c = Integer.parseInt(pos[1]);

        modele.deplacer(l,c);
        modele.fireChangement();
    }
}
