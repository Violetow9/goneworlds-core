package com.goneworlds.core.bukkit.group.kick;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 18/01/2025
 */

public interface GroupKickStrategy {
    @NotNull CompletableFuture<GroupKickResult> playerKickMember(@NotNull UUID playerId, @NotNull String targetName);
}
