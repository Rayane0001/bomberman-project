package fr.univartois.butinfo.r304.bomberman.model.map.walls;

import fr.univartois.butinfo.r304.bomberman.view.Sprite;

/**
 * Interface représentant l'état d'un mur dans le jeu.
 * Chaque état de mur doit pouvoir fournir un sprite correspondant et indiquer son état suivant.
 */
public interface IWallState {

    /**
     * Retourne le sprite associé à cet état de mur.
     *
     * @return Le sprite représentant visuellement cet état.
     */
    Sprite getSprite();

    /**
     * Retourne l'état suivant du mur.
     * Par exemple, un mur intact peut devenir dégradé, puis cassé.
     *
     * @return Une instance représentant l'état suivant du mur.
     */
    IWallState next();
}
