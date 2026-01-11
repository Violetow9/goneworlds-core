package com.goneworlds.core.bukkit.player;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.Optional;

/**
 * Created by Violetow9 on 12/17/25
 */

@RequiredArgsConstructor
@Getter
public enum Role {
    PLAYER("player", "Player", NamedTextColor.WHITE),
    BUILDER("builder", "Builder", NamedTextColor.GREEN),
    MOD("moderator", "Moderator", NamedTextColor.DARK_AQUA),
    ADMIN("administrator", "Admin", NamedTextColor.RED),
    OWNER("owner", "Owner", NamedTextColor.DARK_RED);

    private final String slug;
    private final String displayName;
    private final TextColor color;

    public static @NotNull Optional<Role> fromSlug(@NotNull String slug) {
        return Arrays.stream(Role.values()).filter(role -> role.slug.equals(slug)).findFirst();
    }

    public boolean isAtLeast(@NotNull Role otherRole) {
        return this.ordinal() >= otherRole.ordinal();
    }

    public boolean isExactly(@NotNull Role otherRole) {
        return this == otherRole;
    }

    public boolean isLessThan(@NotNull Role otherRole) {
        return this.ordinal() < otherRole.ordinal();
    }

    public @NotNull Component coloredDisplayName() {
        return Component.text(this.displayName, this.color);
    }
}
