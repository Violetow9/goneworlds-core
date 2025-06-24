package com.goneworlds.daemon.phase.running.revive.display;

import com.goneworlds.daemon.player.GamePlayer;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 19/02/2025
 */

public interface ReviveDisplayClickHandler {
    void handleClick(@NotNull GamePlayer initiator);
}
