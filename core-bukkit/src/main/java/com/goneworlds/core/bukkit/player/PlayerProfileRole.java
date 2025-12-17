package com.goneworlds.core.bukkit.player;

import com.goneworlds.core.bukkit.role.Role;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 12/17/25
 */

public record PlayerProfileRole(@NotNull Role role) {

    public boolean isAtLeast(@NotNull Role otherRole) {
        return this.role.ordinal() >= otherRole.ordinal();
    }

    public boolean isExactly(@NotNull Role otherRole) {
        return this.role == otherRole;
    }

    public boolean isLessThan(@NotNull Role otherRole) {
        return this.role.ordinal() < otherRole.ordinal();
    }
}
