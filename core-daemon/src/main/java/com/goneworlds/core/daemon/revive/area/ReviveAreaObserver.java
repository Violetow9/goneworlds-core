package com.goneworlds.core.daemon.revive.area;

import com.goneworlds.core.daemon.player.GamePlayer;
import org.jetbrains.annotations.NotNull;

public interface ReviveAreaObserver {
    void onEnter(@NotNull ReviveArea area, @NotNull GamePlayer gamePlayer);

    void onLeave(@NotNull ReviveArea area, @NotNull GamePlayer gamePlayer);

    void onStay(@NotNull ReviveArea area, @NotNull GamePlayer gamePlayer);
}
