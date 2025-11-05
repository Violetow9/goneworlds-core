package com.goneworlds.core.daemon.resource;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolManager;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.wrappers.BlockPosition;
import com.google.inject.Inject;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

/**
 * Created by Violetow9 on 11/5/25
 */

public class ResourceBreakAnimationService {
    private final HashMap<UUID, Long> nextPhase = new HashMap<>();
    private final HashMap<Location, Integer> blockStages = new HashMap<>();

    private final ProtocolManager protocolManager;

    @Inject
    public ResourceBreakAnimationService(ProtocolManager protocolManager) {
        this.protocolManager = protocolManager;
    }

    public long getNextPhase(Player player) {
        return this.nextPhase.get(player.getUniqueId());
    }

    public boolean updatePhaseCooldown(Player player) {
        List<UUID> toRemove = new ArrayList<>();
        this.nextPhase.forEach((uuid, phase) -> {
            if (phase <= System.currentTimeMillis()) {
                toRemove.add(uuid);
            }
        });

        toRemove.forEach(this.nextPhase::remove);
        if (this.nextPhase.containsKey(player.getUniqueId())) {
            return false;
        }
        nextPhase(player);
        return true;
    }

    public void nextPhase(Player player) {
        this.nextPhase.put(
                player.getUniqueId(),
                System.currentTimeMillis() + 400
        );
    }

    public boolean updateAndNextPhase(Player player) {
        if (updatePhaseCooldown(player)) {
            nextPhase(player);
            return true;
        }
        return false;
    }

    public int getBlockStage(Location loc) {
        return blockStages.getOrDefault(loc, 0);
    }

    public void setBlockStage(Location loc, int stage) {
        blockStages.remove(loc);
        blockStages.put(loc, stage);
    }

    public void removeBlockStage(Location loc) {
        blockStages.remove(loc);
    }

    public void sendBlockDamage(Player player, Location location, float progress) {
        int locationId = location.getBlockX() + location.getBlockY() + location.getBlockZ();
        PacketContainer packet = this.protocolManager.createPacket(PacketType.Play.Server.BLOCK_BREAK_ANIMATION);
        // set entity ID to the location so the block break animation doesn't break (this is why we need packets).
        packet.getIntegers().write(0, locationId);
        packet.getBlockPositionModifier().write(0, new BlockPosition(location.toVector()));
        packet.getIntegers().write(1, getBlockStage(location));
        this.protocolManager.sendServerPacket(player, packet);
    }
}
