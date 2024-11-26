package fr.univartois.butinfo.r304.bomberman.model.map.generator;

import fr.univartois.butinfo.r304.bomberman.model.map.Cell;
import fr.univartois.butinfo.r304.bomberman.model.map.GameMap;
import fr.univartois.butinfo.r304.bomberman.model.map.walls.state.IndestructibleWallState;
import fr.univartois.butinfo.r304.bomberman.model.map.walls.state.IntactWallState;
import fr.univartois.butinfo.r304.bomberman.model.map.walls.Wall;

public class GridMapGenerator extends MapGeneratorDecorator {

    @Override
    public void fillMap(GameMap map) {
        super.fillMap(map);
        for (int i = 2; i < rows-2; i+=2) {
            for (int j = 2; j < cols -2; j+=2) {
                if(j % 3==2 ){
                    Cell indestructibleWall = new Cell(new Wall(new IndestructibleWallState()));
                    map.setAt(i, j, indestructibleWall);
                } else  {
                    Cell wall = new Cell(new Wall(new IntactWallState()));
                    map.setAt(i, j, wall);
                }
            }
        }
    }
}

