package com.goneworlds.core.daemon.world;

import org.bukkit.World;
import org.jetbrains.annotations.NotNull;

public interface WorldConfigurator {
    void configureWorld(@NotNull World world, @NotNull WorldConfiguration configuration);
}
