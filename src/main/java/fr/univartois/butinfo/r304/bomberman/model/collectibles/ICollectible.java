package fr.univartois.butinfo.r304.bomberman.model.collectibles;

import fr.univartois.butinfo.r304.bomberman.model.movables.Player;

/**
 * Interface définissant le comportement des objets collectables.
 */
public interface ICollectible {

    /**
     * Méthode appelée lorsque le joueur collecte l'objet.
     *
     * @param player Le joueur qui collecte l'objet.
     */
    void collect(Player player);
}