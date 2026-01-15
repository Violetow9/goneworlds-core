package com.goneworlds.core.bukkit.friend.disconnect;

import com.goneworlds.core.common.CoreEnvironment;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.core.FriendDisconnectedEvent;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.google.inject.AbstractModule;
import com.google.inject.multibindings.MapBinder;
import lombok.RequiredArgsConstructor;

/**
 * Created by Violetow9 on 18/09/2025
 */

@RequiredArgsConstructor
public class FriendDisconnectModule extends AbstractModule {
    private final CoreEnvironment environment;

    @Override
    protected void configure() {
        bind(FriendDisconnectService.class);

        if (this.environment.isProd()) {
            MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                    .addBinding(FriendDisconnectedEvent.getDescriptor().getOptions()
                            .getExtension(EventOptionsProto.routingKey))
                    .to(FriendDisconnectedEventRabbitConsumer.class);
        }
    }
}
