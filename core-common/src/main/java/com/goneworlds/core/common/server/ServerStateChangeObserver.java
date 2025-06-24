package com.goneworlds.core.common.server;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Created by Violetow9 on 11/06/2024
 */

public interface ServerStateChangeObserver {
    void onStateChange(@Nullable ServerState oldState, @NotNull ServerState newState);
}
