package com.goneworlds.core.daemon.ability.trigger;

import org.bukkit.event.block.Action;

public enum AbilityTrigger {
    RIGHT_CLICK,
    LEFT_CLICK,
    SHIFT_RIGHT_CLICK,
    SHIFT_LEFT_CLICK;

    public boolean matches(Action action, boolean sneaking) {
        return switch (this) {
            case RIGHT_CLICK -> action.isRightClick() && !sneaking;
            case LEFT_CLICK -> action.isLeftClick() && !sneaking;
            case SHIFT_RIGHT_CLICK -> action.isRightClick() && sneaking;
            case SHIFT_LEFT_CLICK -> action.isLeftClick() && sneaking;
        };
    }
}
