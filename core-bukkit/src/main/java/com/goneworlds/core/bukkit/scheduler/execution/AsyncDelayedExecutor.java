package com.goneworlds.core.bukkit.scheduler.execution;

import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 14/07/2024
 */

public class AsyncDelayedExecutor implements DelayedExecutor {
    @Override
    public @NotNull BukkitTask execute(@NotNull Plugin plugin, @NotNull Runnable runnable, int delay) {
        return plugin.getServer().getScheduler().runTaskLaterAsynchronously(plugin, runnable, delay);
    }
}
