package com.goneworlds.core.daemon.phase.running.resource;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolManager;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.wrappers.BlockPosition;
import lombok.RequiredArgsConstructor;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 26/05/2025
 */

@RequiredArgsConstructor
public class ProtocolibResourceBreakAnimation implements ResourceBreakAnimation {
    private static final Logger LOGGER = LoggerFactory.getLogger(ProtocolibResourceBreakAnimation.class);

    private final Plugin plugin;
    private final ProtocolManager protocolManager;
    private final Player player;
    private final Block block;

    @Override
    public void sendCrack(int stage) {
        PacketContainer packet = this.protocolManager.createPacket(PacketType.Play.Server.BLOCK_BREAK_ANIMATION);
        int entityId = this.block.hashCode() & Integer.MAX_VALUE;

        packet.getIntegers().write(0, entityId);
        packet.getBlockPositionModifier().write(
                0,
                new BlockPosition(this.block.getX(), this.block.getY(), this.block.getZ())
        );
        packet.getIntegers().write(1, stage);

        try {
            this.protocolManager.sendServerPacket(this.player, packet);
        } catch (Exception e) {
            LOGGER.error(e.getMessage());
        }
    }
}
