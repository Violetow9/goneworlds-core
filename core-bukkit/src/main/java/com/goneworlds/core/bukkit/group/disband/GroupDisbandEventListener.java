package com.goneworlds.core.bukkit.group.disband;

import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.goneworlds.core.bukkit.group.GroupRepository;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class GroupDisbandEventListener implements Listener {
    private final GroupRepository groupRepository;
    private final GroupMessageSender groupMessageSender;

    @Inject
    public GroupDisbandEventListener(
            GroupRepository groupRepository,
            GroupMessageSender groupMessageSender
    ) {
        this.groupRepository = groupRepository;
        this.groupMessageSender = groupMessageSender;
    }

    @EventHandler
    public void onGroupDisbanded(GroupDisbandEvent event) {
        Player player = event.getPlayer();
        
        this.groupRepository.delete(player.getUniqueId());
        this.groupMessageSender.sendGroupMessage(
                player,
                new GroupDisbandMessage()
        );
    }
}
