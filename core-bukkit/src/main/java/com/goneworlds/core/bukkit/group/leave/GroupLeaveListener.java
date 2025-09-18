package com.goneworlds.core.bukkit.group.leave;

import com.goneworlds.core.bukkit.group.GroupRepository;
import com.google.inject.Inject;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

/**
 * Created by Violetow9 on 13/09/2025
 */

public class GroupLeaveListener implements Listener {
    private final GroupRepository groupRepository;

    @Inject
    public GroupLeaveListener(GroupRepository groupRepository) {
        this.groupRepository = groupRepository;
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        this.groupRepository.delete(event.getPlayer().getUniqueId());
    }
}
