package com.goneworlds.core.bukkit.friend.request.accept;

import com.goneworlds.core.bukkit.friend.FriendMessageSender;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 17/09/2025
 */

public class FriendRequestAcceptedEventListener implements Listener {
    private final FriendMessageSender friendMessageSender;

    @Inject
    public FriendRequestAcceptedEventListener(FriendMessageSender friendMessageSender) {
        this.friendMessageSender = friendMessageSender;
    }

    @EventHandler
    public void onFriendRequestAccepted(FriendRequestAcceptedEvent event) {
        Player invitee = event.getInvitee();
        String inviterName = event.getInviterName();

        this.friendMessageSender.sendFriendMessage(
                invitee,
                new FriendRequestAcceptedEventMessage(inviterName)
        );
    }
}
