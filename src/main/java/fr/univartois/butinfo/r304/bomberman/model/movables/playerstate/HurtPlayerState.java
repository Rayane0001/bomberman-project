package fr.univartois.butinfo.r304.bomberman.model.movables.playerstate;

import fr.univartois.butinfo.r304.bomberman.model.movables.IPlayerState;
import fr.univartois.butinfo.r304.bomberman.model.movables.Player;

import static fr.univartois.butinfo.r304.bomberman.model.movables.Player.COOLDOWN_TIME;

public class HurtPlayerState extends AbstractPlayerState {

    public HurtPlayerState(Player player) {
        super(player, "guy-hurt");
        restaure();
    }

    public void restaure() {
        player.decreaseLives(1); // je ne sais pas où le mettre ailleurs pour que ça soit appelé qu'une fois

        Thread.ofVirtual().start(() -> {
            try {
                Thread.sleep(COOLDOWN_TIME);
                player.setState(player.getState().next());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
    }

    @Override
    public IPlayerState next() {
        return new NormalPlayerState(player);
    }

    @Override
    public IPlayerState hurt() {
        return this;
    }
}
