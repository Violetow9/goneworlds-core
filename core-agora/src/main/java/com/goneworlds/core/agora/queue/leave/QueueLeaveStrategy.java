package com.goneworlds.core.agora.queue.leave;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 14/12/2024
 */

public interface QueueLeaveStrategy {
    @NotNull CompletableFuture<Void> queueLeave(@NotNull UUID playerId);
}
