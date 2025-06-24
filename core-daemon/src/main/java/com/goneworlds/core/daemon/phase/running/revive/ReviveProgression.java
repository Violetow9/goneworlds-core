package com.goneworlds.core.daemon.phase.running.revive;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 2/5/25
 */

public interface ReviveProgression {
    void status(@NotNull ReviveProgressionStatus status);

    @NotNull ReviveProgressionStatus status();

    int get();

    void decrement();

    void increment();

    int decrementAndGet();

    int incrementAndGet();

    void reset();
}
