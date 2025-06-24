package com.goneworlds.core.agora.queue;

import com.goneworlds.core.agora.queue.join.QueueJoinDevelopmentModule;
import com.goneworlds.core.agora.queue.leave.QueueLeaveDevelopmentModule;
import com.google.inject.AbstractModule;

/**
 * Created by Violetow9 on 12/24/24
 */

public class QueueDevelopmentModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new QueueJoinDevelopmentModule());
        install(new QueueLeaveDevelopmentModule());
    }
}
