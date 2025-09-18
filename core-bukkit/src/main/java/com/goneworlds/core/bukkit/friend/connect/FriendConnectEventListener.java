package com.goneworlds.core.bukkit.friend.connect;

import com.goneworlds.core.bukkit.friend.FriendMessageSender;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class FriendConnectEventListener implements Listener {
    private final FriendMessageSender friendMessageSender;

    @Inject
    public FriendConnectEventListener(FriendMessageSender friendMessageSender) {
        this.friendMessageSender = friendMessageSender;
    }

    @EventHandler
    public void onFriendConnect(FriendConnectEvent event) {
        Player player = event.getPlayer();
        String friendName = event.getFriendName();

        this.friendMessageSender.sendFriendMessage(
                player,
                new FriendConnectMessage(friendName)
        );
    }
}
