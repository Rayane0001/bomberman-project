package fr.univartois.butinfo.r304.bomberman.model.collectibles;

import fr.univartois.butinfo.r304.bomberman.model.BombermanGame;
import fr.univartois.butinfo.r304.bomberman.model.movables.Player;
import fr.univartois.butinfo.r304.bomberman.model.movables.bomb.Bomb;
import fr.univartois.butinfo.r304.bomberman.view.SpriteStore;
import fr.univartois.butinfo.r304.bomberman.view.Sprite;

/**
 * Représente un bonus qui permet au joueur d'obtenir plusieurs bombes.
 */
public class BonusBomb implements ICollectible {

    private final Sprite sprite;
    private final BombermanGame game;
    private static final SpriteStore spriteStore = SpriteStore.getInstance();

    /**
     * Constructeur du bonus de bombes.
     *
     * @param game Le jeu auquel ce bonus est associé.
     * @param sprite Le sprite représentant visuellement le bonus.
     */
    public BonusBomb(BombermanGame game, Sprite sprite) {
        this.game = game;
        this.sprite = sprite;
    }

    /**
     * Ajoute différentes bombes au joueur lorsqu'il collecte ce bonus.
     *
     * @param player Le joueur qui collecte l'objet.
     */
    @Override
    public void collect(Player player) {
        Bomb bomb = new Bomb(game, player.getXPosition(), player.getYPosition(), spriteStore.getSprite("bomb"), 3);
        player.addBomb(bomb);
        game.removeCollectible(this); // Supprime le bonus de la carte.
    }

}