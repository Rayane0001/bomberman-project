package fr.univartois.butinfo.r304.bomberman.model.movables.playerstate;

import fr.univartois.butinfo.r304.bomberman.model.movables.IPlayerState;
import fr.univartois.butinfo.r304.bomberman.model.movables.Player;

import static fr.univartois.butinfo.r304.bomberman.model.movables.Player.INVULNERABILITY_TIME;

public class InvulnerablePlayerState extends AbstractPlayerState {

    public InvulnerablePlayerState(Player player) {
        super(player, "invincible-bonus");
        restaure();
    }

    @Override
    public IPlayerState next() {
        return this; // la seule manière de ne plus être invulnérable est d'atteindre la fin du cooldown.
    }

    @Override
    public IPlayerState hurt() {
        return this;
    }

    @Override
    public IPlayerState protect() {
        return this;
    }

    public void restaure() {
        Thread.ofVirtual().start(() -> {
            try {
                Thread.sleep(INVULNERABILITY_TIME);
                player.setState(new NormalPlayerState(player));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
    }
}
