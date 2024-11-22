package fr.univartois.butinfo.r304.bomberman.model;

import fr.univartois.butinfo.r304.bomberman.model.map.GameMap;
import fr.univartois.butinfo.r304.bomberman.model.movables.enemy.Enemy;
import fr.univartois.butinfo.r304.bomberman.model.movables.enemy.EnemyHPDecorator;
import fr.univartois.butinfo.r304.bomberman.model.movables.enemy.IEnemy;
import fr.univartois.butinfo.r304.bomberman.model.movables.enemy.strategy.RandomMovementStrategy;
import fr.univartois.butinfo.r304.bomberman.view.SpriteStore;

import java.util.ArrayList;
import java.util.List;


public class EazyLevelFactory implements AbstractBombermanGameFactory {
    final int nbEnemies = 3;
    private final BombermanGame game;

    public EazyLevelFactory(BombermanGame game) {
        this.game = game;
    }

    @Override
    public List<IEnemy> createEnemy() {
        List<IEnemy> enemies = new ArrayList<>();

        for (int i = 0; i < nbEnemies; i++) {
            Enemy enemy = new Enemy(game, 0, 0, SpriteStore.getInstance().getSprite("goblin"));
            enemy.setMovementStrategy(new RandomMovementStrategy(5, game)); // Ajuste le 5 selon le pourcentage souhaité de changement de direction


            // Décorateur pour ajouter des points de vie à l'ennemi
            EnemyHPDecorator decoratedEnemy = new EnemyHPDecorator(3, game, enemy);

            enemies.add(decoratedEnemy);
        }
        return enemies;
    }

    @Override
    public GameMap createMap() {
        return null;
    }

    @Override
    public AbstractBombermanGameFactory nextBombermanGameFactory() {
        return null;
    }
}
