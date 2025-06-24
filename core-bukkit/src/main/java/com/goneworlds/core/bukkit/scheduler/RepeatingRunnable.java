package com.goneworlds.core.bukkit.scheduler;

import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 14/07/2024
 */

@RequiredArgsConstructor
public class RepeatingRunnable implements RepeatingAction {
    private final Runnable runnable;

    @Override
    public void run(@NotNull SchedulerTask owner) {
        this.runnable.run();
    }
}
