package com.goneworlds.core.bukkit.scheduler;

import lombok.AllArgsConstructor;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 14/07/2024
 */

@AllArgsConstructor
public class Countdown implements RepeatingAction {
    private final CountdownTask countdownTask;
    private int timesToExecuteRemaining;

    @Override
    public void run(@NotNull SchedulerTask owner) {
        this.timesToExecuteRemaining--;

        if (this.timesToExecuteRemaining <= 0) {
            this.countdownTask.complete();
            owner.cancel();
            return;
        }
        this.countdownTask.onTick(this.timesToExecuteRemaining);
    }
}
