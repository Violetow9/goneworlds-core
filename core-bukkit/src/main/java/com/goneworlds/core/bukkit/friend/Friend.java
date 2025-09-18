package com.goneworlds.core.bukkit.friend;

import org.jetbrains.annotations.NotNull;

import java.time.Instant;
import java.util.UUID;

/**
 * Created by Violetow9 on 14/09/2025
 */

public record Friend(
        @NotNull UUID id,
        @NotNull String name,
        boolean online,
        @NotNull Instant since
) {
}
