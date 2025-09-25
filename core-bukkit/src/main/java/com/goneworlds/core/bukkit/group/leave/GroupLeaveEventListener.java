package com.goneworlds.core.bukkit.group.leave;

import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class GroupLeaveEventListener implements Listener {
    private final GroupMessageSender groupMessageSender;

    @Inject
    public GroupLeaveEventListener(GroupMessageSender groupMessageSender) {
        this.groupMessageSender = groupMessageSender;
    }

    @EventHandler
    public void onGroupMemberLeft(GroupLeaveEvent event) {
        Player player = event.getPlayer();
        String memberName = event.getMemberName();

        this.groupMessageSender.sendGroupMessage(
                player,
                new GroupLeaveMessage(memberName)
        );
    }
}
