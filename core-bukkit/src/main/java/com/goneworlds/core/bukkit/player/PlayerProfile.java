package com.goneworlds.core.bukkit.player;

import com.goneworlds.core.bukkit.role.Role;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;
import java.util.UUID;

/**
 * Created by Violetow9 on 11/4/25
 */

public record PlayerProfile(
        @NotNull UUID id,
        @NotNull PlayerProfileName name,
        @NotNull Role role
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
