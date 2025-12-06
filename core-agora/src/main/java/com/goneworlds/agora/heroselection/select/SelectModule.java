package com.goneworlds.agora.heroselection.select;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.goneworlds.proto.heroselection.HeroSelectionMemberSelectedEvent;
import com.google.inject.AbstractModule;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class SelectModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(SelectPriorityMapper.class);
        bind(SelectService.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(SelectEventListener.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding(HeroSelectionMemberSelectedEvent.getDescriptor().getOptions()
                        .getExtension(EventOptionsProto.routingKey))
                .to(MemberSelectedEventRabbitConsumer.class);
    }
}
