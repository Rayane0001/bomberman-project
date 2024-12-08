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
 * Générateur de carte en forme d'île pour le jeu Bomberman.
 * Cette classe génère une carte avec des murs indestructibles disposés en bordure de la carte
 * et de petites "îles" de murs indestructibles à l'intérieur. Des murs destructibles sont également
 * ajoutés de manière aléatoire pour former des ponts entre les îles.
 */
public class IslandMapGenerator implements IMapGenerator {

    /**
     * Le magasin de sprites utilisé pour obtenir les images des éléments de la carte.
     */
    private final ISpriteStore spriteStore = SpriteStore.getInstance();

    /**
     * Remplir la carte avec des murs indestructibles sur les bords, des îles de murs indestructibles à l'intérieur,
     * des murs destructibles formant des ponts, et de la pelouse.
     *
     * @param map La carte du jeu à remplir.
     */
    @Override
    public void fillMap(GameMap map) {
        int rows = map.getHeight();
        int cols = map.getWidth();

        // Remplir la carte avec des murs sur les bords et des murs indestructibles à certains endroits
        // Forme des îles avec des murs indestructibles et des ponts avec des murs destructibles.
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (i == 0 || i == rows - 1 || j == 0 || j == cols - 1) {
                    // Bordures incassables
                    map.setAt(i, j, new Cell(new Wall(new IndestructibleWallState())));
                } else if ((i % 6 == 0 && j % 6 == 0) || (i % 6 == 2 && j % 6 == 2)) {
                    // Petites îles de murs indestructibles
                    map.setAt(i, j, new Cell(new Wall(new IndestructibleWallState())));
                } else if (Math.random() < 0.3) {
                    // Murs destructibles formant des ponts
                    map.setAt(i, j, new Cell(new Wall(new IntactWallState())));
                } else {
                    // Pelouse
                    map.setAt(i, j, new Cell(spriteStore.getSprite("lawn")));
                }
            }
        }
    }
}