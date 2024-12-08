package fr.univartois.butinfo.r304.bomberman.model.map.walls.state;

import fr.univartois.butinfo.r304.bomberman.model.map.walls.IWallState;

/**
 * Représente l'état d'un mur intact dans le jeu.
 * Cette classe hérite de AbstractWallState et correspond à un mur encore non endommagé.
 */
public class IntactWallState extends AbstractWallState {

    /**
     * Constructeur de l'état de mur intact.
     * Le sprite correspondant au mur intact est récupéré grâce à l'identifiant "intact_wall".
     */
    public IntactWallState() {
        super("intact_wall");
    }

    /**
     * Méthode qui retourne le prochain état du mur intact.
     * Lorsqu'un mur intact est endommagé, il passe à l'état "degradé".
     *
     * @return une instance de DegradedWallState, représentant l'état suivant.
     */
    public IWallState next() {
        return new DegradedWallState();
    }
}
