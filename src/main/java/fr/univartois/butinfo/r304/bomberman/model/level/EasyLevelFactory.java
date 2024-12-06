package fr.univartois.butinfo.r304.bomberman.model.level;

import fr.univartois.butinfo.r304.bomberman.model.BombermanGame;
import fr.univartois.butinfo.r304.bomberman.model.map.*;
import fr.univartois.butinfo.r304.bomberman.model.map.generator.SecretMapGenerator;
import fr.univartois.butinfo.r304.bomberman.model.movables.Player;
import fr.univartois.butinfo.r304.bomberman.model.movables.bomb.Bomb;
import fr.univartois.butinfo.r304.bomberman.model.movables.enemy.Enemy;
import fr.univartois.butinfo.r304.bomberman.model.movables.enemy.IEnemy;
import fr.univartois.butinfo.r304.bomberman.model.movables.enemy.strategy.RandomMovementStrategy;
import fr.univartois.butinfo.r304.bomberman.view.SpriteStore;

import java.util.ArrayList;
import java.util.List;

public class EasyLevelFactory implements ILevelFactory {

    private static final int BOMB_SIZE = 3;
    /**
     * Le nombre de bombes initialement disponibles pour le joueur.
     */
    public static final int DEFAULT_BOMBS = 300;

    final int nbEnemies = 3;
    private final BombermanGame game;
    private final IMapGenerator mapGenerator = new SecretMapGenerator();

    public EasyLevelFactory(BombermanGame game) {
        this.game = game;
    }

    @Override
    public List<IEnemy> createEnemy(Player player) {
        List<IEnemy> enemies = new ArrayList<>();

        for (int i = 0; i < nbEnemies; i++) {
            Enemy enemy = new Enemy(game, 0, 0, SpriteStore.getInstance().getSprite("goblin"));
            enemy.setMovementStrategy(new RandomMovementStrategy(2, game)); // Ajuste le 5 selon le pourcentage souhaité de changement de direction

            // Décorateur pour ajouter des points de vie à l'ennemi
            //EnemyHPDecorator decoratedEnemy = new EnemyHPDecorator(3, game, enemy);

            enemies.add(enemy);
        }
        return enemies;
    }



    @Override
    public ILevelFactory nextBombermanGameFactory() {
        return new NormalLevelFactory(game);
    }

    @Override
    public IMapGenerator getMapGenerator() {
        return mapGenerator;
    }

    @Override
    public void giveBombs(Player player) {
        for (int i = 0; i < DEFAULT_BOMBS; i++) {
            player.addBomb(new Bomb(game, player.getXPosition(), player.getYPosition(), BOMB_SIZE));
        }
        /*
        player.addBomb(new HorizontalBomb(new Bomb(game, player.getXPosition(), player.getYPosition())));
        // ajoute une bombe verticale
        player.addBomb(new VerticalBomb(new Bomb(game, player.getXPosition(), player.getYPosition())));
        // ajoute une bombe normale avec pour taille par défaut 3


        // ajoute une grosse bombe (taille par défaut 8)
        player.addBomb(new LargeBomb(new Bomb(game, player.getXPosition(), player.getYPosition(), 0)));
        */
    }

    @Override
    public int getLife() {
        return 5;
    }

    @Override
    public int getNbEnemies() {
        return nbEnemies;
    }
}
