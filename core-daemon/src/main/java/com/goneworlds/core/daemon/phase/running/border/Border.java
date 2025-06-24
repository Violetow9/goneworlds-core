package com.goneworlds.core.daemon.phase.running.border;

import org.jetbrains.annotations.NotNull;

import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 5/27/25
 */

public interface Border {
    void size(double size);

    void size(double size, int time, @NotNull TimeUnit unit);

    double size();
}
