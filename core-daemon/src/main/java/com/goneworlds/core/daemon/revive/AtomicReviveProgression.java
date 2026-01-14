package com.goneworlds.core.daemon.revive;

import org.jetbrains.annotations.NotNull;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Created by Violetow9 on 2/6/25
 */

public class AtomicReviveProgression implements ReviveProgression {
    private final AtomicInteger value = new AtomicInteger(0);
    private final AtomicReference<ReviveProgressionStatus> status = new AtomicReference<>(ReviveProgressionStatus.IDLE);

    @Override
    public void status(@NotNull ReviveProgressionStatus status) {
        this.status.set(status);
    }

    @Override
    public @NotNull ReviveProgressionStatus status() {
        return this.status.get();
    }

    @Override
    public int get() {
        return this.value.get();
    }

    @Override
    public void decrement() {
        this.value.updateAndGet(current -> Math.max(0, current - 1));
    }

    @Override
    public void increment() {
        this.value.incrementAndGet();
    }

    @Override
    public int decrementAndGet() {
        return this.value.updateAndGet(current -> Math.max(0, current - 1));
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
