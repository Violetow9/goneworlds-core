package com.goneworlds.core.bukkit.group.chat;

import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class GroupMemberChatEventListener implements Listener {
    private final GroupMessageSender groupMessageSender;

    @Inject
    public GroupMemberChatEventListener(GroupMessageSender groupMessageSender) {
        this.groupMessageSender = groupMessageSender;
    }

    @EventHandler
    public void onGroupMemberChatted(GroupMemberChatEvent event) {
        Player player = event.getPlayer();
        String memberName = event.getMemberName();
        String message = event.getMessage();

        this.groupMessageSender.sendGroupMessage(
                player,
                new GroupMemberChatMessage(memberName, message)
        );
    }
}
