package fr.univartois.butinfo.r304.bomberman.model;

import fr.univartois.butinfo.r304.bomberman.model.map.GameMap;
import fr.univartois.butinfo.r304.bomberman.model.movables.enemy.IEnemy;

import java.util.List;


public interface AbstractBombermanGameFactory {
    List<IEnemy> createEnemy();
    GameMap createMap();
    AbstractBombermanGameFactory nextBombermanGameFactory();
}
