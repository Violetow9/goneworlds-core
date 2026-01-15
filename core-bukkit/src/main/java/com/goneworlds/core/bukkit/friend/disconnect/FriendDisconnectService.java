package com.goneworlds.core.bukkit.friend.disconnect;

import com.goneworlds.core.bukkit.friend.FriendMessageSender;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

@Singleton
public class FriendDisconnectService {
    private final FriendMessageSender friendMessageSender;

    @Inject
    public FriendDisconnectService(FriendMessageSender friendMessageSender) {
        this.friendMessageSender = friendMessageSender;
    }

    public void friendDisconnect(@NotNull Player player, @NotNull String friendName) {
        this.friendMessageSender.sendFriendMessage(
                player,
                new FriendDisconnectMessage(friendName)
        );
    }
}
