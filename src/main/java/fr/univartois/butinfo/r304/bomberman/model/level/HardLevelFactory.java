package fr.univartois.butinfo.r304.bomberman.model.level;

import fr.univartois.butinfo.r304.bomberman.model.BombermanGame;
import fr.univartois.butinfo.r304.bomberman.model.IEnemy;
import fr.univartois.butinfo.r304.bomberman.model.ILevelFactory;
import fr.univartois.butinfo.r304.bomberman.model.IMapGenerator;
import fr.univartois.butinfo.r304.bomberman.model.map.generator.MazeMapGenerator;
import fr.univartois.butinfo.r304.bomberman.model.movables.Player;
import fr.univartois.butinfo.r304.bomberman.model.movables.bomb.Bomb;
import fr.univartois.butinfo.r304.bomberman.model.movables.bomb.special.HorizontalBomb;
import fr.univartois.butinfo.r304.bomberman.model.movables.bomb.special.VerticalBomb;
import fr.univartois.butinfo.r304.bomberman.model.movables.enemy.Enemy;
import fr.univartois.butinfo.r304.bomberman.model.movables.enemy.EnemyHPDecorator;
import fr.univartois.butinfo.r304.bomberman.model.movables.enemy.strategy.ChaseMovementStrategy;
import fr.univartois.butinfo.r304.bomberman.model.movables.enemy.strategy.RandomMovementStrategy;
import fr.univartois.butinfo.r304.bomberman.view.SpriteStore;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Classe permettant de créer un niveau difficile pour le jeu Bomberman.
 * Ce niveau inclut la création des ennemis, des bombes et du générateur de carte.
 */
public class HardLevelFactory implements ILevelFactory {

    /**
     * La taille des bombes.
     */
    private static final int BOMB_SIZE = 5;

    /**
     * Le nombre de bombes initialement disponibles pour le joueur.
     */
    public static final int DEFAULT_BOMBS = 30;

    /**
     * Le nombre d'ennemis à créer pour ce niveau.
     */
    static final int NB_ENEMIES = 5;

    /**
     * Le jeu Bomberman.
     */
    private final BombermanGame game;

    /**
     * Le générateur de carte pour ce niveau.
     */
    private final IMapGenerator mapGenerator = new MazeMapGenerator();

    /**
     * Générateur de nombres aléatoires.
     */
    public static final Random random = new Random();

    /**
     * Constructeur de la classe HardLevelFactory.
     *
     * @param game Le jeu Bomberman.
     */
    public HardLevelFactory(BombermanGame game) {
        this.game = game;
    }

    /**
     * Crée la liste des ennemis pour ce niveau, avec des comportements aléatoires.
     *
     * @param player Le joueur qui va interagir avec les ennemis.
     * @return La liste des ennemis créés.
     */
    @Override
    public List<IEnemy> createEnemy(Player player) {
        List<IEnemy> enemies = new ArrayList<>();

        for (int i = 0; i < NB_ENEMIES; i++) {
            Enemy enemy = new Enemy(game, 0, 0, SpriteStore.getInstance().getSprite("goblin"));
            if (random.nextInt(100) < 60) {
                enemy.setMovementStrategy(new RandomMovementStrategy(4, game));
            } else {
                enemy.setMovementStrategy(new ChaseMovementStrategy(player, game));
                enemy.setSprite(SpriteStore.getInstance().getSprite("agent"));
            }

            // Décorateur pour ajouter des points de vie à l'ennemi
            EnemyHPDecorator decoratedEnemy = new EnemyHPDecorator(3, game, enemy);

            enemies.add(decoratedEnemy);
        }

        return enemies;
    }

    /**
     * Renvoie le générateur de carte pour ce niveau.
     *
     * @return Le générateur de carte.
     */
    @Override
    public IMapGenerator getMapGenerator() {
        return this.mapGenerator;
    }

    /**
     * Assigne un certain nombre de bombes au joueur.
     *
     * @param player Le joueur auquel les bombes seront assignées.
     */
    @Override
    public void giveBombs(Player player) {
        for (int i = 0; i < DEFAULT_BOMBS / 3; i++) {
            player.addBomb(new Bomb(game, player.getXPosition(), player.getYPosition(), BOMB_SIZE));
            player.addBomb(new HorizontalBomb(new Bomb(game, player.getXPosition(), player.getYPosition(), BOMB_SIZE)));
            player.addBomb(new VerticalBomb(new Bomb(game, player.getXPosition(), player.getYPosition(), BOMB_SIZE)));
        }
    }

    /**
     * Renvoie le nombre de vies disponibles dans ce niveau.
     *
     * @return Le nombre de vies.
     */
    @Override
    public int getLife() {
        return 1;
    }

    /**
     * Renvoie le nombre d'ennemis présents dans ce niveau.
     *
     * @return Le nombre d'ennemis.
     */
    @Override
    public int getNbEnemies() {
        return NB_ENEMIES;
    }

    /**
     * Renvoie la prochaine factory de niveau pour le jeu.
     *
     * @return La factory de niveau suivante.
     */
    @Override
    public ILevelFactory nextBombermanGameFactory() {
        return this;
    }
}
