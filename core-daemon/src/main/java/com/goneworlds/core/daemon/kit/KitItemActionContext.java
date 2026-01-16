package com.goneworlds.core.daemon.kit;

import com.goneworlds.core.daemon.player.GamePlayer;
import org.jetbrains.annotations.NotNull;

public record KitItemActionContext(
        @NotNull GamePlayer gamePlayer,
        @NotNull KitItemAction action
) {
}
