package fr.univartois.butinfo.r304.bomberman.model.map.walls.state;

import fr.univartois.butinfo.r304.bomberman.model.map.walls.IWallState;
import fr.univartois.butinfo.r304.bomberman.view.ISpriteStore;
import fr.univartois.butinfo.r304.bomberman.view.Sprite;
import fr.univartois.butinfo.r304.bomberman.view.SpriteStore;

/**
 * Classe abstraite représentant l'état d'un mur dans le jeu.
 * Elle implémente l'interface IWallState et contient un sprite pour l'affichage du mur.
 */
public abstract class AbstractWallState implements IWallState {

    /**
     * Instance du magasin de sprites utilisé pour récupérer les images des murs.
     */
    public static final ISpriteStore sp = SpriteStore.getInstance();

    /**
     * Sprite représentant l'état du mur.
     */
    protected Sprite sprite;

    /**
     * Constructeur de l'état du mur.
     *
     * @param identifier L'identifiant du sprite à récupérer dans le magasin de sprites.
     */
    protected AbstractWallState(String identifier) {
        sprite = sp.getSprite(identifier);
    }

    /**
     * Récupère le sprite représentant l'état du mur.
     *
     * @return Le sprite de l'état du mur.
     */
    @Override
    public Sprite getSprite() {
        return sprite;
    }

    /**
     * Définit un nouveau sprite pour l'état du mur.
     *
     * @param sprite Le nouveau sprite à affecter à l'état du mur.
     */
    public void setSprite(Sprite sprite) {
        this.sprite = sprite;
    }
}
