package com.goneworlds.core.bukkit.friend.add;

import com.goneworlds.core.bukkit.friend.FriendCommandExecutor;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 1/14/25
 */

public class FriendAddModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(FriendAddStrategy.class)
                .to(AstraeusFriendAddStrategy.class)
                .in(Singleton.class);

        bind(FriendAddService.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, FriendCommandExecutor.class)
                .addBinding("add")
                .to(FriendAddCommandExecutor.class)
                .in(Singleton.class);

        MapBinder<String, RabbitMessageConsumer> rabbitMessageConsumerMapBinder = MapBinder.newMapBinder(
                binder(),
                String.class,
                RabbitMessageConsumer.class
        );
        rabbitMessageConsumerMapBinder
                .addBinding("friend_request_received")
                .to(FriendAddRequestRabbitConsumer.class)
                .in(Singleton.class);
    }
}
