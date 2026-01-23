package com.goneworlds.core.daemon.revive.display;

import com.goneworlds.core.daemon.player.GamePlayer;
import org.jetbrains.annotations.NotNull;

public class NoOpReviveDisplayClickHandler implements ReviveDisplayClickHandler {

    @Override
    public void handleClick(@NotNull GamePlayer initiator) {
        // No-op - used for title display and disabled teammate displays
    }
}
