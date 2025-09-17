package com.goneworlds.core.bukkit.friend.accept;

import com.goneworlds.core.bukkit.friend.FriendCommandExecutor;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 1/14/25
 */

public class FriendAcceptModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(FriendAcceptStrategy.class)
                .to(AstraeusFriendAcceptStrategy.class)
                .in(Singleton.class);

        bind(FriendAcceptService.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, FriendCommandExecutor.class)
                .addBinding("accept")
                .to(FriendAcceptCommandExecutor.class)
                .in(Singleton.class);

        MapBinder<String, RabbitMessageConsumer> rabbitMessageConsumerMapBinder = MapBinder.newMapBinder(
                binder(),
                String.class,
                RabbitMessageConsumer.class
        );
        rabbitMessageConsumerMapBinder
                .addBinding("friend_request_accepted")
                .to(FriendAcceptRequestRabbitConsumer.class)
                .in(Singleton.class);
    }
}
