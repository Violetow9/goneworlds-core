package com.goneworlds.core.daemon.phase.running.border;

import lombok.RequiredArgsConstructor;
import org.bukkit.World;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 5/27/25
 */

@RequiredArgsConstructor
public class BukkitBorder implements Border {
    private final World world;

    @Override
    public void size(double size) {
        this.world.getWorldBorder().setSize(size);
    }

    @Override
    public void size(double size, int time, @NotNull TimeUnit unit) {
        this.world.getWorldBorder().setSize(size, unit, time);
    }

    @Override
    public double size() {
        return this.world.getWorldBorder().getSize();
    }
}
