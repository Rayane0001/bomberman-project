package fr.univartois.butinfo.r304.bomberman.model.map.generator;

import fr.univartois.butinfo.r304.bomberman.model.map.Cell;
import fr.univartois.butinfo.r304.bomberman.model.map.GameMap;
import fr.univartois.butinfo.r304.bomberman.model.map.IMapGenerator;
import fr.univartois.butinfo.r304.bomberman.model.map.walls.state.IndestructibleWallState;
import fr.univartois.butinfo.r304.bomberman.model.map.walls.Wall;
import fr.univartois.butinfo.r304.bomberman.view.ISpriteStore;
import fr.univartois.butinfo.r304.bomberman.view.SpriteStore;

/**
 * Générateur de carte par défaut pour le jeu Bomberman.
 * Cette classe génère une carte avec des murs indestructibles autour de la carte
 * et de la pelouse à l'intérieur.
 */
public class DefaultMapGenerator implements IMapGenerator {

    /**
     * Le magasin de sprites utilisé pour obtenir les images des éléments de la carte.
     */
    private final ISpriteStore spriteStore = SpriteStore.getInstance();

    /**
     * Remplit la carte avec des murs indestructibles sur les bords et de la pelouse à l'intérieur.
     *
     * @param map La carte du jeu à remplir.
     */
    @Override
    public void fillMap(GameMap map) {
        int rows = map.getHeight();
        int cols = map.getWidth();

        // Remplir la carte avec des murs sur les bords et de la pelouse à l'intérieur
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (i == 0 || i == rows - 1 || j == 0 || j == cols - 1) {
                    // Bordures incassables
                    map.setAt(i, j, new Cell(new Wall(new IndestructibleWallState())));
                } else {
                    // Pelouse à l'intérieur
                    map.setAt(i, j, new Cell(spriteStore.getSprite("lawn")));
                }
            }
        }
    }
}