package com.goneworlds.core.daemon.phase.running.resource;

import com.google.inject.Inject;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockDamageEvent;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Created by Violetow9 on 26/05/2025
 */

public class ResourceBreakAnimationListener implements Listener {
    private final ResourceBreakAnimationSender resourceBreakAnimationSender;

    private final Map<Location, ResourceBreakAnimationTask> tasks = new ConcurrentHashMap<>();

    @Inject
    public ResourceBreakAnimationListener(ResourceBreakAnimationSender resourceBreakAnimationSender) {
        this.resourceBreakAnimationSender = resourceBreakAnimationSender;
    }

    @EventHandler(ignoreCancelled = true)
    public void onDamage(BlockDamageEvent event) {
        Player player = event.getPlayer();
        Block block = event.getBlock();

        Location key = block.getLocation();
        ResourceBreakAnimationTask prev = this.tasks.remove(key);
        if (prev != null) {
            prev.cancel();
        }

        ResourceBreakAnimationTask task = this.resourceBreakAnimationSender.playAnimation(player, block);
        task.start();
        this.tasks.put(key, task);
    }

    @EventHandler
    public void onBreak(BlockBreakEvent event) {
        Location key = event.getBlock().getLocation();
        ResourceBreakAnimationTask task = this.tasks.remove(key);
        if (task != null) {
            task.cancel();
        }
    }
}
