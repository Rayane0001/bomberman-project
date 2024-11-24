package fr.univartois.butinfo.r304.bomberman.model.collectibles;

import fr.univartois.butinfo.r304.bomberman.model.movables.Player;
import fr.univartois.butinfo.r304.bomberman.view.Sprite;

/**
 * La classe BonusInvincibility représente un collectible qui rend le joueur temporairement invincible.
 */
public class BonusInvincibility implements ICollectible {

    private final Sprite sprite;

    /**
     * Initialise un BonusInvincibility avec son sprite.
     *
     * @param sprite Le sprite représentant le bonus.
     */
    public BonusInvincibility(Sprite sprite) {
        this.sprite = sprite;
    }

    /**
     * Applique l'effet du bonus au joueur : rend le joueur invincible pour un temps défini.
     *
     * @param player Le joueur qui collecte le bonus.
     */
    @Override
    public void collect(Player player) {
        // Fixe le timestamp pour empêcher de prendre des dégâts immédiatement
        player.setLastHitTime(System.currentTimeMillis());
    }
}