package com.goneworlds.core.daemon.phase.running.world;

import com.goneworlds.core.daemon.world.WorldPosition;
import lombok.RequiredArgsConstructor;
import org.bukkit.World;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 3/7/25
 */

@RequiredArgsConstructor
public class BukkitGameWorld implements GameWorld {
    private final World world;
    private final WorldPosition topCorner;
    private final WorldPosition bottomCorner;

    @Override
    public @NotNull WorldPosition getTopCorner() {
        return this.topCorner;
    }

    @Override
    public @NotNull WorldPosition getBottomCorner() {
        return this.bottomCorner;
    }

    @Override
    public int getHighestBlockYAt(int x, int z) {
        return this.world.getHighestBlockYAt(x, z);
    }

    @Override
    public @NotNull GameWorldBlock getBlockAt(int x, int y, int z) {
        return new BukkitGameWorldBlock(this.world.getBlockAt(x, y, z));
    }
}
