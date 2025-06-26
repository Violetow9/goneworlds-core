package com.goneworlds.core.bukkit.group.join;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupJoinModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GroupJoinService.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding("group_member_join_message")
                .to(GroupMemberJoinRabbitConsumer.class)
                .in(Singleton.class);
    }
}
