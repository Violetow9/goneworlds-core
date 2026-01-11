package com.goneworlds.core.bukkit.rank;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/**
 * Created by Violetow9 on 12/17/25
 */

@RequiredArgsConstructor
@Getter
public enum Rank {
    VIP("vip", Component.text("VIP", NamedTextColor.YELLOW)),
    VIP_PLUS("vip_plus", Component.text("VIP+", NamedTextColor.GOLD));

    private final String slug;
    private final Component displayName;

    public static @NotNull Optional<Rank> fromString(@NotNull String name) {
        try {
            return Optional.of(Rank.valueOf(name.toUpperCase()));
        } catch (IllegalArgumentException e) {
            return Optional.empty();
        }
    }

    public boolean isAtLeast(@NotNull Rank otherRank) {
        return this.ordinal() >= otherRank.ordinal();
    }

    public boolean isExactly(@NotNull Rank otherRank) {
        return this == otherRank;
    }

    public boolean isLessThan(@NotNull Rank otherRank) {
        return this.ordinal() < otherRank.ordinal();
    }
}
