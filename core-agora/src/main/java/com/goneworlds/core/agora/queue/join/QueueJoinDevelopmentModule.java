package com.goneworlds.core.agora.queue.join;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 12/24/24
 */

public class QueueJoinDevelopmentModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(QueueJoinStrategy.class)
                .to(FakeQueueJoinStrategy.class)
                .in(Singleton.class);
    }
}
