package com.goneworlds.core.bukkit.friend.add;

import com.goneworlds.core.bukkit.friend.CantDoThatFriendMessage;
import com.goneworlds.core.bukkit.friend.FriendMessageSender;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

@Singleton
public class FriendAddService {
    private final FriendMessageSender friendMessageSender;
    private final FriendAddStrategy friendAddStrategy;

    @Inject
    public FriendAddService(FriendMessageSender friendMessageSender, FriendAddStrategy friendAddStrategy) {
        this.friendMessageSender = friendMessageSender;
        this.friendAddStrategy = friendAddStrategy;
    }

    public void addFriend(@NotNull Player player, @NotNull String targetName) {
        if (player.getName().equalsIgnoreCase(targetName)) {
            this.friendMessageSender.sendFriendMessage(player, new CantDoThatFriendMessage());
            return;
        }

        this.friendAddStrategy.addFriend(player, targetName);
    }
}
