package com.goneworlds.core.bukkit.scheduler;

import lombok.RequiredArgsConstructor;
import org.bukkit.plugin.Plugin;

/**
 * Created by Violetow9 on 14/07/2024
 */

@RequiredArgsConstructor
public class AsyncProcedure implements Task {
    private final Runnable job;
    private final Plugin plugin;

    @Override
    public void execute() {
        this.plugin.getServer().getScheduler().runTaskAsynchronously(this.plugin, this.job);
    }
}
