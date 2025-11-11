package com.goneworlds.core.bukkit.player;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 11/4/25
 */

public record PlayerProfile(
        @NotNull UUID id,
        @NotNull PlayerProfileName name,
        @NotNull PlayerProfilePunishments punishments
) {
}
