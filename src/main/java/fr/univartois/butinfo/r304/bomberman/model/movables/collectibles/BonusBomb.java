package fr.univartois.butinfo.r304.bomberman.model.movables.collectibles;

import fr.univartois.butinfo.r304.bomberman.model.BombermanGame;
import fr.univartois.butinfo.r304.bomberman.model.IMovable;
import fr.univartois.butinfo.r304.bomberman.model.movables.AbstractMovable;
import fr.univartois.butinfo.r304.bomberman.model.movables.ICollectible;
import fr.univartois.butinfo.r304.bomberman.model.movables.Player;
import fr.univartois.butinfo.r304.bomberman.model.movables.bomb.Bomb;
import fr.univartois.butinfo.r304.bomberman.model.IBomb;
import fr.univartois.butinfo.r304.bomberman.view.Sprite;

import java.util.LinkedList;
import java.util.List;
import java.util.Random;

/**
 * La classe {@link BonusBomb} représente un bonus qui augmente le nombre de bombes que le joueur peut poser.
 */
public class BonusBomb extends AbstractMovable implements ICollectible {

    static final Random random = new Random();

    /**
     * Crée une nouvelle instance de BonusBomb.
     *
     * @param game Le jeu dans lequel ce bonus existe.
     * @param xPosition La position initiale en x du bonus.
     * @param yPosition La position initiale en y du bonus.
     * @param sprite Le sprite représentant le bonus.
     */
    public BonusBomb(BombermanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
    }

    /**
     * Actions effectuées lorsque le bonus est collecté par un joueur.
     */
    @Override
    public void onCollected() {
        consume(); // Marque le bonus comme consommé.
        game.removeMovable(this); // Supprime le bonus de la map.
    }

    @Override
    public void applyEffect(Player player) {
        player.addBomb(this.getBomb(player));
        this.onCollected();
    }

    /**
     * Indique si cet objet est considéré comme un ennemi.
     *
     * @return Toujours faux pour un bonus.
     */
    @Override
    public boolean isEnemy() {
        return false;
    }

    /**
     * Gestion des collisions pour cet objet.
     * Si un autre objet entre en collision avec ce bonus, il délègue l'action à l'autre objet.
     *
     * @param other L'objet qui entre en collision avec ce bonus.
     */
    @Override
    public void collidedWith(IMovable other) {
        other.hitBonus(this);
    }

    /**
     * Déclenche l'explosion de ce bonus (si nécessaire).
     */
    @Override
    public void explode() {
        //
    }

    /**
     * Gère l'impact de ce bonus avec un ennemi.
     */
    @Override
    public void hitEnemy() {
        game.removeMovable(this); // Supprime le bonus de la carte.
    }

    @Override
    public void hitBonus(ICollectible collectible) {
        // ça n'arrive pas
    }

    /**
     * Retourne une nouvelle bombe pour un joueur spécifique.
     *
     * @param player Le joueur qui collecte ce bonus.
     * @return Une nouvelle instance de bombe.
     */
    public List<IBomb> getBomb(Player player) {
        LinkedList<IBomb> bombs = new LinkedList<>();// Liste des bombes qui devront être ajoutées à la carte.>
        int nbBombs = random.nextInt(12) + 3;
        for (int i = 0; i < nbBombs ; i++) {
            bombs.add(new Bomb(game, player.getX(), player.getY(), 3));
        }
        return bombs;
    }
}
