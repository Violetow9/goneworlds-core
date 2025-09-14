package com.goneworlds.core.bukkit.group.kick;

import com.goneworlds.core.bukkit.group.GroupCommandExecutor;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupKickModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), GroupKickObserver.class)
                .addBinding()
                .to(AstraeusGroupKickObserver.class)
                .in(Singleton.class);

        bind(GroupKickService.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, GroupCommandExecutor.class)
                .addBinding("kick")
                .to(GroupKickCommandExecutor.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding("group_member_kick")
                .to(GroupKickRabbitConsumer.class)
                .in(Singleton.class);
    }
}
