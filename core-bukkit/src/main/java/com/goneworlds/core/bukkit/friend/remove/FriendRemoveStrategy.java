package com.goneworlds.core.bukkit.friend.remove;

import com.goneworlds.core.bukkit.friend.FriendMessage;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public interface FriendRemoveStrategy {
    @NotNull CompletableFuture<FriendMessage> removeFriend(@NotNull UUID playerId, @NotNull String targetName);
}
