package com.goneworlds.core.bukkit.friend.request.receive;

import com.goneworlds.core.bukkit.friend.FriendMessageSender;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class FriendRequestReceiveEventListener implements Listener {
    private final FriendMessageSender friendMessageSender;

    @Inject
    public FriendRequestReceiveEventListener(FriendMessageSender friendMessageSender) {
        this.friendMessageSender = friendMessageSender;
    }

    @EventHandler
    public void onFriendRequestReceive(FriendRequestReceiveEvent event) {
        Player invitee = event.getInvitee();
        String inviterName = event.getInviterName();

        this.friendMessageSender.sendFriendMessage(
                invitee,
                new FriendRequestReceiveMessage(inviterName)
        );
    }
}
