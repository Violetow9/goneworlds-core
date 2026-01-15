package com.goneworlds.core.bukkit.friend.list;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

@Singleton
public class FriendListService {
    private final FriendListStrategy friendListStrategy;

    @Inject
    public FriendListService(FriendListStrategy friendListStrategy) {
        this.friendListStrategy = friendListStrategy;
    }

    public @NotNull CompletableFuture<FriendList> listFriends(@NotNull Player player) {
        return this.friendListStrategy.getFriendList(player.getUniqueId());
    }
}
