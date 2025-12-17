package com.goneworlds.core.bukkit.punishment;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 12/17/25
 */

public record PunishmentIssuer(
        @NotNull UUID id,
        @NotNull String name
) {
}
