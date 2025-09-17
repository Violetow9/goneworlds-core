package com.goneworlds.core.bukkit.friend.decline;

import com.goneworlds.proto.astraeus.player.friend.DeclineResponse;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 17/09/2025
 */

public interface FriendDeclineStrategy {
    @NotNull CompletableFuture<DeclineResponse> decline(@NotNull UUID playerId, @NotNull String targetName);
}
