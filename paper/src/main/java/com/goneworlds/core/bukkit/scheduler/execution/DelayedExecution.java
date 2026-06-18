package com.goneworlds.core.bukkit.scheduler.execution;

import com.goneworlds.core.bukkit.scheduler.ExecutionStrategy;
import lombok.RequiredArgsConstructor;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 14/07/2024
 */

@RequiredArgsConstructor
public class DelayedExecution implements ExecutionStrategy {
    private final Plugin plugin;
    private final DelayedExecutor delayedExecutor;
    private final int delay;

    @Override
    public int execute(@NotNull Runnable runnable) {
        return this.delayedExecutor.execute(this.plugin, runnable, this.delay).getTaskId();
    }
}
