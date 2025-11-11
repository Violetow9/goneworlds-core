package com.goneworlds.core.bukkit.punishment;

import org.jetbrains.annotations.NotNull;

import java.time.Instant;

/**
 * Created by Violetow9 on 11/4/25
 */

public record Punishment(
        @NotNull Instant issuedAt
) {
}
