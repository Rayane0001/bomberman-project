package fr.univartois.butinfo.r304.bomberman.model.map.generator;

import fr.univartois.butinfo.r304.bomberman.model.map.Cell;
import fr.univartois.butinfo.r304.bomberman.model.map.GameMap;
import fr.univartois.butinfo.r304.bomberman.model.map.walls.state.AbstractWallState;
import fr.univartois.butinfo.r304.bomberman.model.map.walls.Wall;
import fr.univartois.butinfo.r304.bomberman.model.map.walls.state.IntactWallState;
import fr.univartois.butinfo.r304.bomberman.view.ISpriteStore;
import fr.univartois.butinfo.r304.bomberman.view.SpriteStore;

/**
 * Classe qui génère une carte de type aléatoire avec des murs destructibles et de la pelouse.
 * Elle hérite de la classe MapGeneratorDecorator et modifie le comportement de la méthode fillMap.
 */
public class RandomMapGenerator extends MapGeneratorDecorator {

    /**
     * L'état par défaut des murs dans la carte générée.
     */
    public static final AbstractWallState DEFAULT_WALL_STATE = new IntactWallState();

    /**
     * Instance de SpriteStore pour récupérer les sprites de la carte.
     */
    private final ISpriteStore spriteStore = SpriteStore.getInstance();

    /**
     * Remplit la carte avec des murs et de la pelouse selon une probabilité.
     * Les murs destructibles ont une probabilité de 30%.
     *
     * @param map La carte du jeu à remplir.
     */
    @Override
    public void fillMap(GameMap map) {
        super.fillMap(map);

        // Remplissage de la carte avec des murs et de la pelouse
        for (int i = 1; i < rows - 1; i++) {
            for (int j = 1; j < cols - 1; j++) {
                if (Math.random() < 0.3) { // Probabilité de 30% pour les murs destructibles
                    map.setAt(i, j, new Cell(new Wall(DEFAULT_WALL_STATE)));
                } else {
                    map.setAt(i, j, new Cell(spriteStore.getSprite("lawn"))); // Pelouse
                }
            }
        }
    }
}
