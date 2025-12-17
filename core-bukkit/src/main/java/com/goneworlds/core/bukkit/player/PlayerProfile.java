package com.goneworlds.core.bukkit.player;

import org.jetbrains.annotations.NotNull;

import java.util.Objects;
import java.util.UUID;

/**
 * Created by Violetow9 on 11/4/25
 */

public record PlayerProfile(
        @NotNull UUID id,
        @NotNull PlayerProfileName name,
        @NotNull PlayerProfilePunishments punishments,
        @NotNull PlayerProfileRole role
) {

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof PlayerProfile that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
