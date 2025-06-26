package com.goneworlds.core.agora.lobbyselector;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.astraeus.server.lobby.selector.LobbySelectorServiceGrpc;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import io.grpc.Channel;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 (Paquito) on 10/05/2024
 */

public class LobbySelectorModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(LobbySelectorRepository.class)
                .to(InMemoryLobbySelectorRepository.class)
                .in(Singleton.class);

        bind(LobbySelectorJoinStrategy.class)
                .to(AstraeusLobbySelectorJoinStrategy.class)
                .in(Singleton.class);

        bind(LobbySelectorService.class)
                .in(Singleton.class);

        bind(LobbySelectorMenuAdapter.class)
                .in(Singleton.class);

        bind(LobbySelectorHotbarButtonAdapter.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(LobbySelectorJoinListener.class)
                .in(Singleton.class);

        MapBinder<String, RabbitMessageConsumer> rabbitMessageConsumerMapBinder = MapBinder.newMapBinder(
                binder(),
                String.class,
                RabbitMessageConsumer.class
        );
        rabbitMessageConsumerMapBinder
                .addBinding("add_lobby_selector_entry")
                .to(AddLobbySelectorEntryRabbitConsumer.class)
                .in(Singleton.class);
        rabbitMessageConsumerMapBinder
                .addBinding("add_lobby_selector_entries")
                .to(AddLobbySelectorEntriesRabbitConsumer.class)
                .in(Singleton.class);
        rabbitMessageConsumerMapBinder
                .addBinding("remove_lobby_selector_entry")
                .to(RemoveLobbySelectorEntryRabbitConsumer.class)
                .in(Singleton.class);
        rabbitMessageConsumerMapBinder
                .addBinding("update_lobby_selector_player_count")
                .to(UpdateLobbySelectorPlayerCountRabbitConsumer.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public LobbySelectorServiceGrpc.LobbySelectorServiceBlockingStub provideLobbySelectorService(
            Channel channel
    ) {
        return LobbySelectorServiceGrpc.newBlockingStub(channel);
    }
}
