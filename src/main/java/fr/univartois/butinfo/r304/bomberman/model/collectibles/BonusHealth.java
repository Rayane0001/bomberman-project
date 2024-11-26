package fr.univartois.butinfo.r304.bomberman.model.collectibles;

import fr.univartois.butinfo.r304.bomberman.model.BombermanGame;
import fr.univartois.butinfo.r304.bomberman.model.IMovable;
import fr.univartois.butinfo.r304.bomberman.model.movables.AbstractMovable;
import fr.univartois.butinfo.r304.bomberman.model.movables.Player;
import fr.univartois.butinfo.r304.bomberman.view.Sprite;
import fr.univartois.butinfo.r304.bomberman.view.SpriteStore;

/**
 * La classe {@link BonusHealth} représente un bonus qui augmente la santé du joueur.
 */
public class BonusHealth extends AbstractMovable implements ICollectible {

    /**
     * Crée une nouvelle instance de BonusHealth.
     *
     * @param game      Le jeu dans lequel ce bonus existe.
     * @param xPosition La position initiale en x du bonus.
     * @param yPosition La position initiale en y du bonus.
     * @param sprite    Le sprite représentant le bonus.
     */
    public BonusHealth(BombermanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
    }

    private final SpriteStore spriteStore = SpriteStore.getInstance();

    /**
     * Actions effectuées lorsque le bonus est collecté par un joueur.
     */
    @Override
    public void onCollected() {
        consume(); // Marque le bonus comme consommé.
        game.removeMovable(this); // Supprime le bonus de la map.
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
        other.collidedWith(this);
    }

    /**
     * Déclenche l'explosion de ce bonus (si nécessaire).
     */
    @Override
    public void explode() {
        game.removeMovable(this); // Supprime le bonus de la carte.
    }

    /**
     * Gère l'impact de ce bonus avec un ennemi.
     */
    @Override
    public void hitEnemy() {
        game.removeMovable(this); // Supprime le bonus de la carte.
    }

    /**
     * Applique l'effet de régénération de santé à un joueur.
     *
     * @param player Le joueur qui collecte le bonus.
     */
    public void applyEffect(Player player) {
        player.getLivesProperty().set(player.getLives() + 2); // Augmente la santé du joueur de 2.
    }

    @Override
    public Sprite getSprite() {
        // Retourne le sprite associé au bonus de bombe
        return spriteStore.getSprite("health_bonus");
    }
}