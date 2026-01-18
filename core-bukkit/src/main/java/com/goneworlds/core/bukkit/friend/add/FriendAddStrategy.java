package com.goneworlds.core.bukkit.friend.add;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public interface FriendAddStrategy {
    void addFriend(@NotNull Player player, @NotNull String targetName);
}
