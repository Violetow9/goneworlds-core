package com.goneworlds.core.agora.queue.join;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 14/12/2024
 */

public interface QueueJoinStrategy {
    @NotNull CompletableFuture<QueueJoinResult> queueJoin(@NotNull UUID playerId);
}
