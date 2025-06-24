package com.goneworlds.core.daemon.phase.running.world;

import lombok.RequiredArgsConstructor;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 3/7/25
 */

@RequiredArgsConstructor
public class BukkitGameWorldBlock implements GameWorldBlock {
    private final Block block;

    @Override
    public @NotNull Material getType() {
        return this.block.getType();
    }

    @Override
    public boolean isSolid() {
        return this.block.isSolid();
    }

    @Override
    public boolean isAir() {
        return switch (this.block.getType()) {
            case AIR, CAVE_AIR, VOID_AIR -> true;
            default -> false;
        };
    }
}
