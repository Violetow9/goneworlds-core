package com.goneworlds.core.bukkit.player;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 11/4/25
 */

public record PlayerProfileName(
        @NotNull String realName,
        @NotNull String displayName
) {
}
