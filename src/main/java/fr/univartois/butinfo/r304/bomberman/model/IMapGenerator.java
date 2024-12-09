package fr.univartois.butinfo.r304.bomberman.model;

import fr.univartois.butinfo.r304.bomberman.model.map.GameMap;

/**
 * Interface représentant un générateur de carte pour le jeu Bomberman.
 * Les implémentations de cette interface définissent comment remplir une carte avec des éléments spécifiques.
 */
public interface IMapGenerator {

    /**
     * Remplit la carte spécifiée avec des éléments de jeu (murs, pelouse, etc.).
     *
     * @param map La carte à remplir.
     */
    void fillMap(GameMap map);
}
