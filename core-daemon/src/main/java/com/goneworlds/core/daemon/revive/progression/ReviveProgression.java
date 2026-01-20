package com.goneworlds.core.daemon.revive.progression;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 2/5/25
 */

public interface ReviveProgression {
    void status(@NotNull ReviveProgressionStatus status);

    @NotNull ReviveProgressionStatus status();

    int get();

    int decrementAndGet();

    int incrementAndGet();

    void reset();
}
