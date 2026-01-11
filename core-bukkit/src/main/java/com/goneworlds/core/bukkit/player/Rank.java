package com.goneworlds.core.bukkit.player;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.Optional;

@RequiredArgsConstructor
@Getter
public enum Rank {

    NONE("none", 0),
    VIP("vip", 10),
    VIP_PLUS("vip_plus", 20);

    private final String slug;
    private final int weight;

    public static @NotNull Optional<Rank> fromSlug(@NotNull String slug) {
        return Arrays.stream(values()).filter(rank -> rank.slug.equals(slug)).findFirst();
    }

    public boolean isAtLeast(@NotNull Rank required) {
        return this.weight >= required.weight;
    }

    public boolean isPremium() {
        return this != NONE;
    }
}
