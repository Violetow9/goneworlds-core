package com.goneworlds.agora.common.rabbit;

import com.goneworlds.core.common.rabbitmq.RabbitChannelHandler;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitConsumerBinding;
import com.goneworlds.core.common.rabbitmq.publisher.RabbitPublisherBinding;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 (Paquito) on 12/05/2024
 */

public class LobbyRabbitModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(RabbitChannelHandler.class)
                .annotatedWith(RabbitConsumerBinding.class)
                .to(LobbyRabbitConsumerChannelHandler.class)
                .in(Singleton.class);

        bind(RabbitChannelHandler.class)
                .annotatedWith(RabbitPublisherBinding.class)
                .to(LobbyRabbitPublisherChannelHandler.class)
                .in(Singleton.class);
    }
}
