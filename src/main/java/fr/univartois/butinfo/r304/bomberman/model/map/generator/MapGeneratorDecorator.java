package fr.univartois.butinfo.r304.bomberman.model.map.generator;

import fr.univartois.butinfo.r304.bomberman.model.map.GameMap;
import fr.univartois.butinfo.r304.bomberman.model.map.IMapGenerator;

/**
 * Classe décoratrice pour les générateurs de carte dans le jeu Bomberman.
 * Cette classe permet d'ajouter des fonctionnalités supplémentaires à un générateur de carte existant
 * sans modifier directement la classe du générateur de carte. Elle implémente l'interface {@link IMapGenerator}
 * et délègue l'appel de la méthode {@link IMapGenerator#fillMap(GameMap)} à un générateur de carte sous-jacent.
 */
public abstract class MapGeneratorDecorator implements IMapGenerator {

    /**
     * Nombre de lignes de la carte.
     */
    int rows;

    /**
     * Nombre de colonnes de la carte.
     */
    int cols;

    /**
     * Le générateur de carte sous-jacent.
     */
    IMapGenerator generator = new DefaultMapGenerator();

    /**
     * Remplir la carte avec le générateur de carte sous-jacent.
     * Cette méthode peut être étendue par les classes dérivées pour ajouter des comportements supplémentaires.
     *
     * @param map La carte à remplir.
     */
    @Override
    public void fillMap(GameMap map) {
        // Récupérer la taille de la carte (hauteur et largeur)
        rows = map.getHeight();
        cols = map.getWidth();

        // Appeler le générateur de carte sous-jacent pour remplir la carte
        generator.fillMap(map);
    }
}
