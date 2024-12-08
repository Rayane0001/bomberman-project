package fr.univartois.butinfo.r304.bomberman.model.movables.bomb;

import fr.univartois.butinfo.r304.bomberman.model.IMovable;
import fr.univartois.butinfo.r304.bomberman.model.map.Cell;
import fr.univartois.butinfo.r304.bomberman.view.Sprite;

/**
 * Cette interface définit le comportement d'une bombe dans le jeu Bomberman.
 * Elle étend l'interface IMovable pour permettre le déplacement et la gestion des collisions.
 */
public interface IBomb extends IMovable {

    /**
     * Dépose la bombe sur une cellule spécifique du jeu.
     *
     * @param cell La cellule où la bombe doit être déposée
     */
    void drop(Cell cell);

    /**
     * Déclenche l'explosion de la bombe.
     */
    void explode();

    /**
     * Retourne la taille de l'explosion de la bombe.
     *
     * @return La taille de l'explosion en nombre de cases
     */
    int getExplosionSize();

    /**
     * Définit la taille de l'explosion de la bombe.
     *
     * @param size La nouvelle taille de l'explosion en nombre de cases
     */
    void setExplosionSize(int size);

    /**
     * Modifie le sprite de la bombe.
     *
     * @param sprite Le nouveau sprite à utiliser pour la bombe
     */
    void setBombSprite(Sprite sprite);

    /**
     * Récupère le sprite actuel de la bombe.
     *
     * @return Le sprite actuel de la bombe
     */
    Sprite getBombSprite();

    /**
     * Définit le sprite de l'entité.
     * Méthode héritée de IMovable.
     *
     * @param sprite Le nouveau sprite à utiliser
     */
    void setSprite(Sprite sprite);

    /**
     * Définit le moment où la bombe a été déposée.
     *
     * @param time Le temps en millisecondes où la bombe a été déposée
     */
    void setTimeWhenDropped(long time);
}
