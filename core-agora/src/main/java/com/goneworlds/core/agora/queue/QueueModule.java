package com.goneworlds.core.agora.queue;

import com.goneworlds.core.agora.queue.join.QueueJoinModule;
import com.goneworlds.core.agora.queue.leave.QueueLeaveModule;
import com.goneworlds.proto.astraeus.matchmaking.lobby.queue.QueueServiceGrpc;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import io.grpc.Channel;

/**
 * Created by Violetow9 on 12/24/24
 */

public class QueueModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(QueueMessageSender.class)
                .in(Singleton.class);

        bind(QueueRepository.class)
                .to(InMemoryQueueRepository.class)
                .in(Singleton.class);

        install(new QueueJoinModule());
        install(new QueueLeaveModule());
    }

    @Provides
    @Singleton
    public QueueServiceGrpc.QueueServiceBlockingStub provideQueueServiceBlockingStub(
            Channel channel
    ) {
        return QueueServiceGrpc.newBlockingStub(channel);
    }
}
