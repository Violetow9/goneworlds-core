package com.goneworlds.core.bukkit.friend.remove;

import com.goneworlds.core.bukkit.friend.FriendMessageSender;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class FriendRemovedEventListener implements Listener {
    private final FriendMessageSender friendMessageSender;

    @Inject
    public FriendRemovedEventListener(FriendMessageSender friendMessageSender) {
        this.friendMessageSender = friendMessageSender;
    }

    @EventHandler
    public void onFriendRemoved(FriendRemovedEvent event) {
        Player player = event.getPlayer();
        String removerName = event.getRemoverName();

        this.friendMessageSender.sendFriendMessage(
                player,
                new FriendRemovedMessage(removerName)
        );
    }
}
