package com.goneworlds.core.bukkit.scheduler.execution;

import com.goneworlds.core.bukkit.scheduler.ExecutionStrategy;
import lombok.RequiredArgsConstructor;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 14/07/2024
 */

@RequiredArgsConstructor
public class ImmediateExecution implements ExecutionStrategy {
    private final Plugin plugin;

    @Override
    public int execute(@NotNull Runnable runnable) {
        return this.plugin.getServer().getScheduler().runTask(this.plugin, runnable).getTaskId();
    }
}
