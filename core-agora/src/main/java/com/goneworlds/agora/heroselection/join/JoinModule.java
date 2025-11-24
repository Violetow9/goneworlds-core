package com.goneworlds.agora.heroselection.join;

import com.goneworlds.agora.player.LobbyPlayerBinding;
import com.goneworlds.core.bukkit.hotbar.button.HotbarButtonAdapter;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.goneworlds.proto.heroselection.HeroSelectionLeaderJoinedEvent;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class JoinModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(JoinService.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding(HeroSelectionLeaderJoinedEvent.getDescriptor().getOptions()
                        .getExtension(EventOptionsProto.routingKey))
                .to(LeaderJoinedEventRabbitConsumer.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(JoinEventListener.class)
                .in(Singleton.class);

        bind(JoinHotbarButtonAdapter.class)
                .in(Singleton.class);

        MapBinder<Integer, HotbarButtonAdapter> hotbarBinder = MapBinder.newMapBinder(
                binder(),
                Integer.class,
                HotbarButtonAdapter.class,
                LobbyPlayerBinding.class
        );
        hotbarBinder.addBinding(0)
                .to(JoinHotbarButtonAdapter.class)
                .in(Singleton.class);
    }
}
