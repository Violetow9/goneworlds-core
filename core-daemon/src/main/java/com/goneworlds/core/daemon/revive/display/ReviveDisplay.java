package com.goneworlds.core.daemon.revive.display;

import org.bukkit.entity.Display;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 2/18/25
 */

public record ReviveDisplay(
        @NotNull Display entity,
        @NotNull ReviveDisplayClickHandler clickHandler,
        @NotNull ReviveDisplayRemoveHandler removeHandler
) {
}
