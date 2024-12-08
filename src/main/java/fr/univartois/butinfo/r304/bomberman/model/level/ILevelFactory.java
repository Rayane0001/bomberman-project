package fr.univartois.butinfo.r304.bomberman.model.level;

import fr.univartois.butinfo.r304.bomberman.model.map.IMapGenerator;
import fr.univartois.butinfo.r304.bomberman.model.movables.Player;
import fr.univartois.butinfo.r304.bomberman.model.movables.enemy.IEnemy;

import java.util.List;

/**
 * Interface représentant une usine de niveau pour le jeu Bomberman.
 * Elle permet de créer les ennemis, de gérer les bombes, et de générer la carte du niveau.
 */
public interface ILevelFactory {

    /**
     * Crée les ennemis pour le niveau.
     *
     * @param player Le joueur qui va interagir avec les ennemis.
     * @return Une liste d'ennemis créés.
     */
    List<IEnemy> createEnemy(Player player);

    /**
     * Renvoie l'usine de niveau suivante pour le jeu.
     *
     * @return L'usine de niveau suivante.
     */
    ILevelFactory nextBombermanGameFactory();

    /**
     * Renvoie le générateur de carte pour ce niveau.
     *
     * @return Le générateur de carte.
     */
    IMapGenerator getMapGenerator();

    /**
     * Assigne un certain nombre de bombes au joueur.
     *
     * @param player Le joueur auquel les bombes seront assignées.
     */
    void giveBombs(Player player);

    /**
     * Renvoie le nombre de vies disponibles dans ce niveau.
     *
     * @return Le nombre de vies.
     */
    int getLife();

    /**
     * Renvoie le nombre d'ennemis présents dans ce niveau.
     *
     * @return Le nombre d'ennemis.
     */
    int getNbEnemies();
}
