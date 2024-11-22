package fr.univartois.butinfo.r304.bomberman.model.movables.enemy;

import fr.univartois.butinfo.r304.bomberman.model.BombermanGame;
import fr.univartois.butinfo.r304.bomberman.model.IMovable;
import fr.univartois.butinfo.r304.bomberman.view.Sprite;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ObjectProperty;

public class EnemyHPDecorator extends AbstractEnemyHPDecorator {
  private long lastHitTime = 0; // Timestamp pour le cooldown de collision
  private static final int COOLDOWN_TIME = 3000; // 3 secondes de cooldown (sinon il perd trop de pdv trop rapidement)

  public EnemyHPDecorator(int hp, BombermanGame game, Enemy enemy) {
    super(hp, game, enemy);
  }

  public EnemyHPDecorator(BombermanGame game, Enemy enemy) {
    super(game, enemy);
  }

  @Override
  public void decreaseHp() {
    if (System.currentTimeMillis() - lastHitTime > COOLDOWN_TIME) {
      super.decreaseHp();
      lastHitTime = System.currentTimeMillis();
      if (getHp() == 0) {
        getEnemy().explode();
      }
    }
  }

  @Override
  public void explode() {
    decreaseHp();
  }
}
