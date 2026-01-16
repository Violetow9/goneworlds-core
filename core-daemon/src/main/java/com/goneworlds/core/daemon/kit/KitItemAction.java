package com.goneworlds.core.daemon.kit;

import org.bukkit.event.block.Action;
import org.jetbrains.annotations.NotNull;

public enum KitItemAction {
    RIGHT_CLICK,
    LEFT_CLICK,
    SHIFT_RIGHT_CLICK,
    SHIFT_LEFT_CLICK;

    public static @NotNull KitItemAction from(@NotNull Action action, boolean sneaking) {
        return switch (action) {
            case RIGHT_CLICK_AIR, RIGHT_CLICK_BLOCK -> sneaking ? SHIFT_RIGHT_CLICK : RIGHT_CLICK;
            case LEFT_CLICK_AIR, LEFT_CLICK_BLOCK -> sneaking ? SHIFT_LEFT_CLICK : LEFT_CLICK;
            default -> throw new IllegalArgumentException("Unsupported action: " + action);
        };
    }
}
