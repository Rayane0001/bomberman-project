package fr.univartois.butinfo.r304.bomberman.model.movables;

import fr.univartois.butinfo.r304.bomberman.view.Sprite;

public interface IPlayerState {
    /**
     * Retourne le sprite associé à cet état du joueur.
     *
     * @return Le sprite représentant visuellement cet état.
     */
    Sprite getSprite();

    /**
     * Retourne l'état suivant du joueur.
     *
     * @return Une instance représentant l'état suivant du joueur.
     */
    IPlayerState next();

    IPlayerState hurt();

    IPlayerState protect();
}
