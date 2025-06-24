package com.goneworlds.core.daemon.phase.running.revive.display;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 2/18/25
 */

public record ReviveDisplay(
        @NotNull ReviveDisplayClickHandler clickHandler,
        @NotNull ReviveDisplayRemoveHandler removeHandler
) {
}
