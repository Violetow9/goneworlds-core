package com.goneworlds.core.daemon.border;

import com.goneworlds.core.bukkit.scheduler.CountdownTask;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.daemon.phase.PhaseConfig;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.plugin.Plugin;

import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 13/07/2024
 */

@Singleton
public class BorderShrinkCountdownTask implements CountdownTask {
    private final Plugin plugin;
    private final TaskService taskService;
    private final Border border;
    private final PhaseConfig phaseConfig;

    @Inject
    public BorderShrinkCountdownTask(
            Plugin plugin,
            TaskService taskService,
            Border border,
            PhaseConfig phaseConfig
    ) {
        this.plugin = plugin;
        this.taskService = taskService;
        this.border = border;
        this.phaseConfig = phaseConfig;
    }

    @Override
    public void onTick(int tick) {
        this.plugin.getServer().getPluginManager().callEvent(new BorderShrinkCountdownEvent(tick));
    }

    @Override
    public void complete() {
        this.taskService.newSyncTask(() -> {
            this.plugin.getServer().getPluginManager().callEvent(new BorderShrinkStartEvent());
            this.border.size(
                    this.phaseConfig.running().border().endingSize(),
                    this.phaseConfig.running().border().secondsToFullyShrink(),
                    TimeUnit.SECONDS
            );
        }).execute();
    }
}
