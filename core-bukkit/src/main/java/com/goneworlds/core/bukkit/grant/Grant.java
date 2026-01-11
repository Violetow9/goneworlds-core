package com.goneworlds.core.bukkit.grant;

import com.goneworlds.core.bukkit.player.Rank;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 10/01/2026
 */

public record Grant(
        @NotNull Rank rank,
        @NotNull UUID playerId,
        long expirationTimestamp
) {
}
