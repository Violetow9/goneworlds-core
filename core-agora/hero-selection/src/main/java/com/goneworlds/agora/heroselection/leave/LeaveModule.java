package com.goneworlds.agora.heroselection.leave;

import com.goneworlds.agora.heroselection.HeroSelectionBinding;
import com.goneworlds.core.bukkit.api.menu.MenuButton;
import com.goneworlds.core.bukkit.api.menu.MenuCloseHandler;
import com.goneworlds.core.bukkit.api.menu.MenuOpenHandler;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.goneworlds.proto.lobby.HeroSelectionMemberLeftEvent;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class LeaveModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(LeaveService.class)
                .in(Singleton.class);

        bind(LeaveButtonAdapter.class)
                .in(Singleton.class);

        bind(LeaveMenuOpenHandler.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(LeaveEventListener.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), MenuOpenHandler.class, HeroSelectionBinding.class)
                .addBinding()
                .to(LeaveMenuOpenHandler.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), MenuCloseHandler.class, HeroSelectionBinding.class)
                .addBinding()
                .to(LeaveMenuCloseHandler.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding(HeroSelectionMemberLeftEvent.getDescriptor().getOptions()
                        .getExtension(EventOptionsProto.routingKey))
                .to(MemberLeftEventRabbitConsumer.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    @LeaveBinding
    public MenuButton provideLeaveButton(LeaveButtonAdapter button) {
        return MenuButton.of(button, button);
    }
}
