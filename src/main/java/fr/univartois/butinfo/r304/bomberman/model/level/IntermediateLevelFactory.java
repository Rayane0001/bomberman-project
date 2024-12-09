package fr.univartois.butinfo.r304.bomberman.model.level;

import fr.univartois.butinfo.r304.bomberman.model.BombermanGame;
import fr.univartois.butinfo.r304.bomberman.model.IEnemy;
import fr.univartois.butinfo.r304.bomberman.model.ILevelFactory;
import fr.univartois.butinfo.r304.bomberman.model.IMapGenerator;
import fr.univartois.butinfo.r304.bomberman.model.map.generator.IslandMapGenerator;
import fr.univartois.butinfo.r304.bomberman.model.movables.Player;
import fr.univartois.butinfo.r304.bomberman.model.movables.bomb.Bomb;
import fr.univartois.butinfo.r304.bomberman.model.movables.bomb.special.HorizontalBomb;
import fr.univartois.butinfo.r304.bomberman.model.movables.bomb.special.LargeBomb;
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
 * Classe permettant de créer un niveau intermédiaire pour le jeu Bomberman.
 * Ce niveau inclut la création des ennemis, des bombes et du générateur de carte.
 */
public class IntermediateLevelFactory implements ILevelFactory {

    /**
     * La taille des bombes.
     */
    private static final int BOMB_SIZE = 2;

    /**
     * Le nombre de bombes initialement disponibles pour le joueur.
     */
    public static final int DEFAULT_BOMBS = 50;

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
    private final IMapGenerator mapGenerator = new IslandMapGenerator();

    /**
     * Générateur de nombres aléatoires.
     */
    public static final Random random = new Random();

    /**
     * Constructeur de la classe IntermediateLevelFactory.
     *
     * @param game Le jeu Bomberman.
     */
    public IntermediateLevelFactory(BombermanGame game) {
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
            if (i != 0) {
                enemy.setMovementStrategy(new RandomMovementStrategy(4, game));
            } else {
                enemy.setMovementStrategy(new ChaseMovementStrategy(player, game));
                enemy.setSprite(SpriteStore.getInstance().getSprite("agent"));
            }

            // Décorateur pour ajouter des points de vie à l'ennemi
            EnemyHPDecorator decoratedEnemy = new EnemyHPDecorator(2, game, enemy);

            enemies.add(decoratedEnemy);
        }

        return enemies;
    }

    /**
     * Renvoie l'usine de niveau suivante pour le jeu (niveau difficile).
     *
     * @return L'usine de niveau suivante.
     */
    @Override
    public ILevelFactory nextBombermanGameFactory() {
        return new HardLevelFactory(game);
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
        player.addBomb(new HorizontalBomb(new Bomb(game, player.getXPosition(), player.getYPosition(), BOMB_SIZE)));
        player.addBomb(new VerticalBomb(new Bomb(game, player.getXPosition(), player.getYPosition(), BOMB_SIZE)));
        player.addBomb(new HorizontalBomb(new Bomb(game, player.getXPosition(), player.getYPosition(), BOMB_SIZE)));
        player.addBomb(new VerticalBomb(new Bomb(game, player.getXPosition(), player.getYPosition(), BOMB_SIZE)));

        for (int i = 0; i < DEFAULT_BOMBS / 2 - 4; i++) {
            player.addBomb(new Bomb(game, player.getXPosition(), player.getYPosition(), BOMB_SIZE));
            player.addBomb(new LargeBomb(new Bomb(game, player.getXPosition(), player.getYPosition(), BOMB_SIZE)));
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
}
