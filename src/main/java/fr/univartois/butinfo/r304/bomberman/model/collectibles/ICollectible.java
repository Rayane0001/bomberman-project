package fr.univartois.butinfo.r304.bomberman.model.collectibles;

import fr.univartois.butinfo.r304.bomberman.model.IMovable;
import fr.univartois.butinfo.r304.bomberman.model.movables.Player;
import fr.univartois.butinfo.r304.bomberman.view.Sprite;

/**
 * Interface représentant un objet collectable dans le jeu
 */
public interface ICollectible extends IMovable {
    /**
     * Action à effectuer lorsque l'objet est collecté.
     */
    void onCollected();
}