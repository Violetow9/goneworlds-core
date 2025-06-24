package com.goneworlds.core.daemon.phase.running.border;

import com.goneworlds.core.bukkit.scheduler.CountdownTask;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.google.inject.Inject;
import org.bukkit.plugin.Plugin;

import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 13/07/2024
 */

public class BorderShrinkCountdownTask implements CountdownTask {
    private final Plugin plugin;
    private final TaskService taskService;
    private final Border border;
    private final BorderConfig borderConfig;

    @Inject
    public BorderShrinkCountdownTask(
            Plugin plugin,
            TaskService taskService,
            Border border,
            BorderConfig borderConfig
    ) {
        this.plugin = plugin;
        this.taskService = taskService;
        this.border = border;
        this.borderConfig = borderConfig;
    }

    @Override
    public void onTick(int tick) {
        this.plugin.getServer().getPluginManager().callEvent(
                new BorderShrinkCountdownEvent(tick)
        );
    }

    @Override
    public void complete() {
        this.taskService.newSyncTask(() -> {
            this.plugin.getServer().getPluginManager().callEvent(
                    new BorderShrinkStartEvent()
            );
            this.border.size(
                    this.borderConfig.endingSize(),
                    this.borderConfig.secondsToFullyShrink(),
                    TimeUnit.SECONDS
            );
        }).execute();
    }
}
