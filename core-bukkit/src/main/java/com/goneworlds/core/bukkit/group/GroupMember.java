package com.goneworlds.core.bukkit.group;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 11/09/2025
 */

public record GroupMember(
        @NotNull UUID id,
        @NotNull String name
) {
}
