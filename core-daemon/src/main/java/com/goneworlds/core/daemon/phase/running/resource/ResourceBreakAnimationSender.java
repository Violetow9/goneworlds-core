package com.goneworlds.core.daemon.phase.running.resource;

import com.comphenix.protocol.ProtocolLibrary;
import com.google.inject.Inject;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 26/05/2025
 */

public class ResourceBreakAnimationSender {
    private final Plugin plugin;

    @Inject
    public ResourceBreakAnimationSender(
            Plugin plugin
    ) {
        this.plugin = plugin;
    }

    public @NotNull ResourceBreakAnimationTask playAnimation(@NotNull Player player, @NotNull Block block) {
        ResourceBreakAnimation animation = new ProtocolibResourceBreakAnimation(
                this.plugin,
                ProtocolLibrary.getProtocolManager(),
                player,
                block
        );

        return new ResourceBreakAnimationTask(this.plugin, animation);
    }
}
