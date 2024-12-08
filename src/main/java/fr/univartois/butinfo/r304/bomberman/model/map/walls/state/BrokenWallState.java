package fr.univartois.butinfo.r304.bomberman.model.map.walls.state;

import fr.univartois.butinfo.r304.bomberman.model.map.walls.IWallState;

/**
 * Représente l'état d'un mur cassé dans le jeu.
 * Cette classe hérite de AbstractWallState et représente un mur cassé qui ne change pas d'état.
 */
public class BrokenWallState extends AbstractWallState {

    /**
     * Constructeur de l'état de mur cassé.
     * Le sprite correspondant au mur cassé est récupéré grâce à l'identifiant "broken_wall".
     */
    public BrokenWallState() {
        super("broken_wall");
    }

    /**
     * Méthode qui retourne le prochain état du mur.
     * Dans le cas du mur cassé, il n'y a pas de prochain état, donc elle retourne null.
     *
     * @return null, car un mur cassé ne peut pas changer d'état.
     */
    public IWallState next() {
        return null;
    }
}
