package fr.univartois.butinfo.r304.bomberman.model.movables.collectibles;

import fr.univartois.butinfo.r304.bomberman.model.BombermanGame;
import fr.univartois.butinfo.r304.bomberman.model.movables.ICollectible;
import fr.univartois.butinfo.r304.bomberman.view.SpriteStore;

import java.util.Random;

/**
 * La classe {@code BonusFactory} est responsable de la génération de bonus aléatoires
 * dans le jeu Bomberman. Elle fournit une méthode statique pour générer différents
 * types de bonus avec des probabilités définies.
 * <p>
 * La classe utilise le modèle de conception Singleton pour garantir qu'il n'y ait
 * qu'une seule instance de {@code BonusFactory}.
 * </p>
 */
public class BonusFactory {

    // Constructeur privé pour empêcher l'instanciation de la classe BonusFactory.
    private BonusFactory() {}

    // Instance de Random utilisée pour générer des nombres aléatoires
    private static final Random random = new Random();

    /**
     * Génère un bonus aléatoire avec une probabilité définie.
     * Les types de bonus sont générés selon ces probabilités :
     * <ul>
     *     <li>20% de chance pour un {@link BonusBomb}</li>
     *     <li>20% de chance pour un {@link BonusHealth}</li>
     *     <li>10% de chance pour un {@link BonusInvincibility}</li>
     *     <li>50% de chance de ne générer aucun bonus</li>
     * </ul>
     *
     * @param game Le jeu dans lequel le bonus est généré.
     * @param x La position X où le bonus sera placé.
     * @param y La position Y où le bonus sera placé.
     * @return Le bonus généré, ou {@code null} si aucun bonus n'est généré.
     */
    public static ICollectible generateRandomBonus(BombermanGame game, double x, double y) {
        // Générez un nombre aléatoire entre 0 et 99
        int chance = random.nextInt(100);

        // 20% de chance pour un BonusBomb
        if (chance < 20) {
            return new BonusBomb(game, x, y, SpriteStore.getInstance().getSprite("bonus-bomb"));
        }
        // 20% de chance pour un BonusHealth
        else if (chance < 40) {
            return new BonusHealth(game, x, y, SpriteStore.getInstance().getSprite("bonus-health"));
        }
        // 10% de chance pour un BonusInvincibility
        else if (chance < 50) {
            return new BonusInvincibility(game, x, y, SpriteStore.getInstance().getSprite("bonus-invincibility"));
        }

        // 50% de chance pour ne générer aucun bonus
        return null;
    }
}
