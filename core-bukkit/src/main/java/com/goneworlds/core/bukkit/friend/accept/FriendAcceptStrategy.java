package com.goneworlds.core.bukkit.friend.accept;

import com.goneworlds.proto.astraeus.player.friend.AcceptResponse;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 17/09/2025
 */

public interface FriendAcceptStrategy {
    @NotNull CompletableFuture<AcceptResponse> accept(@NotNull UUID playerId, @NotNull String targetName);
}
