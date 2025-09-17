package com.goneworlds.core.bukkit.friend.decline;

import com.goneworlds.core.bukkit.friend.FriendCommandExecutor;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 1/14/25
 */

public class FriendDeclineModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(FriendDeclineStrategy.class)
                .to(AstraeusFriendDeclineStrategy.class)
                .in(Singleton.class);

        bind(FriendDeclineService.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, FriendCommandExecutor.class)
                .addBinding("decline")
                .to(FriendDeclineCommandExecutor.class)
                .in(Singleton.class);

        MapBinder<String, RabbitMessageConsumer> rabbitMessageConsumerMapBinder = MapBinder.newMapBinder(
                binder(),
                String.class,
                RabbitMessageConsumer.class
        );
        rabbitMessageConsumerMapBinder
                .addBinding("friend_request_declined")
                .to(FriendDeclineRequestRabbitConsumer.class)
                .in(Singleton.class);
    }
}
