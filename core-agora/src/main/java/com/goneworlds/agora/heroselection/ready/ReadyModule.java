package com.goneworlds.agora.heroselection.ready;

import com.goneworlds.agora.heroselection.HeroSelectionBinding;
import com.goneworlds.core.bukkit.menu.MenuButton;
import com.goneworlds.core.bukkit.menu.MenuOpenHandler;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.goneworlds.proto.heroselection.HeroSelectionReadiedEvent;
import com.goneworlds.proto.heroselection.HeroSelectionUnreadiedEvent;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 10/10/25
 */

public class ReadyModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(ReadyEventListener.class);

        Multibinder.newSetBinder(binder(), MenuOpenHandler.class, HeroSelectionBinding.class)
                .addBinding()
                .to(ReadyMenuAdapter.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding(HeroSelectionReadiedEvent.getDescriptor().getOptions()
                        .getExtension(EventOptionsProto.routingKey))
                .to(ReadyRabbitConsumer.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding(HeroSelectionUnreadiedEvent.getDescriptor().getOptions()
                        .getExtension(EventOptionsProto.routingKey))
                .to(UnreadyRabbitConsumer.class);

        bind(ReadyService.class);
        bind(ReadyMenuButtonAdapter.class);
    }

    @Provides
    @Singleton
    @ReadyBinding
    public MenuButton provideWaitingButton(ReadyMenuButtonAdapter button) {
        return MenuButton.ofAdapter(button);
    }
}
