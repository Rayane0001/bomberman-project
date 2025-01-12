package fr.univartois.butinfo.r304.bomberman.model.movables.playerstate;

import fr.univartois.butinfo.r304.bomberman.model.movables.IPlayerState;
import fr.univartois.butinfo.r304.bomberman.model.movables.Player;

public class NormalPlayerState extends AbstractPlayerState {

    public NormalPlayerState(Player player) {
        super(player,"guy");
    }

    @Override
    public IPlayerState next() {
        return this;
    }
}
