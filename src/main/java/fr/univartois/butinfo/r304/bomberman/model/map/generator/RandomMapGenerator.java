package fr.univartois.butinfo.r304.bomberman.model.map.generator;

import fr.univartois.butinfo.r304.bomberman.model.map.Cell;
import fr.univartois.butinfo.r304.bomberman.model.map.GameMap;
import fr.univartois.butinfo.r304.bomberman.model.map.walls.state.AbstractWallState;
import fr.univartois.butinfo.r304.bomberman.model.map.walls.Wall;
import fr.univartois.butinfo.r304.bomberman.model.map.walls.state.IntactWallState;
import fr.univartois.butinfo.r304.bomberman.view.ISpriteStore;
import fr.univartois.butinfo.r304.bomberman.view.SpriteStore;

public class RandomMapGenerator extends MapGeneratorDecorator {

    public static final AbstractWallState DEFAULT_WALL_STATE = new IntactWallState();
    private final ISpriteStore spriteStore = SpriteStore.getInstance();

    @Override
    public void fillMap(GameMap map) {
        super.fillMap(map);

        for (int i = 1; i < rows-1; i++) {
            for (int j = 1; j < cols-1; j++) {// Bordures incassables// Murs incassables toutes les deux cases
                if (Math.random() < 0.3) { // Probabilité de 30% pour les murs destructibles
                    map.setAt(i, j, new Cell(new Wall(DEFAULT_WALL_STATE)));
                } else {
                    map.setAt(i, j, new Cell(spriteStore.getSprite("lawn"))); // Pelouse
                }
            }
        }
    }
}
