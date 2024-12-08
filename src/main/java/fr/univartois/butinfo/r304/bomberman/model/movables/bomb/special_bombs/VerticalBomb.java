package fr.univartois.butinfo.r304.bomberman.model.movables.bomb.special_bombs;

import fr.univartois.butinfo.r304.bomberman.model.BombermanGame;
import fr.univartois.butinfo.r304.bomberman.model.movables.bomb.Bomb;
import fr.univartois.butinfo.r304.bomberman.model.movables.bomb.Explosion;

/**
 * Classe représentant une bombe verticale, un décorateur pour {@link Bomb}.
 * Cette bombe explose toute la colonne dans laquelle elle est déposée,
 * si aucun mur n'entrave l'explosion.
 */
public class VerticalBomb extends AbstractBombDecorator {

    /**
     * Constructeur de la bombe verticale.
     *
     * @param bomb La bombe à décorer.
     */
    public VerticalBomb(Bomb bomb) {
        super(bomb);
        this.decorate();
    }

    /**
     * Applique les décorations spécifiques à la bombe verticale.
     * Change le sprite et configure la taille de l'explosion.
     */
    private void decorate() {
        setBombSprite(spritestore.getSprite("column-bomb"));
        setExplosionSize(100);
    }

    /**
     * Déclenche l'explosion de la bombe verticale.
     * Ajoute une explosion dans le jeu et propage l'explosion vers le haut
     * et le bas de la colonne.
     */
    @Override
    public void explode() {
        BombermanGame game = bomb.getGame();
        game.addMovable(new Explosion(game, getX(), getY()));
        // Propage l'explosion vers le haut.
        bomb.spreadExplosion(2, getX(), getY(), 0, getHeight());
        // Propage l'explosion vers le bas.
        bomb.spreadExplosion(3, getX(), getY(), 0, getHeight());
        game.removeMovable(this);
    }
}