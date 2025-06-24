package com.goneworlds.core.agora.queue.leave;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;

import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 12/24/24
 */

public class QueueLeaveDevelopmentModule extends AbstractModule {

    @Provides
    @Singleton
    public QueueLeaveStrategy provideQueueLeaveStrategy() {
        return playerId -> CompletableFuture.completedFuture(null);
    }
}
