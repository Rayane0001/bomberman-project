package fr.univartois.butinfo.r304.bomberman.model.level;

import fr.univartois.butinfo.r304.bomberman.model.map.IMapGenerator;
import fr.univartois.butinfo.r304.bomberman.model.movables.Player;
import fr.univartois.butinfo.r304.bomberman.model.movables.enemy.IEnemy;

import java.util.List;


public interface ILevelFactory {
    List<IEnemy> createEnemy(Player player);
    ILevelFactory nextBombermanGameFactory();
    IMapGenerator getMapGenerator();
    void giveBombs(Player player);
    int getLife();

    int getNbEnemies();
}
