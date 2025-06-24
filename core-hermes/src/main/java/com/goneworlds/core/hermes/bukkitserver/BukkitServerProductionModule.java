package com.goneworlds.core.hermes.bukkitserver;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.astraeus.server.proxy.bukkit.ProxyBukkitServiceGrpc;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import io.grpc.Channel;

/**
 * Created by Violetow9 on 12/24/24
 */

public class BukkitServerProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(BukkitServerRepository.class)
                .to(AstraeusBukkitServerRepository.class)
                .in(Singleton.class);

        MapBinder<String, RabbitMessageConsumer> rabbitMessageHandlerMapBinder = MapBinder.newMapBinder(
                binder(),
                String.class,
                RabbitMessageConsumer.class
        );
        rabbitMessageHandlerMapBinder
                .addBinding("register_bukkit_server")
                .to(BukkitServerRegisterRabbitMessageConsumer.class)
                .in(Singleton.class);
        rabbitMessageHandlerMapBinder
                .addBinding("unregister_bukkit_server")
                .to(BukkitServerUnregisterRabbitMessageConsumer.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public ProxyBukkitServiceGrpc.ProxyBukkitServiceBlockingStub provideProxyBukkitServiceBlockingStub(
            Channel channel
    ) {
        return ProxyBukkitServiceGrpc.newBlockingStub(channel);
    }
}
