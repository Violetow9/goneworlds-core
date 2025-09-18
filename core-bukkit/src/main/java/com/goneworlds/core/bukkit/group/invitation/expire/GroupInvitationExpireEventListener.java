package com.goneworlds.core.bukkit.group.invitation.expire;

import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class GroupInvitationExpireEventListener implements Listener {
    private final GroupMessageSender groupMessageSender;

    @Inject
    public GroupInvitationExpireEventListener(GroupMessageSender groupMessageSender) {
        this.groupMessageSender = groupMessageSender;
    }

    @EventHandler
    public void onGroupInvitationExpire(GroupInvitationExpireEvent event) {
        Player player = event.getPlayer();
        String inviterName = event.getInviterName();
        String inviteeName = event.getInviteeName();

        this.groupMessageSender.sendGroupMessage(
                player,
                new GroupInvitationExpireMessage(inviterName, inviteeName)
        );
    }
}
