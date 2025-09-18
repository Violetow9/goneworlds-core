package com.goneworlds.core.bukkit.group.leave;

import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class GroupMemberLeftEventListener implements Listener {
    private final GroupMessageSender groupMessageSender;

    @Inject
    public GroupMemberLeftEventListener(GroupMessageSender groupMessageSender) {
        this.groupMessageSender = groupMessageSender;
    }

    @EventHandler
    public void onGroupMemberLeft(GroupMemberLeftEvent event) {
        Player player = event.getPlayer();
        String memberName = event.getMemberName();

        this.groupMessageSender.sendGroupMessage(
                player,
                new GroupMemberLeftMessage(memberName)
        );
    }
}
