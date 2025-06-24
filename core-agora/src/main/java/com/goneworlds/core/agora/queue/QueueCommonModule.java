package com.goneworlds.core.agora.queue;

import com.goneworlds.core.agora.queue.join.QueueJoinCommonModule;
import com.goneworlds.core.agora.queue.leave.QueueLeaveCommonModule;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 12/24/24
 */

public class QueueCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(QueueMessageSender.class)
                .in(Singleton.class);

        bind(QueueRepository.class)
                .to(InMemoryQueueRepository.class)
                .in(Singleton.class);
        
        install(new QueueJoinCommonModule());
        install(new QueueLeaveCommonModule());
    }
}
