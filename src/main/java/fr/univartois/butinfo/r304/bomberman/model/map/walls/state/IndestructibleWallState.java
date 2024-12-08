package fr.univartois.butinfo.r304.bomberman.model.map.walls.state;

import fr.univartois.butinfo.r304.bomberman.model.map.walls.IWallState;

/**
 * Représente l'état d'un mur indestructible dans le jeu.
 * Cette classe hérite de AbstractWallState et représente un mur qui ne change jamais d'état.
 */
public class IndestructibleWallState extends AbstractWallState {

    /**
     * Constructeur de l'état de mur indestructible.
     * Le sprite correspondant au mur indestructible est récupéré grâce à l'identifiant "wall".
     */
    public IndestructibleWallState() {
        super("wall");
    }

    /**
     * Méthode qui retourne le prochain état du mur indestructible.
     * Un mur indestructible ne change jamais d'état.
     *
     * @return une référence à cet objet, représentant un mur indestructible.
     */
    public IWallState next() {
        return this;
    }
}
