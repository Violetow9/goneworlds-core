package com.goneworlds.core.bukkit.group.kick;

import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 20/09/2025
 */

public class GroupKickEventListener implements Listener {
    private final GroupMessageSender groupMessageSender;

    @Inject
    public GroupKickEventListener(GroupMessageSender groupMessageSender) {
        this.groupMessageSender = groupMessageSender;
    }

    @EventHandler
    public void onGroupKick(GroupKickEvent event) {
        Player player = event.getPlayer();
        String memberName = event.getMemberName();

        this.groupMessageSender.sendGroupMessage(
                player,
                new GroupKickMessage(memberName)
        );
    }
}
