package fr.univartois.butinfo.r304.bomberman.model.collectibles;

import fr.univartois.butinfo.r304.bomberman.model.movables.Player;

public interface ICollectible {
    /**
     * Déclenche l'effet du collectible lorsqu'un joueur entre en contact avec lui.
     *
     * @param player Le joueur qui récupère le collectible.
     */
    void collect(Player player);
}