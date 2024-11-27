package fr.univartois.butinfo.r304.bomberman.model.movables.collectibles;

import fr.univartois.butinfo.r304.bomberman.model.IMovable;
import fr.univartois.butinfo.r304.bomberman.model.movables.Player;

/**
 * Interface représentant un objet collectable dans le jeu
 */
public interface ICollectible extends IMovable {
    /**
     * Action à effectuer lorsque l'objet est collecté.
     */
    void onCollected();

    void applyEffect(Player player);
}