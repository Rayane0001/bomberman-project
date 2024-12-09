package fr.univartois.butinfo.r304.bomberman.model.movables.bomb;

import fr.univartois.butinfo.r304.bomberman.model.BombermanGame;
import fr.univartois.butinfo.r304.bomberman.model.IMovable;
import fr.univartois.butinfo.r304.bomberman.model.IBomb;
import fr.univartois.butinfo.r304.bomberman.model.movables.ICollectible;
import fr.univartois.butinfo.r304.bomberman.model.map.Cell;
import fr.univartois.butinfo.r304.bomberman.model.map.walls.Wall;
import fr.univartois.butinfo.r304.bomberman.model.movables.AbstractMovable;
import fr.univartois.butinfo.r304.bomberman.view.ISpriteStore;
import fr.univartois.butinfo.r304.bomberman.view.Sprite;
import fr.univartois.butinfo.r304.bomberman.view.SpriteStore;

import java.util.Objects;


import static java.lang.System.currentTimeMillis;

/**
 * Cette classe représente une bombe dans le jeu Bomberman.
 * Une bombe peut être posée par un joueur et explose après un certain temps,
 * créant une explosion qui se propage dans plusieurs directions.
 */
public class Bomb extends AbstractMovable implements IBomb {

    /**
     * Durée de vie de la bombe en millisecondes (1.7 seconde).
     */
    public static final long BOMB_LIFESPAN = 1700;

    /**
     * Le gestionnaire de sprites utilisé pour les ressources graphiques.
     */
    public static final ISpriteStore spriteStore = SpriteStore.getInstance();

    /**
     * La taille de l'explosion en nombre de cases.
     */
    private int explosionSize;

    /**
     * Le moment où la bombe a été posée (en millisecondes).
     */
    private long timeWhenDropped;

    /**
     * Crée une nouvelle bombe avec un sprite spécifique et une taille d'explosion définie.
     *
     * @param game Le jeu Bomberman auquel cette bombe est liée.
     * @param xPosition La position en X où la bombe est placée.
     * @param yPosition La position en Y où la bombe est placée.
     * @param bombSprite La sprite de l'explosion qui sera affichée après l'explosion.
     * @param explosionSize La taille de l'explosion (en nombre de cases).
     * <p>
     * L'attribut sprite est par défaut initialisé par {@link SpriteStore}
     * avec pour sprite le sprite "bomb".
     * </p>
     */
    public Bomb(BombermanGame game, double xPosition, double yPosition, Sprite bombSprite, int explosionSize) {
        super(game, xPosition, yPosition, bombSprite);
        this.explosionSize = explosionSize;
    }

    /**
     * Create a new instance of Bomb without bombSprite given using default bomb.png
     * @param game the game
     * @param xPosition the x position
     * @param yPosition the y position
     * @param explosionSize the explosion size
     */
    public Bomb(BombermanGame game, double xPosition, double yPosition, int explosionSize) {
        this(game, xPosition, yPosition, spriteStore.getSprite("bomb"), explosionSize);
    }


    /**
     * Gère le déplacement de la bombe. Si le temps écoulé depuis le dépôt de la bombe dépasse
     * BOMB_LIFESPAN, la bombe explose.
     *
     * @param delta Le temps écoulé depuis la dernière mise à jour.
     * @return Toujours true, car la bombe ne bouge pas, mais peut exploser.
     */
    @Override
    public boolean move(long delta) {
        // Vérifie si le temps écoulé depuis le dépôt de la bombe dépasse BOMB_LIFESPAN
        long elapsedTime = currentTimeMillis() - timeWhenDropped;
        if (elapsedTime > BOMB_LIFESPAN) {
            explode(); // Déclenche l'explosion si le temps est écoulé
        }
        return true; // La bombe ne se déplace pas, donc toujours vrai
    }


    /**
     * Gère la collision de la bombe avec un autre objet mobile.
     * Dans cette implémentation, ne fait rien.
     *
     * @param other L'objet mobile avec lequel la bombe entre en collision.
     */
    @Override
    public void collidedWith(IMovable other) {
        //
    }

    /**
     * Déclenche l'explosion de la bombe, en créant une explosion à sa position et
     * en répandant l'explosion dans plusieurs directions selon sa taille.
     */
    @Override
    public void explode() {
        game.addMovable(new Explosion(game, getX(), getY()));

        for (int direction = 0; direction < 4; direction++) {
            spreadExplosion(direction, getX(), getY(), 0, getHeight());
        }
        game.removeMovable(this);
    }

