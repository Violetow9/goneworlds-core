package com.goneworlds.core.agora.chat;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 11/01/2025
 */

public class ChatModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(ChatFormatter.class)
                .in(Singleton.class);

        bind(ChatStrategy.class)
                .to(AstraeusChatStrategy.class)
                .in(Singleton.class);

        bind(ChatService.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(ChatEventListener.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding("lobby_chat_message")
                .to(ChatRabbitConsumer.class)
                .in(Singleton.class);
    }
}
