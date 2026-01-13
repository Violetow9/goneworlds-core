package com.goneworlds.agora.tablist;

import com.goneworlds.core.bukkit.player.Rank;
import com.goneworlds.core.bukkit.player.Role;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.jetbrains.annotations.NotNull;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 11/01/2026
 */

@RequiredArgsConstructor
public enum TablistRole {
    OWNER("OWNER", NamedTextColor.DARK_RED, 0),
    ADMIN("ADMIN", NamedTextColor.RED, 1),
    MODERATOR("MOD", NamedTextColor.DARK_AQUA, 2),
    BUILDER("BUILDER", NamedTextColor.GREEN, 2),
    VIP_PLUS("VIP+", NamedTextColor.GOLD, 3),
    VIP("VIP", NamedTextColor.YELLOW, 4),
    PLAYER("PLAYER", NamedTextColor.GRAY, 5);

    private final String displayTag;
    private final TextColor color;
    private final int sortPriority;

    /**
     * Resolves the appropriate TablistRole based on a player's role and rank.
     * <p>
     * Resolution order:
     * <ol>
     *     <li>Staff roles (OWNER, ADMIN, MODERATOR) take precedence</li>
     *     <li>For PLAYER role, check subscription rank (VIP_PLUS, VIP)</li>
     *     <li>Default to PLAYER tier</li>
     * </ol>
     *
     * @param role the player's role
     * @param rank the player's subscription rank (only applicable for PLAYER role)
     * @return the appropriate tablist display tier
     */
    public static @NotNull TablistRole resolve(@NotNull Role role, @NotNull Rank rank) {
        return switch (role) {
            case OWNER -> OWNER;
            case ADMIN -> ADMIN;
            case MOD -> MODERATOR;
            case BUILDER -> BUILDER;
            case PLAYER -> resolvePlayerTier(rank);
        };
    }

    private static @NotNull TablistRole resolvePlayerTier(@NotNull Rank rank) {
        return switch (rank) {
            case VIP_PLUS -> VIP_PLUS;
            case VIP -> VIP;
            case NONE -> PLAYER;
        };
    }

    public @NotNull String displayTag() {
        return this.displayTag;
    }

    public @NotNull TextColor color() {
        return this.color;
    }

    public int sortPriority() {
        return this.sortPriority;
    }

    public @NotNull Component prefix() {
        return text(this.displayTag, this.color, TextDecoration.BOLD);
    }

    public @NotNull String teamName() {
        return String.format("%d_%s", this.sortPriority, this.name().toLowerCase());
    }
}
