package fr.univartois.butinfo.r304.bomberman.model.movables.enemy;

import fr.univartois.butinfo.r304.bomberman.model.IMovable;
import fr.univartois.butinfo.r304.bomberman.model.movables.enemy.strategy.MovementStrategy;

/**
 * L'interface {@link IEnemy} représente un ennemi dans le jeu.
 * Elle étend l'interface {@link IMovable} et ajoute la possibilité
 * de définir une stratégie de mouvement pour l'ennemi.
 */
public interface IEnemy extends IMovable {

    /**
     * Définit la stratégie de mouvement de l'ennemi.
     *
     * @param movementStrategy La stratégie de mouvement à appliquer.
     */
    void setMovementStrategy(MovementStrategy movementStrategy);
}
