package com.goneworlds.core.bukkit.scheduler;

import com.google.common.base.Preconditions;
import lombok.RequiredArgsConstructor;

/**
 * Created by Violetow9 on 14/07/2024
 */

@RequiredArgsConstructor
public class AbstractRepeatingTask implements RepeatingTask {
    private final SchedulerTask schedulerTask;

    @Override
    public void start() {
        Preconditions.checkState(this.schedulerTask.getTaskId() == -1, "Task is already running");
        this.schedulerTask.start();
    }

    @Override
    public void stop() {
        Preconditions.checkState(this.schedulerTask.getTaskId() != -1, "Task is not running");
        this.schedulerTask.cancel();
    }
}
