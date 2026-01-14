package com.goneworlds.core.daemon.resource;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolManager;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.wrappers.BlockPosition;
import com.google.inject.Inject;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Service managing block break animation state and player mining cooldowns.
 */

/**
 * Created by Violetow9 on 11/5/25
 */

public class ResourceBreakAnimationService {
    private static final long PHASE_COOLDOWN_MS = 400;

    private final Map<UUID, Long> nextPhase = new ConcurrentHashMap<>();
    private final Map<String, Integer> blockStages = new ConcurrentHashMap<>();

    private final ProtocolManager protocolManager;

    @Inject
    public ResourceBreakAnimationService(ProtocolManager protocolManager) {
        this.protocolManager = protocolManager;
    }

    public long getNextPhase(@NotNull Player player) {
        return this.nextPhase.getOrDefault(player.getUniqueId(), 0L);
    }

    public boolean updatePhaseCooldown(@NotNull Player player) {
        long currentTime = System.currentTimeMillis();

        // Clean up expired entries
        this.nextPhase.entrySet().removeIf(entry -> entry.getValue() <= currentTime);

        if (this.nextPhase.containsKey(player.getUniqueId())) {
            return false;
        }

        nextPhase(player);
        return true;
    }

    public void nextPhase(@NotNull Player player) {
        this.nextPhase.put(
                player.getUniqueId(),
                System.currentTimeMillis() + PHASE_COOLDOWN_MS
        );
    }

    public boolean updateAndNextPhase(@NotNull Player player) {
        // updatePhaseCooldown already calls nextPhase when returning true
        return updatePhaseCooldown(player);
    }

    private @NotNull String toBlockKey(@NotNull Location loc) {
        return loc.getBlockX() + ":" + loc.getBlockY() + ":" + loc.getBlockZ();
    }

    public int getBlockStage(@NotNull Location loc) {
        return this.blockStages.getOrDefault(toBlockKey(loc), 0);
    }

    public void setBlockStage(@NotNull Location loc, int stage) {
        this.blockStages.put(toBlockKey(loc), stage);
    }

    public void removeBlockStage(@NotNull Location loc) {
        this.blockStages.remove(toBlockKey(loc));
    }

    public void sendBlockDamage(@NotNull Player player, @NotNull Location location, int stage) {
        int locationId = location.getBlockX() + location.getBlockY() + location.getBlockZ();
        PacketContainer packet = this.protocolManager.createPacket(PacketType.Play.Server.BLOCK_BREAK_ANIMATION);
        // set entity ID to the location so the block break animation doesn't break (this is why we need packets).
        packet.getIntegers().write(0, locationId);
        packet.getBlockPositionModifier().write(0, new BlockPosition(location.toVector()));
        packet.getIntegers().write(1, stage);
        this.protocolManager.sendServerPacket(player, packet);
    }

    public void clearPlayer(@NotNull UUID playerId) {
        this.nextPhase.remove(playerId);
    }
}
