package com.goneworlds.core.daemon.phase.running.resource;

import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;

/**
 * Created by Violetow9 on 26/05/2025
 */

@RequiredArgsConstructor
public class ResourceBreakAnimationTask implements Runnable {
    private final Plugin plugin;
    private final ResourceBreakAnimation resourceBreakAnimation;

    private int stage = 0;
    private int taskId;

    public void start() {
        this.taskId = Bukkit.getScheduler().runTaskTimer(
                this.plugin,
                this,
                0L,
                20L
        ).getTaskId();
    }

    public void cancel() {
        Bukkit.getScheduler().cancelTask(this.taskId);
        this.resourceBreakAnimation.sendCrack(-1);
    }

    @Override
    public void run() {
        // TODO: Check wether the block's type is still valid for breaking
        if (this.stage > 8) {
            cancel();
            return;
        }
        this.resourceBreakAnimation.sendCrack(this.stage++);
    }
}
