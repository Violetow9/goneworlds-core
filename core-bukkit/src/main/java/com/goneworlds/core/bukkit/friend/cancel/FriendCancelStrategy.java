package com.goneworlds.core.bukkit.friend.cancel;

import com.goneworlds.proto.astraeus.player.friend.CancelResponse;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 17/09/2025
 */

public interface FriendCancelStrategy {
    @NotNull CompletableFuture<CancelResponse> decline(@NotNull UUID playerId, @NotNull String targetName);
}
