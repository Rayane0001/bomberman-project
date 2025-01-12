package fr.univartois.butinfo.r304.bomberman.model.movables.playerstate;

import fr.univartois.butinfo.r304.bomberman.model.movables.IPlayerState;
import fr.univartois.butinfo.r304.bomberman.model.movables.Player;
import fr.univartois.butinfo.r304.bomberman.view.ISpriteStore;
import fr.univartois.butinfo.r304.bomberman.view.Sprite;
import fr.univartois.butinfo.r304.bomberman.view.SpriteStore;

/**
 * Classe abstraite représentant l'état du joueur dans le jeu.
 * Elle implémente l'interface IPlayerState et contient un sprite pour l'affichage du joueur,
 * ainsi que le dernier moment où le joueur a changé d'état.
 */
public abstract class AbstractPlayerState implements IPlayerState {

    /**
     * Instance du magasin de sprites utilisé pour récupérer l'image du joueur.
     */
    public static final ISpriteStore sp = SpriteStore.getInstance();

    /**
     * Sprite représentant l'état du joueur.
     */
    protected Sprite sprite;

    /**
     * Stocke le dernier moment où le joueur a changé d'état.
     */
    protected long lastChangeTime;

    protected Player player;

    /**
     * Constructeur de l'état du joueur.
     *
     * @param identifier L'identifiant du sprite à récupérer dans le magasin de sprites.
     */
    protected AbstractPlayerState(Player player, String identifier) {
        this.player = player;
        sprite = sp.getSprite(identifier);
        lastChangeTime = System.currentTimeMillis();
    }

    /**
     * Récupère le sprite représentant l'état du joueur.
     *
     * @return Le sprite de l'état du joueur.
     */
    @Override
    public Sprite getSprite() {
        return sprite;
    }

    /**
     * Définit un nouveau sprite pour l'état du joueur.
     *
     * @param sprite Le nouveau sprite à affecter à l'état du joueur.
     */
    public void setSprite(Sprite sprite) {
        this.sprite = sprite;
    }

    @Override
    public IPlayerState hurt() {
        return new HurtPlayerState(player);
    }

    @Override
    public IPlayerState protect() {
        return new InvulnerablePlayerState(player);
    }
}

