package fr.univartois.butinfo.r304.bomberman.model.map.walls.state;

import fr.univartois.butinfo.r304.bomberman.model.map.walls.IWallState;

/**
 * Représente l'état d'un mur dégradé dans le jeu.
 * Cette classe hérite de AbstractWallState et représente un mur qui peut se dégrader en un mur cassé.
 */
public class DegradedWallState extends AbstractWallState {

    /**
     * Constructeur de l'état de mur dégradé.
     * Le sprite correspondant au mur dégradé est récupéré grâce à l'identifiant "degraded_wall".
     */
    public DegradedWallState() {
        super("degraded_wall");
    }

    /**
     * Méthode qui retourne le prochain état du mur dégradé.
     * Un mur dégradé se transforme en un mur cassé.
     *
     * @return un nouvel objet BrokenWallState, représentant un mur cassé.
     */
    public IWallState next() {
        return new BrokenWallState();
    }
}
