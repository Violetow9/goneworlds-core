package com.goneworlds.core.bukkit.friend.request.decline;

import com.goneworlds.core.bukkit.friend.FriendMessageSender;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class FriendRequestDeclinedEventListener implements Listener {
    private final FriendMessageSender friendMessageSender;

    @Inject
    public FriendRequestDeclinedEventListener(FriendMessageSender friendMessageSender) {
        this.friendMessageSender = friendMessageSender;
    }

    @EventHandler
    public void onFriendRequestDeclined(FriendRequestDeclinedEvent event) {
        Player invitee = event.getInvitee();
        String inviterName = event.getInviterName();

        this.friendMessageSender.sendFriendMessage(invitee, new FriendRequestDeclinedMessage(inviterName));
    }
}
