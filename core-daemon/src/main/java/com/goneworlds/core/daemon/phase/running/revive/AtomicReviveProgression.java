package com.goneworlds.core.daemon.phase.running.revive;

import org.jetbrains.annotations.NotNull;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Created by Violetow9 on 2/6/25
 */

public class AtomicReviveProgression implements ReviveProgression {
    private final AtomicInteger value = new AtomicInteger(0);
    private ReviveProgressionStatus status = ReviveProgressionStatus.IDLE;

    @Override
    public void status(@NotNull ReviveProgressionStatus status) {
        this.status = status;
    }

    @Override
    public @NotNull ReviveProgressionStatus status() {
        return this.status;
    }

    @Override
    public int get() {
        return this.value.get();
    }

    @Override
    public void decrement() {
        this.value.decrementAndGet();
    }

    @Override
    public void increment() {
        this.value.incrementAndGet();
    }

    @Override
    public int decrementAndGet() {
        return this.value.decrementAndGet();
    }

    @Override
    public int incrementAndGet() {
        return this.value.incrementAndGet();
    }

    @Override
    public void reset() {
        this.value.set(0);
    }
}
