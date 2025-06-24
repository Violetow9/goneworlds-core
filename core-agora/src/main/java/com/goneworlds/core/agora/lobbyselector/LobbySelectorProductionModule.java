package com.goneworlds.core.agora.lobbyselector;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.astraeus.server.lobby.selector.LobbySelectorServiceGrpc;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import io.grpc.Channel;

/**
 * Created by Violetow9 on 10/01/2025
 */

public class LobbySelectorProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(LobbySelectorJoinStrategy.class).to(AstraeusLobbySelectorJoinStrategy.class).in(Singleton.class);

        MapBinder<String, RabbitMessageConsumer> rabbitMessageConsumerMapBinder = MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class);
        rabbitMessageConsumerMapBinder.addBinding("add_lobby_selector_entry").to(AddLobbySelectorEntryRabbitConsumer.class).in(Singleton.class);
        rabbitMessageConsumerMapBinder.addBinding("add_lobby_selector_entries").to(AddLobbySelectorEntriesRabbitConsumer.class).in(Singleton.class);
        rabbitMessageConsumerMapBinder.addBinding("remove_lobby_selector_entry").to(RemoveLobbySelectorEntryRabbitConsumer.class).in(Singleton.class);
        rabbitMessageConsumerMapBinder.addBinding("update_lobby_selector_player_count").to(UpdateLobbySelectorPlayerCountRabbitConsumer.class).in(Singleton.class);
    }

    @Provides
    @Singleton
    public LobbySelectorServiceGrpc.LobbySelectorServiceBlockingStub provideLobbySelectorServiceBlockingStub(Channel channel) {
        return LobbySelectorServiceGrpc.newBlockingStub(channel);
    }
}
