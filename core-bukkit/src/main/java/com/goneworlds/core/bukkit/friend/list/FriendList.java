package com.goneworlds.core.bukkit.friend.list;

import com.goneworlds.core.bukkit.friend.Friend;
import org.jetbrains.annotations.NotNull;

import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

/**
 * Created by Violetow9 on 14/09/2025
 */

public record FriendList(@NotNull Map<UUID, Friend> friends) implements Iterable<Friend> {

    public void addFriend(@NotNull Friend friend) {
        this.friends.put(friend.id(), friend);
    }

    public void removeFriend(@NotNull UUID playerId) {
        this.friends.remove(playerId);
    }

    public boolean isFriend(@NotNull UUID playerId) {
        return this.friends.containsKey(playerId);
    }

    public boolean isEmpty() {
        return this.friends.isEmpty();
    }

    public int size() {
        return this.friends.size();
    }

    @Override
    public @NotNull Iterator<Friend> iterator() {
        return this.friends.values().iterator();
    }
}
