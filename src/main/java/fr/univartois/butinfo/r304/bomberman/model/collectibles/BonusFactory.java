package fr.univartois.butinfo.r304.bomberman.model.collectibles;

import fr.univartois.butinfo.r304.bomberman.model.BombermanGame;

import java.util.Random;

public class BonusFactory {
    private static final Random random = new Random();

    public static ICollectible generateRandomBonus(BombermanGame game, double x, double y) {
        int chance = random.nextInt(100); // Probabilités sur 100
        if (chance < 20) { // 20% pour un BonusBomb
            return new BonusBomb(game, x, y, game.getSpriteStore().getSprite("bonus-bomb"));
        } else if (chance < 40) { // 20% pour un BonusHealth
            return new BonusHealth(game, x, y, game.getSpriteStore().getSprite("bonus-health"));
        } else if (chance < 50) { // 10% pour un BonusInvincibility
            return new BonusInvincibility(game, x, y, game.getSpriteStore().getSprite("bonus-invincibility"));
        }
        return null; // Pas de bonus (50%)
    }
}
