package com.goneworlds.core.daemon.revive;

import com.goneworlds.core.daemon.player.GamePlayer;
import org.jetbrains.annotations.NotNull;

public interface ReviveObserver {
    void onRevive(@NotNull GamePlayer gamePlayer);
}