    /**
     * Répand l'explosion dans une direction donnée jusqu'à atteindre la taille définie
     * de l'explosion ou un obstacle (comme un mur).
     *
     * @param direction La direction dans laquelle l'explosion se propage (0 : droite, 1 : gauche, 2 : bas, 3 : haut).
     * @param x La position X actuelle de l'explosion.
     * @param y La position Y actuelle de l'explosion.
     * @param iteration Le nombre d'itérations d'explosion (taille de l'explosion).
     * <p>
     * J'ai décidé de faire une implémentation récursive ! Cette méthode facilitera
     * l'implémentation des different types d'explosion.
     * </p>
     */
    public void spreadExplosion(int direction, int x, int y, int iteration, int cellSize) {
        int limitMaxX = game.getWidth() - getWidth();
        int limitMaxY = game.getHeight() - getHeight();

        iteration++;
        if (iteration > explosionSize) {
            return;  // On arrête la propagation de l'explosion si la taille maximale est atteinte.
        }

        // Mise à jour des coordonnées selon la direction
        switch (direction) {
            case 0: x += cellSize; break; // droite
            case 1: x -= cellSize; break; // gauche
            case 2: y += cellSize; break; // bas
            case 3: y -= cellSize; break; // haut
            default: break;
        }

        if ((x < 0) || (x > limitMaxX) || (y < 0) || (y > limitMaxY)) {
            return;  // On a atteint la limite de la carte.
        }

        game.addMovable(new Explosion(game, x, y));

        // Vérification de la cellule actuelle pour voir s'il y a un mur.
        Cell currentCell = game.getCellAt(x, y);
        if (currentCell.getWall() != null) {
            currentCell.getWall().nextState(); // Le mur passe à l'état suivant.
            Wall replace = currentCell.getWall(); // Le mur qui a été détruit.

            // Si le mur a été complètement détruit, on remplace par un bonus ou un sol.
            if (replace.getState() == null) {
                // On passe les coordonnées (x, y) et le jeu 'game' à generateBonus().
                replace.generateBonus(game, x, y);  // Générer un bonus aléatoire pour ce mur
                ICollectible bonus = replace.getBonus(); // Récupérer le bonus généré

                if (bonus != null) {
                    // ajouter le bonus contenu dans le mur au jeu
                    game.addMovable(bonus);
                }

                currentCell.replaceBy(new Cell(spriteStore.getSprite("lawn")));

            } else {
                // Si le mur n'est pas détruit complètement, on garde l'état suivant du mur.
                currentCell.replaceBy(new Cell(replace));
            }

            return; // On arrête la propagation de l'explosion, car un mur a été détruit.
        }

        // Si aucun mur n'est rencontré, continue à propager l'explosion dans la même direction.
        spreadExplosion(direction, x, y, iteration, cellSize);
    }

    /**
     * Méthode appelée lorsque la bombe touche un ennemi.
     * Dans cette implémentation, ne fait rien.
     */
    @Override
    public void hitEnemy() {
        //
    }

    @Override
    public void hitBonus(ICollectible collectible) {
        //collectible.onCollected(); // en vrai on à pas décidé de ce qu'on faisait si on pose une bombe sur un bonus, mais normalement ça n'arrive pas
    }

    public void drop(Cell cell) {
        timeWhenDropped = currentTimeMillis();

        int x = cell.getColumn() * cell.getWidth();
        int y = cell.getRow() * cell.getHeight();

        setX(x);
        setY(y);

        game.addMovable(this);
    }

    @Override
    public int getExplosionSize() {
        return explosionSize;
    }

    @Override
    public void setExplosionSize(int size) {
        this.explosionSize = size;
    }

    @Override
    public void setBombSprite(Sprite sprite) {
        super.setSprite(sprite);
    }

    @Override
    public Sprite getBombSprite() {
        return super.getSprite();
    }

    @Override
    public void setTimeWhenDropped(long time) {
        this.timeWhenDropped = time;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        if (!super.equals(object)) return false;
        Bomb bomb = (Bomb) object;
        return timeWhenDropped == bomb.timeWhenDropped && explosionSize == bomb.explosionSize;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), timeWhenDropped, explosionSize);
    }

    public BombermanGame getGame() {
        return game;
    }
}
