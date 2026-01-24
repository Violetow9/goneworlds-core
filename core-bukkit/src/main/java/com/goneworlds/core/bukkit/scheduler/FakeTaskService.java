package com.goneworlds.core.bukkit.scheduler;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 22/02/2025
 */

public class FakeTaskService implements TaskService {

    @NotNull
    @Override
    public Task newSyncTask(@NotNull Runnable runnable) {
        return new DelegatingTask(runnable, runnable1 -> {
            runnable1.run();
            return 0;
        });
    }

    @NotNull
    @Override
    public Task newAsyncTask(@NotNull Runnable runnable) {
        return newSyncTask(runnable);
    }

    @NotNull
    @Override
    public Task newSyncDelayedTask(@NotNull Runnable runnable, int delay) {
        return newSyncTask(runnable);
    }

    @NotNull
    @Override
    public Task newAsyncDelayedTask(@NotNull Runnable runnable, int delay) {
        return newSyncTask(runnable);
    }

    @NotNull
    @Override
    public RepeatingTask newRepeatingTask(@NotNull Runnable runnable, int periodInMillis) {
        return new AbstractRepeatingTask(new SchedulerTask() {
            @Override
            public int getTaskId() {
                return 0;
            }

            @Override
            public void cancel() {

            }

            @Override
            public void start() {
                runnable.run();
            }
        });
    }

    @NotNull
    @Override
    public RepeatingTask newAsyncRepeatingTask(@NotNull Runnable runnable, int periodInMillis) {
        return newRepeatingTask(runnable, periodInMillis);
    }

    @NotNull
    @Override
    public Timer newTimer(@NotNull CountdownTask countdownTask, int interval, int timesToRun) {
        return new Timer() {
            int ticks = 0;

            @Override
            public void start() {
                countdownTask.onTick(this.ticks++);
            }

            @Override
            public void stop() {
                countdownTask.complete();
            }
        };
    }

    @NotNull
    @Override
    public Timer newAsyncTimer(@NotNull CountdownTask countdownTask, int interval, int timesToRun) {
        return newTimer(countdownTask, interval, timesToRun);
    }
}
