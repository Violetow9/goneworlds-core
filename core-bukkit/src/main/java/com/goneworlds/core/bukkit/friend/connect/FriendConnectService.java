package com.goneworlds.core.bukkit.friend.connect;

import com.goneworlds.core.bukkit.friend.FriendMessageSender;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

@Singleton
public class FriendConnectService {
    private final FriendMessageSender friendMessageSender;

    @Inject
    public FriendConnectService(FriendMessageSender friendMessageSender) {
        this.friendMessageSender = friendMessageSender;
    }

    public void friendConnect(@NotNull Player player, @NotNull String friendName) {
        this.friendMessageSender.sendFriendMessage(
                player,
                new FriendConnectMessage(friendName)
        );
    }
}
