package com.goneworlds.core.agora.chat;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 11/01/2025
 */

public class ChatProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(ChatStrategy.class).to(AstraeusChatStrategy.class).in(Singleton.class);

        MapBinder<String, RabbitMessageConsumer> mapBinder = MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class);
        mapBinder.addBinding("lobby_chat_message").to(ChatRabbitConsumer.class).in(Singleton.class);
    }
}
