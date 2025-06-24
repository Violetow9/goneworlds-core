package com.goneworlds.core.hermes.server.send;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 05/01/2025
 */

public class ServerSendPlayerProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        MapBinder<String, RabbitMessageConsumer> consumerBinder = MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class);
        consumerBinder.addBinding("server_send_players").to(ServerSendPlayerRabbitConsumer.class).in(Singleton.class);
        consumerBinder.addBinding("broadcast_server_send_players").to(BroadcastServerSendPlayerRabbitConsumer.class).in(Singleton.class);
    }
}
