package com.goneworlds.core.bukkit.friend.disconnect;

import com.goneworlds.core.bukkit.friend.FriendMessageSender;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class FriendDisconnectEventListener implements Listener {
    private final FriendMessageSender friendMessageSender;

    @Inject
    public FriendDisconnectEventListener(FriendMessageSender friendMessageSender) {
        this.friendMessageSender = friendMessageSender;
    }

    @EventHandler
    public void onFriendDisconnect(FriendDisconnectEvent event) {
        Player player = event.getPlayer();
        String friendName = event.getFriendName();

        this.friendMessageSender.sendFriendMessage(
                player,
                new FriendDisconnectMessage(friendName)
        );
    }
}
