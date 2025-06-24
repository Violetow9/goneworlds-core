package com.goneworlds.core.bukkit.scheduler;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 14/07/2024
 */

public interface ExecutionStrategy {
    int execute(@NotNull Runnable runnable);
}
