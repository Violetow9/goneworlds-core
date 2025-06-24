package com.goneworlds.core.bukkit.scheduler;

import lombok.RequiredArgsConstructor;

/**
 * Created by Violetow9 on 14/07/2024
 */

@RequiredArgsConstructor
public class DelegatingTask implements Task {
    private final Runnable job;
    private final ExecutionStrategy executionStrategy;

    @Override
    public void execute() {
        this.executionStrategy.execute(this.job);
    }
}
