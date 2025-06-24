package com.goneworlds.core.agora.queue.join;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 1/7/25
 */

public class FakeQueueJoinStrategy implements QueueJoinStrategy {
    @Override
    public @NotNull CompletableFuture<QueueJoinResult> queueJoin(@NotNull UUID playerId) {
        return CompletableFuture.completedFuture(QueueJoinResult.SUCCESS);
    }
}
