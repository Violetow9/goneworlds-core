package com.goneworlds.core.bukkit.group.kick;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupKickProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GroupKickResultMapper.class).in(Singleton.class);
        bind(GroupKickStrategy.class).to(AstraeusGroupKickStrategy.class).in(Singleton.class);

        MapBinder<String, RabbitMessageConsumer> rabbitMessageConsumerMapBinder = MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class);
        rabbitMessageConsumerMapBinder.addBinding("group_member_kick_message").to(GroupKickRabbitConsumer.class).in(Singleton.class);
    }
}
