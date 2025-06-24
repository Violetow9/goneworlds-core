package com.goneworlds.core.bukkit.scheduler;

import lombok.RequiredArgsConstructor;

/**
 * Created by Violetow9 on 14/07/2024
 */

@RequiredArgsConstructor
public class TimerAdapter implements Timer {
    private final RepeatingTask delegate;

    @Override
    public void start() {
        this.delegate.start();
    }

    @Override
    public void stop() {
        this.delegate.stop();
    }
}
