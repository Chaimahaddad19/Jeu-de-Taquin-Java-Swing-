package view;

import model.PuzzleModel;
import utils.EcouteurModele;
import controllers.ControllerPuzzle;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

/**
 * Vu graphique
 */

public class ViewGraphique extends JFrame implements EcouteurModele {

    private PuzzleModel modele;
    private JButton[][] boutons;
    private JLabel labelCoups;
    private JPanel cardPanel;
    private CardLayout cardLayout;

    // Modes
    private boolean modeImage = false;
    private int tailleGrille = 4;
    private BufferedImage imageChoisie = null;
    private BufferedImage backgroundImage = null;

    /**
     *  Chemins des images selon notre structure de projet
    */ 
    private static final String[] CHEMINS_IMAGES = {
        "view/image1.jpg",
        "view/image2.jpg",
        "view/image3.jpg"
    };
    private static final String CHEMIN_BACKGROUND = "view/background.jpg";

    /**
     * Couleurs du thème
     */
    
    private static final Color COULEUR_PRIMAIRE    = new Color(52, 152, 219);
    private static final Color COULEUR_SECONDAIRE  = new Color(46, 204, 113);
    private static final Color COULEUR_ACCENT      = new Color(231, 76, 60);
    private static final Color COULEUR_SOMBRE      = new Color(44, 62, 80);
    private static final Color COULEUR_CLAIR       = new Color(236, 240, 241);
    private static final Color COULEUR_OR          = new Color(241, 196, 15);

    /**
     * Constructeur de la vue graphique
     *  Charger le fond
     * CardLayout pour naviguer entre les écrans
     * Panel de fond avec image
     */

