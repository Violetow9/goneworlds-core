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
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Created by Violetow9 on 26/05/2025
 */

public class ResourceBreakAnimationListener implements Listener {
    private final ResourceBreakAnimationService resourceBreakAnimationService;
    private final ResourceGeneration resourceGeneration;
    private final ResourcePositionMapper resourcePositionMapper;
    private final ResourceDropService resourceDropService;

    private final Map<Location, ResourceBreakAnimationTask> tasks = new ConcurrentHashMap<>();

    @Inject
    public ResourceBreakAnimationListener(
            ResourceBreakAnimationService resourceBreakAnimationService,
            ResourceGeneration resourceGeneration,
            ResourcePositionMapper resourcePositionMapper,
            ResourceDropService resourceDropService
    ) {
        this.resourceBreakAnimationService = resourceBreakAnimationService;
        this.resourceGeneration = resourceGeneration;
        this.resourcePositionMapper = resourcePositionMapper;
        this.resourceDropService = resourceDropService;
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        UUID playerId = event.getPlayer().getUniqueId();
        this.resourceBreakAnimationService.clearPlayer(playerId);
    }

    private boolean isResourceBlock(Block block) {
        ResourcePosition resourcePosition = this.resourcePositionMapper.fromLocation(block.getLocation());
        ResourceType resourceType = this.resourceGeneration.resources().get(resourcePosition);
        return resourceType != null && this.resourceDropService.isDropableResource(block.getType());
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
        Player player = e.getPlayer();
        if (!e.getAnimationType().equals(PlayerAnimationType.ARM_SWING)) {
            return;
        }

        // Get the block the player is looking at
        Block block = player.getTargetBlockExact(4, FluidCollisionMode.NEVER);
        if (block == null || block.getType().isAir()) {
            return;
        }

        // Only process resource blocks
        if (!isResourceBlock(block)) {
            return;
        }

        // Check if player can proceed to next mining phase (cooldown check)
        if (!this.resourceBreakAnimationService.updateAndNextPhase(player)) {
            return;
        }

        // Get current block stage and send damage packet
        int blockStage = this.resourceBreakAnimationService.getBlockStage(block.getLocation());
        this.resourceBreakAnimationService.sendBlockDamage(player, block.getLocation(), blockStage);

        // Increment the block stage, if it reaches 10, break the block
        blockStage++;
        if (blockStage >= 10) {
            this.resourceBreakAnimationService.removeBlockStage(block.getLocation());
            block.breakNaturally(player.getInventory().getItemInMainHand());
        } else {
            this.resourceBreakAnimationService.setBlockStage(block.getLocation(), blockStage);
        }
    }
}
