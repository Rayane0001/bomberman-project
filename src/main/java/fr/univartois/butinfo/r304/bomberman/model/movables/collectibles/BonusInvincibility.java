package fr.univartois.butinfo.r304.bomberman.model.movables.collectibles;

import fr.univartois.butinfo.r304.bomberman.model.BombermanGame;
import fr.univartois.butinfo.r304.bomberman.model.IMovable;
import fr.univartois.butinfo.r304.bomberman.model.movables.AbstractMovable;
import fr.univartois.butinfo.r304.bomberman.model.movables.ICollectible;
import fr.univartois.butinfo.r304.bomberman.model.movables.Player;
import fr.univartois.butinfo.r304.bomberman.view.Sprite;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


/**
 * La classe {@link BonusInvincibility} représente un bonus qui rend le joueur invincible temporairement.
 */
public class BonusInvincibility extends AbstractMovable implements
        ICollectible {

    /**
     * Crée une nouvelle instance de BonusInvincibility.
     *
     * @param game      Le jeu dans lequel ce bonus existe.
     * @param xPosition La position initiale en x du bonus.
     * @param yPosition La position initiale en y du bonus.
     * @param sprite    Le sprite représentant le bonus.
     */
    public BonusInvincibility(BombermanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
    }

    /**
     * Actions effectuées lorsque le bonus est collecté par un joueur.
     */
    @Override
    public void onCollected() {
        consume(); // Marque le bonus comme consommé.
        game.removeMovable(this); // Supprime le bonus de la carte.
    }

    /**
     * Indique si cet objet est considéré comme un ennemi.
     *
     * @return Toujours faux pour un bonus.
     */
    @Override
    public boolean isEnemy() {
        return false;
    }

    /**
     * Gestion des collisions pour cet objet.
     * Si un autre objet entre en collision avec ce bonus, il délègue l'action à l'autre objet.
     *
     * @param other L'objet qui entre en collision avec ce bonus.
     */
    @Override
    public void collidedWith(IMovable other) {
        other.hitBonus(this);
    }

    /**
     * Déclenche l'explosion de ce bonus (si nécessaire).
     */
    @Override
    public void explode() {
        //
    }

    /**
     * Gère l'impact de ce bonus avec un ennemi.
     */
    @Override
    public void hitEnemy() {
        game.removeMovable(this); // Supprime le bonus de la carte.
    }

    @Override
    public void hitBonus(ICollectible collectible) {
        // ça n'arrive pas
    }

    /**
     * Applique l'effet d'invulnérabilité à un joueur.
     *
     * @param player Le joueur qui collecte le bonus.
     */
    public void applyEffect(Player player) {
        this.onCollected();
        // Prevents damage immediately after
        player.setLastHitTime(System.currentTimeMillis());

        // Temporarily change appearance to indicate invulnerability
        player.setTemporaryInvulnerableAppearance();

        // Restore original appearance after the invulnerability period
        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            executor.execute(() -> {
                try {
                    Thread.sleep(Player.getCooldownTime() * 2L);
                    player.restoreOriginalAppearance();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
    }
}
