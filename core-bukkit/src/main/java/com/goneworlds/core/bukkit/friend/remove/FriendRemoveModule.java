package com.goneworlds.core.bukkit.friend.remove;

import com.goneworlds.core.bukkit.friend.FriendCommandExecutor;
import com.goneworlds.core.common.CoreEnvironment;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.core.FriendRemovedEvent;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import lombok.RequiredArgsConstructor;

/**
 * Created by Violetow9 on 1/14/25
 */

@RequiredArgsConstructor
public class FriendRemoveModule extends AbstractModule {
    private final CoreEnvironment environment;

    @Override
    protected void configure() {
        bind(FriendRemoveService.class);

        MapBinder.newMapBinder(binder(), String.class, FriendCommandExecutor.class)
                .addBinding("remove")
                .to(FriendRemoveCommandExecutor.class)
                .in(Singleton.class);

        if (this.environment.isProd()) {
            bind(FriendRemoveStrategy.class).to(AstraeusFriendRemoveStrategy.class);
            MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                    .addBinding(FriendRemovedEvent.getDescriptor().getOptions()
                            .getExtension(EventOptionsProto.routingKey))
                    .to(FriendRemovedEventRabbitConsumer.class)
                    .in(Singleton.class);
        } else {

        }
    }
}
