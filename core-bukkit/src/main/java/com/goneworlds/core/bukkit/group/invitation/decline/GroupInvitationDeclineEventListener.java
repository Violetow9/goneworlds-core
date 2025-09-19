package com.goneworlds.core.bukkit.group.invitation.decline;

import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 19/09/2025
 */

public class GroupInvitationDeclineEventListener implements Listener {
    private final GroupMessageSender groupMessageSender;

    @Inject
    public GroupInvitationDeclineEventListener(GroupMessageSender groupMessageSender) {
        this.groupMessageSender = groupMessageSender;
    }

    @EventHandler
    public void onGroupInvitationDecline(GroupInvitationDeclineEvent event) {
        Player player = event.getPlayer();
        String inviteeName = event.getInviteeName();

        this.groupMessageSender.sendGroupMessage(
                player,
                new GroupInvitationDeclineMessage(player.getName(), inviteeName)
        );
    }
}
