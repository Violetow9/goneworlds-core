package com.goneworlds.core.daemon.resource;

import com.google.inject.Inject;
import org.bukkit.FluidCollisionMode;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerAnimationEvent;
import org.bukkit.event.player.PlayerAnimationType;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Created by Violetow9 on 26/05/2025
 */

public class ResourceBreakAnimationListener implements Listener {
    private final ResourceBreakAnimationService resourceBreakAnimationService;

    private final Map<Location, ResourceBreakAnimationTask> tasks = new ConcurrentHashMap<>();

    @Inject
    public ResourceBreakAnimationListener(ResourceBreakAnimationService resourceBreakAnimationService) {
        this.resourceBreakAnimationService = resourceBreakAnimationService;
    }

    /*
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

     */

    @EventHandler
    public void onMine(PlayerAnimationEvent e) {
        UUID uuid = e.getPlayer().getUniqueId();
        Player player = e.getPlayer();
        if (!e.getAnimationType().equals(PlayerAnimationType.ARM_SWING)) {
            return;
        }

        // get the block the player is looking at.
        // you may notice that 3 sometimes isn't enough, you might want to increase this to 4.
        Block block = player.getTargetBlockExact(3, FluidCollisionMode.NEVER);
        if (block == null || block.getType().isAir()) {
            return;
        }
        this.resourceBreakAnimationService.updateAndNextPhase(player); // update the mining phase.

        // send the block stage before updating mining. This will attempt to prevent placing blocks making destruction animations.
        int blockStage = this.resourceBreakAnimationService.getBlockStage(block.getLocation());
        this.resourceBreakAnimationService.sendBlockDamage(player, block.getLocation(), blockStage); // send the block damage packet
        blockStage = ((blockStage + 1) % 10); // increment the block stage, if it's already 10, set it back to 0.
        this.resourceBreakAnimationService.setBlockStage(block.getLocation(), blockStage);

        if (blockStage == 0) {
            this.resourceBreakAnimationService.removeBlockStage(block.getLocation()); // remove the block stage
            block.breakNaturally(player.getInventory().getItemInMainHand()); // break the block
        }
    }
}
