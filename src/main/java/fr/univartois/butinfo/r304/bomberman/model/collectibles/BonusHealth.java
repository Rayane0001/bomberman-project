package fr.univartois.butinfo.r304.bomberman.model.collectibles;

import fr.univartois.butinfo.r304.bomberman.model.movables.Player;
import fr.univartois.butinfo.r304.bomberman.view.Sprite;

/**
 * La classe BonusHealth représente un collectible qui augmente les points de vie du joueur.
 */
public class BonusHealth implements ICollectible {

    private final Sprite sprite;

    /**
     * Initialise un BonusHealth avec son sprite.
     *
     * @param sprite Le sprite représentant le bonus.
     */
    public BonusHealth(Sprite sprite) {
        this.sprite = sprite;
    }

    /**
     * Applique l'effet du bonus au joueur : augmente ses vies de +1.
     *
     * @param player Le joueur qui collecte le bonus.
     */
    @Override
    public void collect(Player player) {
        player.getLivesProperty().set(player.getLives() + 1); // Augmente les points de vie
    }
}