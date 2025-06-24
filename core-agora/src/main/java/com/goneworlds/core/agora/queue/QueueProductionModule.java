package com.goneworlds.core.agora.queue;

import com.goneworlds.core.agora.queue.join.QueueJoinProductionModule;
import com.goneworlds.core.agora.queue.leave.QueueLeaveProductionModule;
import com.goneworlds.proto.astraeus.matchmaking.lobby.queue.QueueServiceGrpc;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import io.grpc.Channel;

/**
 * Created by Violetow9 on 12/24/24
 */

public class QueueProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new QueueJoinProductionModule());
        install(new QueueLeaveProductionModule());
    }

    @Provides
    @Singleton
    public QueueServiceGrpc.QueueServiceBlockingStub provideQueueServiceBlockingStub(Channel channel) {
        return QueueServiceGrpc.newBlockingStub(channel);
    }
}
