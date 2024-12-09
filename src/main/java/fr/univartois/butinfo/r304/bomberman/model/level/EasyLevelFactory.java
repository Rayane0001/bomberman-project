package fr.univartois.butinfo.r304.bomberman.model.level;

import fr.univartois.butinfo.r304.bomberman.model.BombermanGame;
import fr.univartois.butinfo.r304.bomberman.model.IEnemy;
import fr.univartois.butinfo.r304.bomberman.model.ILevelFactory;
import fr.univartois.butinfo.r304.bomberman.model.IMapGenerator;
import fr.univartois.butinfo.r304.bomberman.model.map.generator.SecretMapGenerator;
import fr.univartois.butinfo.r304.bomberman.model.movables.Player;
import fr.univartois.butinfo.r304.bomberman.model.movables.bomb.Bomb;
import fr.univartois.butinfo.r304.bomberman.model.movables.enemy.Enemy;
import fr.univartois.butinfo.r304.bomberman.model.movables.enemy.strategy.RandomMovementStrategy;
import fr.univartois.butinfo.r304.bomberman.view.SpriteStore;

import java.util.ArrayList;
import java.util.List;

/**
 * La classe EasyLevelFactory représente une fabrique de niveaux faciles pour le jeu Bomberman.
 */
public class EasyLevelFactory implements ILevelFactory {

    private static final int BOMB_SIZE = 3;

    /**
     * Le nombre de bombes initialement disponibles pour le joueur.
     */
    public static final int DEFAULT_BOMBS = 300;

    /**
     * Le nombre d'ennemis dans le niveau.
     */
    static final int NB_ENEMIES = 3;

    /**
     * Le jeu Bomberman associé à cette fabrique de niveaux.
     */
    private final BombermanGame game;

    /**
     * Le générateur de carte utilisé pour créer les niveaux.
     */
    private final IMapGenerator mapGenerator = new SecretMapGenerator();

    /**
     * Constructeur de la classe EasyLevelFactory.
     *
     * @param game Le jeu Bomberman associé à cette fabrique de niveaux.
     */
    public EasyLevelFactory(BombermanGame game) {
        this.game = game;
    }

    /**
     * Crée les ennemis pour le niveau.
     *
     * @param player Le joueur du jeu.
     * @return Une liste d'ennemis.
     */
    @Override
    public List<IEnemy> createEnemy(Player player) {
        List<IEnemy> enemies = new ArrayList<>();

        for (int i = 0; i < NB_ENEMIES; i++) {
            Enemy enemy = new Enemy(game, 0, 0, SpriteStore.getInstance().getSprite("goblin"));
            enemy.setMovementStrategy(new RandomMovementStrategy(2, game));
            enemies.add(enemy);
        }
        return enemies;
    }

    /**
     * Retourne la fabrique de niveaux suivante pour le jeu Bomberman.
     *
     * @return La fabrique de niveaux suivante.
     */
    @Override
    public ILevelFactory nextBombermanGameFactory() {
        return new NormalLevelFactory(game);
    }

    /**
     * Retourne le générateur de carte utilisé pour créer les niveaux.
     *
     * @return Le générateur de carte.
     */
    @Override
    public IMapGenerator getMapGenerator() {
        return mapGenerator;
    }

    /**
     * Donne des bombes au joueur.
     *
     * @param player Le joueur du jeu.
     */
    @Override
    public void giveBombs(Player player) {
        for (int i = 0; i < DEFAULT_BOMBS; i++) {
            player.addBomb(new Bomb(game, player.getXPosition(), player.getYPosition(), BOMB_SIZE));
        }
    }

    /**
     * Retourne le nombre de vies initiales du joueur.
     *
     * @return Le nombre de vies.
     */
    @Override
    public int getLife() {
        return 5;
    }

    /**
     * Retourne le nombre d'ennemis dans le niveau.
     *
     * @return Le nombre d'ennemis.
     */
    @Override
    public int getNbEnemies() {
        return NB_ENEMIES;
    }
}
