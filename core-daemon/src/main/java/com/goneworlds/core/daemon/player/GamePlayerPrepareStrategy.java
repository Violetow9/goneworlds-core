package com.goneworlds.core.daemon.player;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public interface GamePlayerPrepareStrategy {
    void preparePlayer(@NotNull Player player, @NotNull GamePlayer gamePlayer);
}
