package com.goneworlds.core.bukkit.scheduler;

import com.goneworlds.core.bukkit.scheduler.execution.*;
import com.google.inject.Inject;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 22/02/2025
 */

public class BukkitTaskService implements TaskService {
    private final Plugin plugin;

    @Inject
    public BukkitTaskService(Plugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public @NotNull Task newSyncTask(@NotNull Runnable runnable) {
        return new DelegatingTask(runnable, new ImmediateExecution(this.plugin));
    }

    @Override
    public @NotNull Task newAsyncTask(@NotNull Runnable runnable) {
        return new AsyncProcedure(runnable, this.plugin);
    }

    @Override
    public @NotNull Task newSyncDelayedTask(@NotNull Runnable runnable, int delay) {
        return new DelegatingTask(runnable, new DelayedExecution(
                this.plugin,
                new SyncDelayedExecutor(),
                delay
        ));
    }

    @Override
    public @NotNull Task newAsyncDelayedTask(@NotNull Runnable runnable, int delay) {
        return new DelegatingTask(runnable, new DelayedExecution(
                this.plugin,
                new AsyncDelayedExecutor(),
                delay
        ));
    }

    @Override
    public @NotNull RepeatingTask newRepeatingTask(@NotNull Runnable runnable, int periodInMillis) {
        return new AbstractRepeatingTask(new BukkitSchedulerTask(
                this.plugin,
                new RepeatingExecution(this.plugin, periodInMillis),
                new RepeatingRunnable(runnable)
        ));
    }

    @Override
    public @NotNull RepeatingTask newAsyncRepeatingTask(@NotNull Runnable runnable, int periodInMillis) {
        return new AbstractRepeatingTask(new BukkitSchedulerTask(
                this.plugin,
                new AsyncRepeatingExecution(this.plugin, periodInMillis),
                new RepeatingRunnable(runnable)
        ));
    }

    @Override
    public @NotNull Timer newTimer(@NotNull CountdownTask countdownTask, int interval, int timesToRun) {
        return new TimerAdapter(new ReusableRepeatingTask(() -> new AbstractRepeatingTask(
                new BukkitSchedulerTask(
                        this.plugin,
                        new RepeatingExecution(this.plugin, interval),
                        new Countdown(countdownTask, timesToRun)
                )
        )));
    }

    @Override
    public @NotNull Timer newAsyncTimer(@NotNull CountdownTask countdownTask, int interval, int timesToRun) {
        return new TimerAdapter(new ReusableRepeatingTask(() -> new AbstractRepeatingTask(
                new BukkitSchedulerTask(
                        this.plugin,
                        new AsyncRepeatingExecution(this.plugin, interval),
                        new Countdown(countdownTask, timesToRun)
                )
        )));
    }
}
