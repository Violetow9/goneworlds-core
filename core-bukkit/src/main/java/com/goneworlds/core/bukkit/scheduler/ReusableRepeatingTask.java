package com.goneworlds.core.bukkit.scheduler;

import lombok.RequiredArgsConstructor;

import java.util.function.Supplier;

/**
 * Created by Violetow9 on 14/07/2024
 */

@RequiredArgsConstructor
public class ReusableRepeatingTask implements RepeatingTask {
    private final Supplier<RepeatingTask> taskProvider;

    private RepeatingTask currentTask;

    @Override
    public void start() {
        this.currentTask = this.taskProvider.get();
        this.currentTask.start();
    }

    @Override
    public void stop() {
        this.currentTask.stop();
    }
}
