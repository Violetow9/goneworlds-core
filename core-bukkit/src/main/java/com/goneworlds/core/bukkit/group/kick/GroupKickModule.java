package com.goneworlds.core.bukkit.group.kick;

import com.goneworlds.core.bukkit.group.GroupCommandExecutor;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupKickModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GroupKickService.class)
                .in(Singleton.class);

        bind(GroupKickResultMapper.class)
                .in(Singleton.class);

        bind(GroupKickStrategy.class)
                .to(AstraeusGroupKickStrategy.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, GroupCommandExecutor.class)
                .addBinding("kick")
                .to(GroupKickCommandExecutor.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding("group_member_kick_message")
                .to(GroupKickRabbitConsumer.class)
                .in(Singleton.class);
    }
}
