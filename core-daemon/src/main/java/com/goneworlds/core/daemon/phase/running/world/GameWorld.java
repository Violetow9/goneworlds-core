package com.goneworlds.core.daemon.phase.running.world;

import com.goneworlds.core.daemon.world.WorldPosition;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 3/7/25
 */

public interface GameWorld {
    @NotNull WorldPosition getTopCorner();

    @NotNull WorldPosition getBottomCorner();

    int getHighestBlockYAt(int x, int z);

    @NotNull GameWorldBlock getBlockAt(int x, int y, int z);
}
