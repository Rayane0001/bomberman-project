package fr.univartois.butinfo.r304.bomberman.model.movables.enemy.strategy;


import fr.univartois.butinfo.r304.bomberman.model.movables.enemy.IEnemy;

public interface MovementStrategy {

    /**
     * Calcule les vitesses horizontale et verticale à appliquer à l'ennemi.
     *
     * @param enemy L'ennemi pour lequel on calcule les vitesses.
     */
    void calculateMovement(IEnemy enemy);
}
