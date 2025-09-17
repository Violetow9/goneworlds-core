package com.goneworlds.core.bukkit.friend.list;

import com.goneworlds.proto.astraeus.player.friend.ListFriendsResponse;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 14/09/2025
 */

public interface FriendListStrategy {
    @NotNull CompletableFuture<ListFriendsResponse> listFriends(@NotNull UUID playerId);
}
