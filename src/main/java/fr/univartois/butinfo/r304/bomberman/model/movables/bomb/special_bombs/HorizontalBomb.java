package fr.univartois.butinfo.r304.bomberman.model.movables.bomb.special_bombs;

import fr.univartois.butinfo.r304.bomberman.model.BombermanGame;
import fr.univartois.butinfo.r304.bomberman.model.movables.bomb.Bomb;
import fr.univartois.butinfo.r304.bomberman.model.movables.bomb.Explosion;

/**
 * Classe représentant une bombe horizontale, un décorateur pour {@link Bomb}.
 * Cette bombe explose sur toute la rangée si aucun mur ne bloque l'explosion.
 */
public class HorizontalBomb extends AbstractBombDecorator {

    /**
     * Constructeur de la bombe horizontale.
     *
     * @param bomb La bombe à décorer.
     */
    public HorizontalBomb(Bomb bomb) {
        super(bomb);
        this.decorate();
    }

    /**
     * Applique les décorations spécifiques à la bombe horizontale.
     * Change le sprite et définit une taille d'explosion personnalisée.
     */
    private void decorate() {
        setBombSprite(spritestore.getSprite("row-bomb"));
        setExplosionSize(100);
    }

    /**
     * Gère l'explosion de la bombe horizontale.
     * L'explosion s'étend horizontalement sur la rangée, vers la gauche et la droite.
     */
    @Override
    public void explode() {
        BombermanGame game = bomb.getGame();
        game.addMovable(new Explosion(game, getX(), getY()));

        // Propage l'explosion vers la droite
        bomb.spreadExplosion(0, getX(), getY(), 0, getHeight());

        // Propage l'explosion vers la gauche
        bomb.spreadExplosion(1, getX(), getY(), 0, getHeight());

        // Supprime la bombe du jeu après l'explosion
        game.removeMovable(this);
    }
}
