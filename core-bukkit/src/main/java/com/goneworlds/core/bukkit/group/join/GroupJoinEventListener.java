package com.goneworlds.core.bukkit.group.join;

import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 20/09/2025
 */

public class GroupJoinEventListener implements Listener {
    private final GroupMessageSender groupMessageSender;

    @Inject
    public GroupJoinEventListener(GroupMessageSender groupMessageSender) {
        this.groupMessageSender = groupMessageSender;
    }

    @EventHandler
    public void onGroupJoin(GroupJoinEvent event) {
        Player player = event.getPlayer();
        String memberName = event.getMemberName();

        this.groupMessageSender.sendGroupMessage(
                player,
                new GroupJoinMessage(memberName)
        );
    }
}
