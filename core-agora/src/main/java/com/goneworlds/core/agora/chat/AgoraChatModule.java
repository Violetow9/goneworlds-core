package com.goneworlds.core.agora.chat;

import com.goneworlds.core.bukkit.chat.ChatFormatter;
import com.goneworlds.core.bukkit.chat.ChatObserver;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.chat.ChattedEvent;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;

/**
 * Created by Violetow9 on 11/4/25
 */

public class AgoraChatModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(ChatFormatter.class)
                .to(AgoraChatFormatter.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), ChatObserver.class)
                .addBinding()
                .to(AgoraChatObserver.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding(ChattedEvent
                        .getDescriptor()
                        .getOptions()
                        .getExtension(EventOptionsProto.routingKey))
                .to(ChattedEventRabbitConsumer.class)
                .in(Singleton.class);
    }
}
