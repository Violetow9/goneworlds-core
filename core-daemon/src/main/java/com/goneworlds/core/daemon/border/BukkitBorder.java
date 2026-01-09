package com.goneworlds.core.daemon.border;

import io.papermc.paper.util.Tick;
import lombok.RequiredArgsConstructor;
import org.bukkit.World;
import org.jetbrains.annotations.NotNull;

import java.time.Duration;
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
        this.world.getWorldBorder().changeSize(size, Tick.tick().fromDuration(Duration.of(
                time,
                unit.toChronoUnit()))
        );
    }

    @Override
    public double size() {
        return this.world.getWorldBorder().getSize();
    }
}
