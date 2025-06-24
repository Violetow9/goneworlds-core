package com.goneworlds.core.bukkit.group.leave;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupLeaveProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GroupLeaveStrategy.class).to(AstraeusGroupLeaveStrategy.class).in(Singleton.class);

        MapBinder<String, RabbitMessageConsumer> rabbitMessageConsumerMapBinder = MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class);
        rabbitMessageConsumerMapBinder.addBinding("group_member_leave_message").to(GroupMemberLeaveRabbitConsumer.class).in(Singleton.class);
    }
}
