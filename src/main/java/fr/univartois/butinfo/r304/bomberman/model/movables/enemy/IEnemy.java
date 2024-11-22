package fr.univartois.butinfo.r304.bomberman.model.movables.enemy;

import fr.univartois.butinfo.r304.bomberman.model.IMovable;
import fr.univartois.butinfo.r304.bomberman.model.movables.enemy.strategy.MovementStrategy;

public interface IEnemy extends IMovable {
    void setMovementStrategy(MovementStrategy movementStrategy);
}
