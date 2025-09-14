package com.goneworlds.core.bukkit.group.disband;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 14/09/2025
 */

public class GroupDisbandModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GroupDisbandService.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding("group_disband")
                .to(GroupDisbandRabbitConsumer.class)
                .in(Singleton.class);
    }
}
