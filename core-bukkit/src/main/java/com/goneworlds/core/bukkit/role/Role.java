package com.goneworlds.core.bukkit.role;

import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/**
 * Created by Violetow9 on 12/17/25
 */

public enum Role {
    PLAYER,
    MODERATOR,
    ADMIN,
    OWNER;

    public static @NotNull Optional<Role> fromString(@NotNull String name) {
        try {
            return Optional.of(Role.valueOf(name.toUpperCase()));
        } catch (IllegalArgumentException e) {
            return Optional.empty();
        }
    }
}