    public ViewGraphique(PuzzleModel modele) {
        this.modele = modele;
        modele.ajoutEcouteur(this);

        chargerImageFond();

        setTitle("🧩 Jeu de Taquin");
        setSize(600, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);
        cardPanel.setOpaque(false);

        cardPanel.add(creerEcranAccueil(),       "accueil");
        cardPanel.add(creerEcranChoixMode(),     "choixMode");
        cardPanel.add(creerEcranChoixTaille(),   "choixTaille");
        cardPanel.add(creerEcranChoixImage(),    "choixImage");
        cardPanel.add(creerEcranJeu(),           "jeu");

        JPanel fondPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (backgroundImage != null) {
                    Graphics2D g2d = (Graphics2D) g;
                    // Dessiner l'image de fond étirée
                    g2d.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                    // Overlay semi-transparent
                    g2d.setColor(new Color(0, 0, 0, 100));
                    g2d.fillRect(0, 0, getWidth(), getHeight());
                } else {
                    // Dégradé de secours
                    Graphics2D g2d = (Graphics2D) g;
                    GradientPaint gp = new GradientPaint(
                        0, 0, new Color(44, 62, 80),
                        0, getHeight(), new Color(52, 73, 94)
                    );
                    g2d.setPaint(gp);
                    g2d.fillRect(0, 0, getWidth(), getHeight());
                }
            }
        };
        fondPanel.add(cardPanel, BorderLayout.CENTER);
        setContentPane(fondPanel);

        cardLayout.show(cardPanel, "accueil");
        setVisible(true);
    }
    /**
    * Chargement de l'image de fond
    * On cherche l'image dans le "classpath" (le dossier build ou src)
    */
    private void chargerImageFond() {
    try {
        java.net.URL url = getClass().getResource("/" + CHEMIN_BACKGROUND);
        if (url != null) {
            backgroundImage = ImageIO.read(url);
        }
    } catch (IOException e) {
        backgroundImage = null;
    }
}


    /**
     * ÉCRAN 1  ACCUEIL (selon notre CardLayout)
     */
    private JPanel creerEcranAccueil() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.insets = new Insets(10, 20, 10, 20);

        // Titre principal
        JLabel titre = new JLabel("🧩 Bienvenue au Jeu Puzzle !", SwingConstants.CENTER);
        titre.setFont(new Font("Segoe UI Emoji", Font.BOLD, 30));
        titre.setForeground(Color.WHITE);
        gbc.insets = new Insets(40, 20, 5, 20);
        panel.add(titre, gbc);

        // Sous-titre
        JLabel sousTitre = new JLabel("Testez votre logique et votre patience !", SwingConstants.CENTER);
        sousTitre.setFont(new Font("Segoe UI", Font.ITALIC, 16));
        sousTitre.setForeground(new Color(189, 195, 199));
        gbc.insets = new Insets(0, 20, 40, 20);
        panel.add(sousTitre, gbc);

        // Icône décorative (puzzle animé)
        JLabel icone = new JLabel("🎮", SwingConstants.CENTER);
        icone.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 80));
        gbc.insets = new Insets(10, 20, 40, 20);
        panel.add(icone, gbc);

        // Bouton Jouer
        JButton btnJouer = creerBoutonStylise("  JOUER  ", COULEUR_SECONDAIRE, Color.WHITE, 22);
        btnJouer.addActionListener(e -> cardLayout.show(cardPanel, "choixMode"));
        gbc.insets = new Insets(10, 60, 10, 60);
        panel.add(btnJouer, gbc);

        // Bouton Quitter
        JButton btnQuitter = creerBoutonStylise("  QUITTER  ", COULEUR_ACCENT, Color.WHITE, 16);
        btnQuitter.addActionListener(e -> System.exit(0));
        gbc.insets = new Insets(5, 80, 40, 80);
        panel.add(btnQuitter, gbc);

        // Version
        JLabel version = new JLabel("v1.0 - Projet MVC Java Swing", SwingConstants.CENTER);
        version.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        version.setForeground(new Color(127, 140, 141));
        gbc.insets = new Insets(20, 20, 10, 20);
        panel.add(version, gbc);

        return panel;
    }

    /**
     * ÉCRAN 2  CHOIX DU MODE (Chiffres / Image)
     * Bouton Jouer avec Chiffres (gauche)
     * Bouton Jouer avec Image (droite)
     * Bouton Retour
     */
    private JPanel creerEcranChoixMode() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.insets = new Insets(10, 20, 10, 20);

        // Titre
        JLabel titre = new JLabel("Choisissez votre mode", SwingConstants.CENTER);
        titre.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titre.setForeground(Color.WHITE);
        gbc.insets = new Insets(50, 20, 10, 20);
        panel.add(titre, gbc);

        JLabel sousTitre = new JLabel("Comment voulez-vous jouer ?", SwingConstants.CENTER);
        sousTitre.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        sousTitre.setForeground(new Color(189, 195, 199));
        gbc.insets = new Insets(0, 20, 50, 20);
        panel.add(sousTitre, gbc);

        // Panel horizontal pour les deux boutons
        JPanel panelBoutons = new JPanel(new GridLayout(1, 2, 30, 0));
        panelBoutons.setOpaque(false);

        // Bouton Jouer avec Chiffres (gauche)
        JPanel carteChiffres = creerCarteMode(
            "🔢",
            "Jouer avec\nChiffres",
            "Glissez les tuiles\npour ordonner 1 à N",
            COULEUR_PRIMAIRE
        );
        carteChiffres.setCursor(new Cursor(Cursor.HAND_CURSOR));
        carteChiffres.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                modeImage = false;
                cardLayout.show(cardPanel, "choixTaille");
            }
            @Override
            public void mouseEntered(MouseEvent e) {
                carteChiffres.setBackground(COULEUR_PRIMAIRE.darker());
            }
            @Override
            public void mouseExited(MouseEvent e) {
                carteChiffres.setBackground(COULEUR_PRIMAIRE);
            }
        });

        // Bouton Jouer avec Image (droite)
        JPanel carteImage = creerCarteMode(
            "🖼️",
            "Jouer avec\nImage",
            "Reconstituez une\nimage en puzzlant",
            COULEUR_OR
        );
        carteImage.setCursor(new Cursor(Cursor.HAND_CURSOR));
        carteImage.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                modeImage = true;
                cardLayout.show(cardPanel, "choixTaille");
            }
            @Override
            public void mouseEntered(MouseEvent e) {
                carteImage.setBackground(COULEUR_OR.darker());
            }
            @Override
            public void mouseExited(MouseEvent e) {
                carteImage.setBackground(COULEUR_OR);
            }
        });

        panelBoutons.add(carteChiffres);
        panelBoutons.add(carteImage);
        gbc.insets = new Insets(10, 40, 30, 40);
        panel.add(panelBoutons, gbc);

        // Bouton retour
        JButton btnRetour = creerBoutonStylise("← Retour", new Color(127, 140, 141), Color.WHITE, 14);
        btnRetour.addActionListener(e -> cardLayout.show(cardPanel, "accueil"));
        gbc.insets = new Insets(10, 200, 20, 200);
        panel.add(btnRetour, gbc);

        return panel;
    }

    private JPanel creerCarteMode(String emoji, String titre, String description, Color couleur) {
        JPanel carte = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(getBackground());
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2d.dispose();
            }
        };
        carte.setBackground(couleur);
        carte.setOpaque(false);
        carte.setBorder(new EmptyBorder(20, 15, 20, 15));
        carte.setPreferredSize(new Dimension(180, 220));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.insets = new Insets(5, 5, 5, 5);

        JLabel emojiLabel = new JLabel(emoji, SwingConstants.CENTER);
        emojiLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 50));
        carte.add(emojiLabel, gbc);

        for (String ligne : titre.split("\n")) {
            JLabel l = new JLabel(ligne, SwingConstants.CENTER);
            l.setFont(new Font("Segoe UI", Font.BOLD, 16));
            l.setForeground(Color.WHITE);
            carte.add(l, gbc);
        }

        for (String ligne : description.split("\n")) {
            JLabel l = new JLabel(ligne, SwingConstants.CENTER);
            l.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            l.setForeground(new Color(255, 255, 255, 200));
            carte.add(l, gbc);
        }

        return carte;
    }
    
    /**
     * ÉCRAN 3  CHOIX DE LA TAILLE DE GRILLE
     */
    private JPanel creerEcranChoixTaille() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;

        JLabel titre = new JLabel("Choisissez la taille", SwingConstants.CENTER);
        titre.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titre.setForeground(Color.WHITE);
        gbc.insets = new Insets(40, 20, 5, 20);
        panel.add(titre, gbc);

        JLabel sousTitre = new JLabel("De 2×2 (facile) à 8×8 (expert)", SwingConstants.CENTER);
        sousTitre.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        sousTitre.setForeground(new Color(189, 195, 199));
        gbc.insets = new Insets(0, 20, 30, 20);
        panel.add(sousTitre, gbc);

        // Grille de boutons de taille
        JPanel panelTailles = new JPanel(new GridLayout(2, 4, 15, 15));
        panelTailles.setOpaque(false);

        int[] tailles = {2, 3, 4, 5, 6, 7, 8};
        String[] labels = {"2×2\n😊 Facile", "3×3\n🙂 Normal", "4×4\n😐 Moyen", "5×5\n🤔 Difficile",
                           "6×6\n😰 Dur", "7×7\n😱 Très Dur", "8×8\n💀 Expert"};

        for (int i = 0; i < tailles.length; i++) {
            final int t = tailles[i];
            JPanel btnPanel = new JPanel(new GridBagLayout());
            btnPanel.setOpaque(false);

            JButton btn = new JButton("<html><center>" + labels[i].replace("\n","<br>") + "</center></html>");
            btn.setFont(new Font("Segoe UI Emoji", Font.BOLD, 13));
            btn.setPreferredSize(new Dimension(100, 75));
            btn.setBackground(COULEUR_SOMBRE);
            btn.setForeground(Color.WHITE);
            btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COULEUR_PRIMAIRE, 2, true),
                new EmptyBorder(5, 5, 5, 5)
            ));
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btn.setFocusPainted(false);
            btn.addActionListener(e -> {
                tailleGrille = t;
                // Recréer le modèle avec la bonne taille
                modele = new PuzzleModel(t, t);
                modele.ajoutEcouteur(ViewGraphique.this);
                if (modeImage) {
                    cardLayout.show(cardPanel, "choixImage");
                } else {
                    lancerJeu();
                }
            });
            btn.addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) { btn.setBackground(COULEUR_PRIMAIRE); }
                @Override public void mouseExited(MouseEvent e) { btn.setBackground(COULEUR_SOMBRE); }
            });
            panelTailles.add(btn);
        }
        // Case vide pour compléter la grille 2x4
        JPanel vide = new JPanel();
        vide.setOpaque(false);
        panelTailles.add(vide);

        gbc.insets = new Insets(10, 40, 30, 40);
        panel.add(panelTailles, gbc);

        JButton btnRetour = creerBoutonStylise("← Retour", new Color(127, 140, 141), Color.WHITE, 14);
        btnRetour.addActionListener(e -> cardLayout.show(cardPanel, "choixMode"));
        gbc.insets = new Insets(10, 200, 20, 200);
        panel.add(btnRetour, gbc);

        return panel;
    }

    /**
     * ÉCRAN 4  CHOIX DE L'IMAGE(pomme,maison,chiot)
     */
    private JPanel creerEcranChoixImage() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;

        JLabel titre = new JLabel("Choisissez votre image", SwingConstants.CENTER);
        titre.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titre.setForeground(Color.WHITE);
        gbc.insets = new Insets(40, 20, 5, 20);
        panel.add(titre, gbc);

        JLabel sousTitre = new JLabel("Quelle image voulez-vous reconstituer ?", SwingConstants.CENTER);
        sousTitre.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        sousTitre.setForeground(new Color(189, 195, 199));
        gbc.insets = new Insets(0, 20, 30, 20);
        panel.add(sousTitre, gbc);

        JPanel panelImages = new JPanel(new GridLayout(1, 3, 20, 0));
        panelImages.setOpaque(false);

        String[] nomsImages = {"🍎 Pomme", "🏠 Maison", "🐶 Chiot"};

        for (int i = 0; i < CHEMINS_IMAGES.length; i++) {
            final int idx = i;
            JPanel carteImg = new JPanel(new GridBagLayout()) {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2d = (Graphics2D) g.create();
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2d.setColor(getBackground());
                    g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                    g2d.dispose();
                }
            };
            carteImg.setBackground(new Color(44, 62, 80, 200));
            carteImg.setOpaque(false);
            carteImg.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COULEUR_OR, 2),
                new EmptyBorder(10, 10, 10, 10)
            ));
            carteImg.setPreferredSize(new Dimension(140, 180));
            carteImg.setCursor(new Cursor(Cursor.HAND_CURSOR));

            GridBagConstraints c = new GridBagConstraints();
            c.gridwidth = GridBagConstraints.REMAINDER;
            c.insets = new Insets(5, 5, 5, 5);

            // Aperçu de l'image
            BufferedImage img = chargerImage(CHEMINS_IMAGES[i]);
            if (img != null) {
                Image imgScaled = img.getScaledInstance(110, 110, Image.SCALE_SMOOTH);
                JLabel imgLabel = new JLabel(new ImageIcon(imgScaled));
                carteImg.add(imgLabel, c);
            } else {
                JLabel placeholder = new JLabel(nomsImages[i].split(" ")[0], SwingConstants.CENTER);
                placeholder.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 50));
                placeholder.setPreferredSize(new Dimension(110, 110));
                carteImg.add(placeholder, c);
            }

            JLabel nom = new JLabel(nomsImages[i], SwingConstants.CENTER);
            nom.setFont(new Font("Segoe UI Emoji", Font.BOLD, 14));
            nom.setForeground(Color.WHITE);
            carteImg.add(nom, c);

            JButton btnChoisir = creerBoutonStylise("Choisir", COULEUR_SECONDAIRE, Color.WHITE, 12);
            btnChoisir.addActionListener(e -> {
                imageChoisie = chargerImage(CHEMINS_IMAGES[idx]);
                lancerJeu();
            });
            c.insets = new Insets(8, 5, 5, 5);
            carteImg.add(btnChoisir, c);

            panelImages.add(carteImg);
        }

        gbc.insets = new Insets(10, 30, 30, 30);
        panel.add(panelImages, gbc);

        JButton btnRetour = creerBoutonStylise("← Retour", new Color(127, 140, 141), Color.WHITE, 14);
        btnRetour.addActionListener(e -> cardLayout.show(cardPanel, "choixTaille"));
        gbc.insets = new Insets(10, 200, 20, 200);
        panel.add(btnRetour, gbc);

        return panel;
    }

    /**
     *  ÉCRAN 5  JEU
     */
    private JPanel creerEcranJeu() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));
        return panel;
    }

    private void lancerJeu() {
        // Construire le panneau de jeu
        int lignes = modele.getLignes();
        int colonnes = modele.getColonnes();
        boutons = new JButton[lignes][colonnes];

        JPanel panelJeu = (JPanel) cardPanel.getComponent(4);
        panelJeu.removeAll();

        // En-tête
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel titreJeu = new JLabel("🧩 Jeu de Taquin " + tailleGrille + "×" + tailleGrille, SwingConstants.CENTER);
        titreJeu.setFont(new Font("Segoe UI Emoji", Font.BOLD, 20));
        titreJeu.setForeground(Color.WHITE);
        header.add(titreJeu, BorderLayout.CENTER);

        panelJeu.add(header, BorderLayout.NORTH);

        // Grille de jeu
        JPanel panelGrille = new JPanel(new GridLayout(lignes, colonnes, 4, 4));
        panelGrille.setOpaque(false);

        ControllerPuzzle controller = new ControllerPuzzle(modele);

        // Calculer la taille des boutons dynamiquement
        int tailleBouton = Math.min(500 / tailleGrille, 90);

        // Découper l'image si mode image
        BufferedImage[][] fragments = null;
        if (modeImage && imageChoisie != null) {
            fragments = decouperImage(imageChoisie, lignes, colonnes, tailleBouton * lignes, tailleBouton * colonnes);
        }

        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < colonnes; j++) {
                JButton bouton = new JButton();
                bouton.setPreferredSize(new Dimension(tailleBouton, tailleBouton));
                bouton.setActionCommand(i + "," + j);
                bouton.addActionListener(controller);
                // ajout du survol vert
				bouton.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseEntered(MouseEvent e) {

						String cmd = bouton.getActionCommand();
						String[] pos = cmd.split(",");

						int l = Integer.parseInt(pos[0]);
						int c = Integer.parseInt(pos[1]);

						if(modele.estDeplacable(l,c)){
							bouton.setBackground(Color.GREEN);
						}
					}

					@Override
					public void mouseExited(MouseEvent e) {
						afficherGrille(); // remet les bonnes couleurs
					}
				});

                bouton.setFocusPainted(false);
                bouton.setMargin(new Insets(0, 0, 0, 0));
                bouton.setBorder(BorderFactory.createLineBorder(new Color(100, 100, 120), 1));
                bouton.setCursor(new Cursor(Cursor.HAND_CURSOR));
                bouton.setHorizontalAlignment(SwingConstants.CENTER);
                bouton.setVerticalAlignment(SwingConstants.CENTER);

                if (!modeImage || imageChoisie == null) {
                    // Mode chiffres
                    bouton.setFont(new Font("Segoe UI", Font.BOLD, Math.max(32, tailleBouton - 10)));
                }

                boutons[i][j] = bouton;
                panelGrille.add(bouton);
            }
        }

        panelJeu.add(panelGrille, BorderLayout.CENTER);

        // Panneau bas
        JPanel panelBas = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelBas.setOpaque(false);

        labelCoups = new JLabel("Coups : 0");
        labelCoups.setFont(new Font("Segoe UI", Font.BOLD, 16));
        labelCoups.setForeground(COULEUR_OR);

        JButton btnMelanger = creerBoutonStylise("🔀 Mélanger", COULEUR_PRIMAIRE, Color.WHITE, 14);
        btnMelanger.setActionCommand("restart");
        btnMelanger.addActionListener(controller);

        JButton btnMenu = creerBoutonStylise("🏠 Menu", new Color(127, 140, 141), Color.WHITE, 14);
        btnMenu.addActionListener(e -> cardLayout.show(cardPanel, "accueil"));

        panelBas.add(labelCoups);
        panelBas.add(btnMelanger);
        panelBas.add(btnMenu);
        panelJeu.add(panelBas, BorderLayout.SOUTH);

        addKeyListener(controller);
        setFocusable(true);
        this.requestFocusInWindow(); // <--- INDISPENSABLE pour que les touches fonctionnent immédiatement

        // Rafraîchir les images une fois que la grille est réellement affichée (taille réelle des boutons)
        panelGrille.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                afficherGrille();
            }
        });

        cardLayout.show(cardPanel, "jeu");
        panelJeu.revalidate();
        panelJeu.repaint();

        afficherGrille();
        modele.melanger();
    }

    /**
     * MISE À JOUR DE L'AFFICHAGE
     * S'affiche quand le puzzle est Résolu
     */
   @Override
    public void modeleMisAJour(Object source) {
        afficherGrille();
        if (modele.estResolu()) {
            // On prépare le message complet avec des retours à la ligne (\n)
            String message = "🎉 Bravo ! Puzzle résolu en " + modele.getNbCoups() + " coups !\n"
                       + "⏱ Temps de jeu : " + modele.getTempsEcoule() + " secondes !";

            JOptionPane.showMessageDialog(
                this,                 // Parent
                message,              // Le message (Corps du texte)
                "Félicitations !",    // Le titre de la fenêtre
                JOptionPane.INFORMATION_MESSAGE // L'icône
            );
        }
    }
    

    /**
     * Méthode afficher grille qui fait le design de la grille et l'affiche
     */
    private void afficherGrille() {
        if (boutons == null) return;

        for (int i = 0; i < modele.getLignes(); i++) {
            for (int j = 0; j < modele.getColonnes(); j++) {
                int valeur = modele.getValeur(i, j);

                if (valeur == 0) {
                    boutons[i][j].setText("");
                    boutons[i][j].setIcon(null);
                    boutons[i][j].setBackground(new Color(60, 60, 80));
                } else {
                    if (modeImage && imageChoisie != null) {
                        int ligneFragment = (valeur - 1) / modele.getColonnes();
                        int colFragment   = (valeur - 1) % modele.getColonnes();
                        // Taille réelle du bouton
                        int bw = boutons[i][j].getWidth();
                        int bh = boutons[i][j].getHeight();
                        if (bw <= 0) bw = Math.min(500 / tailleGrille, 90);
                        if (bh <= 0) bh = Math.min(500 / tailleGrille, 90);
                        BufferedImage[][] fragments = decouperImage(
                            imageChoisie,
                            modele.getLignes(), modele.getColonnes(),
                            bw * modele.getColonnes(), bh * modele.getLignes()
                        );
                        if (ligneFragment < fragments.length && colFragment < fragments[0].length) {
                            // Redimensionner exactement à la taille du bouton, sans marge
                            Image scaled = fragments[ligneFragment][colFragment]
                                .getScaledInstance(bw, bh, Image.SCALE_SMOOTH);
                            // Dessiner le numéro par-dessus le fragment
                            BufferedImage imgAvecNum = new BufferedImage(bw, bh, BufferedImage.TYPE_INT_ARGB);
                            Graphics2D g2 = imgAvecNum.createGraphics();
                            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                            g2.drawImage(scaled, 0, 0, null);
                            // Fond semi-transparent derrière le numéro
                            int fontSize = Math.max(14, bw / 3);
                            g2.setFont(new Font("Segoe UI", Font.BOLD, fontSize));
                            FontMetrics fm = g2.getFontMetrics();
                            String num = String.valueOf(valeur);
                            int tw = fm.stringWidth(num);
                            int th = fm.getAscent();
                            int px = (bw - tw) / 2;
                            int py = (bh + th) / 2;
                            // Fond noir arrondi
                            g2.setColor(new Color(0, 0, 0, 150));
                            g2.fillRoundRect(px - 6, py - th - 2, tw + 12, th + 8, 8, 8);
                            // Texte blanc
                            g2.setColor(Color.WHITE);
                            g2.drawString(num, px, py);
                            g2.dispose();
                            boutons[i][j].setIcon(new ImageIcon(imgAvecNum));
                            boutons[i][j].setText("");
                            boutons[i][j].setMargin(new Insets(0, 0, 0, 0));
                            boutons[i][j].setBorder(BorderFactory.createLineBorder(new Color(80, 80, 100), 1));
                            boutons[i][j].setBackground(Color.WHITE);
                        }
                    } else {
                        boutons[i][j].setIcon(null);
                        boutons[i][j].setText(String.valueOf(valeur));
                        float hue = (float)(valeur - 1) / (modele.getLignes() * modele.getColonnes());
                        Color couleurTile = Color.getHSBColor(0.6f + hue * 0.3f, 0.7f, 0.9f);
                        boutons[i][j].setBackground(couleurTile);
                        boutons[i][j].setForeground(COULEUR_SOMBRE);
                    }
                }
            }
        }

        if (labelCoups != null) {
            labelCoups.setText("Coups : " + modele.getNbCoups());
        }
    }


    /**
     * UTILITAIRES
     */
    private JButton creerBoutonStylise(String texte, Color fond, Color texteCouleur, int fontSize) {
        JButton btn = new JButton(texte) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(getBackground());
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(new Font("Segoe UI Emoji", Font.BOLD, fontSize));
        btn.setBackground(fond);
        btn.setForeground(texteCouleur);
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setBorder(new EmptyBorder(10, 25, 10, 25));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    /**
     * Pour charger les images quand on choisit le jeu avec les images
     */
    private BufferedImage chargerImage(String chemin) {
        try {
            java.net.URL url = getClass().getResource("/" + chemin);
            if (url != null) {
                return ImageIO.read(url);
            }
        } catch (IOException e) {
        // Silencieux
        }
        return null;
    }

    /**
     * On découpe en fragments l'image choisi selon la taille du puzzle que l'utilisateur a choisi
     */
    private BufferedImage[][] decouperImage(BufferedImage img, int lignes, int colonnes,
                                             int largeurTotale, int hauteurTotale) {
        Image imgScaled = img.getScaledInstance(largeurTotale, hauteurTotale, Image.SCALE_SMOOTH);
        BufferedImage imgBuf = new BufferedImage(largeurTotale, hauteurTotale, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = imgBuf.createGraphics();
        g2d.drawImage(imgScaled, 0, 0, null);
        g2d.dispose();

        int w = largeurTotale / colonnes;
        int h = hauteurTotale / lignes;
        BufferedImage[][] fragments = new BufferedImage[lignes][colonnes];

        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < colonnes; j++) {
                fragments[i][j] = imgBuf.getSubimage(j * w, i * h, w, h);
            }
        }
        return fragments;
    }
}
