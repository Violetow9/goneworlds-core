package com.goneworlds.core.bukkit.friend.list;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 14/09/2025
 */

public interface FriendListProvider {
    @NotNull CompletableFuture<FriendList> fetchFriendList(@NotNull UUID playerId);
}
