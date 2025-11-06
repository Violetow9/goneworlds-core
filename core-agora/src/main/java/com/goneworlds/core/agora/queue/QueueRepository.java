package com.goneworlds.core.agora.queue;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 5/27/25
 */

public interface QueueRepository {
    boolean isInQueue(@NotNull UUID playerId);

    void add(@NotNull UUID playerId);

    void remove(@NotNull UUID playerId);
}
