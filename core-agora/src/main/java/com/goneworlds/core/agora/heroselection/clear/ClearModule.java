package com.goneworlds.core.agora.heroselection.clear;

import com.goneworlds.core.agora.heroselection.HeroSelectionBinding;
import com.goneworlds.core.bukkit.menu.MenuButton;
import com.goneworlds.core.bukkit.menu.MenuOpenHandler;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.goneworlds.proto.lobby.HeroSelectionMemberClearedEvent;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 9/26/25
 */

public class ClearModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(ClearService.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), MenuOpenHandler.class, HeroSelectionBinding.class)
                .addBinding()
                .to(ClearMenuAdapter.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(MemberClearEventListener.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding(HeroSelectionMemberClearedEvent.getDescriptor().getOptions()
                        .getExtension(EventOptionsProto.routingKey))
                .to(MemberClearedEventRabbitConsumer.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    @ClearBinding
    public MenuButton provideClearButton(ClearMenuButtonAdapter button) {
        return MenuButton.ofAdapter(button);
    }
}
