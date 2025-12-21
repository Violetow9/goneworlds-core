package com.goneworlds.agora.chat;

import com.goneworlds.core.bukkit.chat.ChatObserver;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.chat.ChattedEvent;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.google.inject.AbstractModule;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 11/4/25
 */

public class AgoraChatModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), ChatObserver.class)
                .addBinding()
                .to(AgoraChatObserver.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(AgoraChatEventListener.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding(ChattedEvent.getDescriptor().getOptions()
                        .getExtension(EventOptionsProto.routingKey))
                .to(ChattedEventRabbitConsumer.class);
    }
}
