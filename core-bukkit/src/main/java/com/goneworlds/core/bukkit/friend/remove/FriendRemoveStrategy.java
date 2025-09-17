package com.goneworlds.core.bukkit.friend.remove;

import com.goneworlds.proto.astraeus.player.friend.RemoveResponse;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 17/09/2025
 */

public interface FriendRemoveStrategy {
    @NotNull CompletableFuture<RemoveResponse> remove(@NotNull UUID playerId, @NotNull String targetName);
}
