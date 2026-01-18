package com.goneworlds.core.bukkit.friend.list;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public interface FriendListStrategy {
    @NotNull CompletableFuture<FriendList> getFriendList(@NotNull UUID playerId);
}
