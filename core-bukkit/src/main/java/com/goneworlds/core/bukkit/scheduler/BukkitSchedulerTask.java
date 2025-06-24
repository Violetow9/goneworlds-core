package com.goneworlds.core.bukkit.scheduler;

import lombok.RequiredArgsConstructor;
import org.bukkit.plugin.Plugin;

/**
 * Created by Violetow9 on 14/07/2024
 */

@RequiredArgsConstructor
public class BukkitSchedulerTask implements SchedulerTask {
    private final Plugin plugin;
    private final ExecutionStrategy repeatingStrategy;
    private final RepeatingAction repeatingAction;

    private int taskId = -1;

    @Override
    public int getTaskId() {
        return this.taskId;
    }

    @Override
    public void cancel() {
        this.plugin.getServer().getScheduler().cancelTask(this.taskId);
        this.taskId = -1;
    }

    @Override
    public void start() {
        this.taskId = this.repeatingStrategy.execute(() -> this.repeatingAction.run(this));
    }
}
