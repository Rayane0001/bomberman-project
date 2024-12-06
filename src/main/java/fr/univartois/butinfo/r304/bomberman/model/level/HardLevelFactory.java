package fr.univartois.butinfo.r304.bomberman.model.level;

import fr.univartois.butinfo.r304.bomberman.model.BombermanGame;
import fr.univartois.butinfo.r304.bomberman.model.map.IMapGenerator;
import fr.univartois.butinfo.r304.bomberman.model.map.generator.MazeMapGenerator;
import fr.univartois.butinfo.r304.bomberman.model.movables.Player;
import fr.univartois.butinfo.r304.bomberman.model.movables.bomb.Bomb;
import fr.univartois.butinfo.r304.bomberman.model.movables.bomb.special_bombs.HorizontalBomb;
import fr.univartois.butinfo.r304.bomberman.model.movables.bomb.special_bombs.VerticalBomb;
import fr.univartois.butinfo.r304.bomberman.model.movables.enemy.Enemy;
import fr.univartois.butinfo.r304.bomberman.model.movables.enemy.EnemyHPDecorator;
import fr.univartois.butinfo.r304.bomberman.model.movables.enemy.IEnemy;
import fr.univartois.butinfo.r304.bomberman.model.movables.enemy.strategy.ChaseMovementStrategy;
import fr.univartois.butinfo.r304.bomberman.model.movables.enemy.strategy.RandomMovementStrategy;
import fr.univartois.butinfo.r304.bomberman.view.SpriteStore;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class HardLevelFactory implements ILevelFactory {

    private static final int BOMB_SIZE = 5;
    /**
     * Le nombre de bombes initialement disponibles pour le joueur.
     */
    public static final int DEFAULT_BOMBS = 30;

    static final int NB_ENEMIES = 5;
    private final BombermanGame game;
    private final IMapGenerator mapGenerator = new MazeMapGenerator();
    public static final Random random = new Random();

    public HardLevelFactory(BombermanGame game) {
        this.game = game;
    }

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

    @Override
    public ILevelFactory nextBombermanGameFactory() {
        return this;
    }

    @Override
    public IMapGenerator getMapGenerator() {
        return this.mapGenerator;
    }

    @Override
    public void giveBombs(Player player) {
        for (int i = 0; i < DEFAULT_BOMBS/3; i++) {
            player.addBomb(new Bomb(game, player.getXPosition(), player.getYPosition(), BOMB_SIZE));
            player.addBomb(new HorizontalBomb(new Bomb(game, player.getXPosition(), player.getYPosition(), BOMB_SIZE)));
            player.addBomb(new VerticalBomb(new Bomb(game, player.getXPosition(), player.getYPosition(), BOMB_SIZE)));
        }
    }

    @Override
    public int getLife() {
        return 1;
    }

    @Override
    public int getNbEnemies() {
        return NB_ENEMIES;
    }
}
