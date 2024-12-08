package fr.univartois.butinfo.r304.bomberman.model.movables.bomb.special_bombs;

import fr.univartois.butinfo.r304.bomberman.model.movables.bomb.Bomb;

/**
 * Classe représentant une grande bombe, un décorateur pour {@link Bomb}.
 * La taille de l'explosion de cette bombe est deux fois plus grande que celle d'une bombe normale.
 * Lorsqu'elle est déposée, elle affiche l'image "large-bomb.png".
 */
public class LargeBomb extends AbstractBombDecorator {

    /**
     * Constructeur de la grande bombe.
     *
     * @param bomb La bombe à décorer.
     */
    public LargeBomb(Bomb bomb) {
        super(bomb);
        this.decorate();
    }

    /**
     * Applique les décorations spécifiques à la grande bombe.
     * Change le sprite et double la taille de l'explosion.
     */
    private void decorate() {
        setBombSprite(spritestore.getSprite("large-bomb"));
        setExplosionSize(2 * getExplosionSize());
    }
}
