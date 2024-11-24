package fr.univartois.butinfo.r304.bomberman.model.map.walls;

import fr.univartois.butinfo.r304.bomberman.model.collectibles.ICollectible;
import fr.univartois.butinfo.r304.bomberman.model.map.walls.state.*;
import fr.univartois.butinfo.r304.bomberman.view.Sprite;

/**
 * La classe {@link Wall} représente un mur de briques sur la carte du jeu.
 * Il s'agit d'un élément qui ne peut pas être traversé, mais qui peut être détruit par
 * une explosion.
 *
 * @author Romain Wallon
 *
 * @version 0.1.0
 */
public final class Wall {

    /**
     * Le sprite représentant ce mur sur la carte.
     */
    private Sprite sprite;

    /**
     * L'état actuel du mur.
     */
    private IWallState state;

    /**
     * Le bonus attribué au mur, ou null s'il n'y a pas de bonus.
     */
    private final ICollectible bonus;

    /**
     * Retourne le bonus du mur.
     *
     * @return Le bonus, ou null s'il n'y en a pas.
     */
    public ICollectible getBonus() {
        return bonus;
    }

    /**
     * Détermine si le mur contient un bonus.
     *
     * @return true si un bonus est présent, false sinon.
     */
    public boolean hasBonus() {
        return bonus != null;
    }

    /**
     * Crée une nouvelle instance de Wall.
     *
     * @param state L'état initial du mur.
     * @param bonus Le bonus associé à ce mur (peut être null).
     */
    public Wall(State state, ICollectible bonus) {
        switch (state) {
            case INDESTRUCTIBLE:
                this.state = new IndestructibleWallState();
                break;
            case INTACT:
                this.state = new IntactWallState();
                break;
            case DEGRADED:
                this.state = new DegradedWallState();
                break;
            case BROKEN:
                this.state = new BrokenWallState();
                break;
            default:
                this.state = new IntactWallState();
        }
        this.sprite = this.state.getSprite();
        this.bonus = bonus;
    }

    /**
     * Crée un mur sans bonus, avec un état par défaut.
     *
     * @param state L'état initial du mur.
     */
    public Wall(State state) {
        this(state, null);
    }

    /**
     * Donne le sprite représentant ce mur sur la carte.
     *
     * @return Le sprite représentant ce mur sur la carte.
     */
    public Sprite getSprite() {
        return sprite;
    }

    public void setSprite(Sprite sprite) {
        this.sprite = sprite;
    }

    public void nextState() {
        state = state.next();
        if (state != null) {
            setSprite(state.getSprite());
        }
    }

    public IWallState getState() {
        return state;
    }
}