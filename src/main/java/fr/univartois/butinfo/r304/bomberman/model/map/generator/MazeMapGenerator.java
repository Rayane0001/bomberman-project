package fr.univartois.butinfo.r304.bomberman.model.map.generator;

import fr.univartois.butinfo.r304.bomberman.model.map.Cell;
import fr.univartois.butinfo.r304.bomberman.model.map.GameMap;
import fr.univartois.butinfo.r304.bomberman.model.map.IMapGenerator;
import fr.univartois.butinfo.r304.bomberman.model.map.walls.state.IndestructibleWallState;
import fr.univartois.butinfo.r304.bomberman.model.map.walls.state.IntactWallState;
import fr.univartois.butinfo.r304.bomberman.model.map.walls.Wall;
import fr.univartois.butinfo.r304.bomberman.view.ISpriteStore;
import fr.univartois.butinfo.r304.bomberman.view.SpriteStore;

/**
 * Générateur de cartes de type labyrinthe pour le jeu Bomberman.
 * Ce générateur crée une carte avec des murs incassables formant un labyrinthe
 * et des murs destructibles ajoutés de manière aléatoire.
 */
public class MazeMapGenerator implements IMapGenerator {

    private final ISpriteStore spriteStore = SpriteStore.getInstance();

    /**
     * Remplit la carte avec un labyrinthe, des murs incassables et des murs destructibles.
     * La carte a des bordures incassables et un agencement de murs incassables
     * formant un labyrinthe, avec quelques murs destructibles placés de manière aléatoire.
     *
     * @param map La carte à remplir.
     */
    @Override
    public void fillMap(GameMap map) {
        int rows = map.getHeight();
        int cols = map.getWidth();

        // Remplissage de la carte
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                // Bordures incassables
                if (i == 0 || i == rows - 1 || j == 0 || j == cols - 1) {
                    map.setAt(i, j, new Cell(new Wall(new IndestructibleWallState()))); // Bordures incassables
                }
                // Mur incassable formant un labyrinthe
                else if ((i % 4 == 0 || j % 4 == 0) && Math.random() < 0.6) {
                    map.setAt(i, j, new Cell(new Wall(new IndestructibleWallState()))); // Murs incassables pour le labyrinthe
                }
                // Mur destructible
                else if (Math.random() < 0.2) {
                    map.setAt(i, j, new Cell(new Wall(new IntactWallState()))); // Murs destructibles aléatoires
                }
                // Pelouse
                else {
                    map.setAt(i, j, new Cell(spriteStore.getSprite("lawn"))); // Pelouse
                }
            }
        }
    }
}
