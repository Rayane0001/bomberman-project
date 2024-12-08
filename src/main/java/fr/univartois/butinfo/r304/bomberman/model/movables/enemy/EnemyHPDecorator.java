package fr.univartois.butinfo.r304.bomberman.model.movables.enemy;

import fr.univartois.butinfo.r304.bomberman.model.BombermanGame;
import fr.univartois.butinfo.r304.bomberman.model.movables.collectibles.ICollectible;

public class EnemyHPDecorator extends AbstractEnemyHPDecorator {

  private long lastHitTime = 0; // Timestamp pour le cooldown de collision
  private static final int COOLDOWN_TIME = 3000; // 3 secondes de cooldown pour éviter de perdre trop de PV rapidement

  public EnemyHPDecorator(int hp, BombermanGame game, Enemy enemy) {
    super(hp, game, enemy);
  }

  @Override
  public void decreaseHp() {
    long currentTime = System.currentTimeMillis();

    // Si le cooldown est écoulé, on diminue les PV
    if (currentTime - lastHitTime > COOLDOWN_TIME) {
      super.decreaseHp();
      lastHitTime = currentTime; // On met à jour le temps du dernier dégât
      if (getHp() == 0) {
        getEnemy().explode(); // L'ennemi explose s'il n'a plus de PV
      }
    }
  }

  @Override
  public void explode() {
    decreaseHp(); // Déclenche la diminution des PV lors de l'explosion
  }

  @Override
  public void hitBonus(ICollectible collectible) {
    // Ajouter ici la logique de gestion des bonus si nécessaire
  }
}
