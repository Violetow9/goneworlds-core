package com.goneworlds.core.daemon.revive.menu;

import com.goneworlds.core.bukkit.menu.Menu;
import com.goneworlds.core.daemon.player.GamePlayer;
import org.jetbrains.annotations.NotNull;

public record ReviveMenuEntry(
        @NotNull GamePlayer initiator,
        @NotNull Menu menu
) {
}
