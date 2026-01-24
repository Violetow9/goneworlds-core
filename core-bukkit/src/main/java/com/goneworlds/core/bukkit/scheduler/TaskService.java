package com.goneworlds.core.bukkit.scheduler;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 14/07/2024
 */

public interface TaskService {
    @NotNull Task newSyncTask(@NotNull Runnable runnable);

    @NotNull Task newAsyncTask(@NotNull Runnable runnable);

    @NotNull Task newSyncDelayedTask(@NotNull Runnable runnable, int delay);

    @NotNull Task newAsyncDelayedTask(@NotNull Runnable runnable, int delay);

    @NotNull RepeatingTask newRepeatingTask(@NotNull Runnable runnable, int periodInMillis);

    @NotNull RepeatingTask newAsyncRepeatingTask(@NotNull Runnable runnable, int periodInMillis);

    @NotNull Timer newTimer(@NotNull CountdownTask countdownTask, int interval, int timesToRun);

    @NotNull Timer newAsyncTimer(@NotNull CountdownTask countdownTask, int interval, int timesToRun);
}
