package com.goneworlds.core.bukkit.group.invite;

import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.google.inject.Inject;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 19/09/2025
 */

public class GroupInviteEventListener implements Listener {
    private final GroupMessageSender groupMessageSender;

    @Inject
    public GroupInviteEventListener(GroupMessageSender groupMessageSender) {
        this.groupMessageSender = groupMessageSender;
    }

    @EventHandler
    public void onGroupInvite(GroupInviteEvent event) {
        this.groupMessageSender.sendGroupMessage(
                event.getPlayer(),
                new GroupInviteMessage(
                        event.getInviterName(),
                        event.getInviteeName()
                )
        );
    }
}
