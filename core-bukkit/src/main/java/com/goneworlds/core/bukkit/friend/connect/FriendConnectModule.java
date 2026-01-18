package com.goneworlds.core.bukkit.friend.connect;

import com.goneworlds.core.common.CoreEnvironment;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.core.FriendConnectedEvent;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.google.inject.AbstractModule;
import com.google.inject.multibindings.MapBinder;
import lombok.RequiredArgsConstructor;

/**
 * Created by Violetow9 on 18/09/2025
 */

@RequiredArgsConstructor
public class FriendConnectModule extends AbstractModule {
    private final CoreEnvironment environment;

    @Override
    protected void configure() {
        bind(FriendConnectService.class);

        switch (this.environment) {
            case PROD -> {
                MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                        .addBinding(FriendConnectedEvent.getDescriptor().getOptions()
                                .getExtension(EventOptionsProto.routingKey))
                        .to(FriendConnectedEventRabbitConsumer.class);
            }
        }
    }
}
