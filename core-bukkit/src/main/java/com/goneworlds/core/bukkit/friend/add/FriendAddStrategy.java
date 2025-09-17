package com.goneworlds.core.bukkit.friend.add;

import com.goneworlds.proto.astraeus.player.friend.AddResponse;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 17/09/2025
 */

public interface FriendAddStrategy {
    @NotNull CompletableFuture<AddResponse> add(@NotNull UUID playerId, @NotNull String targetName);
}
