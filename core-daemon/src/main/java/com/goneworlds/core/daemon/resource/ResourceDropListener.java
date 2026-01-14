package com.goneworlds.core.daemon.resource;

import com.google.inject.Inject;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockDamageEvent;
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Created by Violetow9 on 27/01/2025
 */

public class ResourceDropListener implements Listener {
    private final Map<UUID, Integer> miningProgress = new ConcurrentHashMap<>();
    private final Map<UUID, Block> miningBlocks = new ConcurrentHashMap<>();

    private final ResourceGeneration resourceGeneration;
    private final ResourcePositionMapper resourcePositionMapper;
    private final ResourceDropService resourceDropService;

    @Inject
    public ResourceDropListener(
            ResourceGeneration resourceGeneration,
            ResourcePositionMapper resourcePositionMapper,
            ResourceDropService resourceDropService
    ) {
        this.resourceGeneration = resourceGeneration;
        this.resourcePositionMapper = resourcePositionMapper;
        this.resourceDropService = resourceDropService;
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        UUID playerId = event.getPlayer().getUniqueId();
        this.miningProgress.remove(playerId);
        this.miningBlocks.remove(playerId);
    }

//    @EventHandler
//    public void onBreak(BlockBreakEvent event) {
//        Block block = event.getBlock();
//
//        ResourcePosition resourcePosition = this.resourcePositionMapper.fromLocation(block.getLocation());
//        ResourceType resourceType = this.resourceGeneration.resources().get(resourcePosition);
//        if (resourceType == null || !this.resourceDropService.isDropableResource(block.getType())) {
//            return;
//        }
//
//        event.setCancelled(true);
//    }
//
//    @EventHandler
//    public void onDamage(BlockDamageEvent event) {
//        Block block = event.getBlock();
//        Player player = event.getPlayer();
//
//        player.sendBlockDamage(block.getLocation(), 0.1f);
//
//        UUID playerId = player.getUniqueId();
//
//        ResourcePosition resourcePosition = this.resourcePositionMapper.fromLocation(block.getLocation());
//        ResourceType resourceType = this.resourceGeneration.resources().get(resourcePosition);
//        if (resourceType == null || !this.resourceDropService.isDropableResource(block.getType())) {
//            this.miningBlocks.remove(playerId);
//            this.miningProgress.remove(playerId);
//
//            PacketContainer resetPacket = this.protocolManager.createPacket(PacketType.Play.Server.BLOCK_BREAK_ANIMATION);
//            resetPacket.getIntegers().write(0, block.getLocation().hashCode());
//            resetPacket.getBlockPositionModifier().write(0, new BlockPosition(block.getX(), block.getY(), block.getZ()));
//            resetPacket.getIntegers().write(1, -1);
//
//            this.protocolManager.sendServerPacket(player, resetPacket);
//
//            return;
//        }
//        event.setInstaBreak(false);
//
//        this.miningBlocks.computeIfAbsent(playerId, uuid -> {
//            this.miningProgress.put(playerId, 1);
//            return block;
//        });
//
//        int progression = this.miningProgress.getOrDefault(playerId, 0);
//        progression++;
//
//        int maxProgress = resourceType.getMiningResistance();
//
//        if (progression < maxProgress) {
//            this.miningProgress.put(playerId, progression);
//            player.sendMessage(Component.text("Mining progression: " + progression + "/" + maxProgress));
//
//            PacketContainer packet = this.protocolManager.createPacket(PacketType.Play.Server.BLOCK_BREAK_ANIMATION);
//            packet.getIntegers().write(0, block.getLocation().hashCode());
//            packet.getBlockPositionModifier().write(0, new BlockPosition(block.getX(), block.getY(), block.getZ()));
//            packet.getIntegers().write(1, progression);
//
//            this.protocolManager.sendServerPacket(player, packet);
//            player.sendMessage(Component.text("Sending packet"));
//            return;
//        }
//
//        this.miningProgress.remove(playerId);
//        this.miningBlocks.remove(playerId);
//
//        block.breakNaturally();
//        this.resourceDropService.handleDropResource(block.getLocation(), resourceType);
//        player.playSound(block.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.5f, 1.0f);
//        player.sendMessage(Component.text("You mined a block!"));
//    }

    @EventHandler
    public void onBreak(BlockBreakEvent event) {
        Block block = event.getBlock();

        ResourcePosition resourcePosition = this.resourcePositionMapper.fromLocation(block.getLocation());
        ResourceType resourceType = this.resourceGeneration.resources().get(resourcePosition);
        if (resourceType == null || !this.resourceDropService.isDropableResource(block.getType())) {
            return;
        }

        event.setExpToDrop(0);
        event.setDropItems(false);
        this.resourceDropService.handleDropResource(
                block.getLocation(),
                resourceType
        );
        event.getPlayer().playSound(
                block.getLocation(),
                Sound.ENTITY_EXPERIENCE_ORB_PICKUP,
                0.5f,
                1.0f
        );
    }

    @EventHandler
    public void onDamage(BlockDamageEvent event) {
        Block block = event.getBlock();
        Player player = event.getPlayer();
        UUID playerId = player.getUniqueId();

        ResourcePosition resourcePosition = this.resourcePositionMapper.fromLocation(block.getLocation());
        ResourceType resourceType = this.resourceGeneration.resources().get(resourcePosition);
        
        if (resourceType == null || !this.resourceDropService.isDropableResource(block.getType())) {
            this.miningBlocks.remove(playerId);
            this.miningProgress.remove(playerId);
            //Objects.requireNonNull(player.getAttribute(Attribute.MINING_EFFICIENCY));
            return;
        }
        event.setInstaBreak(false);

        if (this.miningBlocks.containsKey(playerId)) {
            return;
        }

        this.miningBlocks.put(playerId, block);
//        player.addPotionEffect(new PotionEffect(
//                PotionEffectType.SLOW_DIGGING,
//                Integer.MAX_VALUE,
//                resourceType.getMiningResistance()
//        ));
    }
}
