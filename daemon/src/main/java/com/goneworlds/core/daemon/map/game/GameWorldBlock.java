package com.goneworlds.core.daemon.map.game;

import org.bukkit.Material;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 3/7/25
 */

public interface GameWorldBlock {
    @NotNull Material getType();

    boolean isSolid();

    boolean isAir();
}
