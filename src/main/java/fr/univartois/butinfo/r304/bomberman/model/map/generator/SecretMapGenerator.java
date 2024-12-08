package fr.univartois.butinfo.r304.bomberman.model.map.generator;

import fr.univartois.butinfo.r304.bomberman.model.map.Cell;
import fr.univartois.butinfo.r304.bomberman.model.map.GameMap;
import fr.univartois.butinfo.r304.bomberman.model.map.walls.Wall;
import fr.univartois.butinfo.r304.bomberman.model.map.walls.state.IntactWallState;

/**
 * Classe qui génère une carte secrète avec des sections de murs disposées de manière particulière.
 * Elle hérite de la classe MapGeneratorDecorator et modifie le comportement de la méthode fillMap.
 */
public class SecretMapGenerator extends MapGeneratorDecorator {

    /**
     * Remplie une section de la carte avec des murs destructibles.
     *
     * @param map La carte du jeu à remplir.
     * @param row La ligne de départ pour cette section.
     * @param col La colonne de départ pour cette section.
     */
    private void fillSection(GameMap map, int row, int col) {
        for (int i = 0; i + row < rows - 2 && i <= 2; i++) {
            for (int j = 0; j + col < cols - 2 && j <= 12; j += 2) {
                Cell wall = new Cell(new Wall(new IntactWallState()));
                map.setAt(i + row, j + col, wall);
            }
        }
    }

    /**
     * Remplie une section spéciale de la carte avec des murs, en évitant certaines positions.
     *
     * @param map La carte du jeu à remplir.
     * @param row La ligne de départ pour cette section.
     * @param col La colonne de départ pour cette section.
     */
    private void fillSpecialSection(GameMap map, int row, int col) {
        int i = 3;
        for (int j = 0; j + col < cols - 2 && j <= 12; j++) {
            if (!(j == 3 || j == 4 || j == 6 || j == 8 || j == 9)) {
                Cell wall = new Cell(new Wall(new IntactWallState()));
                map.setAt(i + row, j + col, wall);
            }
        }
    }

    /**
     * Remplie la carte avec des sections secrètes en utilisant les méthodes fillSection et fillSpecialSection.
     *
     * @param map La carte du jeu à remplir.
     */
    @Override
    public void fillMap(GameMap map) {
        super.fillMap(map);

        for (int row = 2; row < rows - 2; row += 5) {
            for (int col = 3; col < cols - 2; col += 17) {
                fillSection(map, row, col);
                fillSpecialSection(map, row, col);
            }
        }
    }
}
