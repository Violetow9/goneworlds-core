package com.goneworlds.core.agora.queue.leave;

import com.goneworlds.core.agora.queue.QueueBinding;
import com.goneworlds.core.bukkit.hotbar.button.HotbarButtonAdapter;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.goneworlds.proto.lobby.QueueMemberLeftEvent;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 12/24/24
 */

public class LeaveModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(LeaveService.class)
                .in(Singleton.class);

        bind(LeaveHotbarButtonAdapter.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding(QueueMemberLeftEvent.getDescriptor().getOptions()
                        .getExtension(EventOptionsProto.routingKey))
                .to(MemberLeftRabbitConsumer.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(MemberLeaveListener.class)
                .in(Singleton.class);

        MapBinder<Integer, HotbarButtonAdapter> hotbarBinder = MapBinder.newMapBinder(
                binder(),
                Integer.class,
                HotbarButtonAdapter.class,
                QueueBinding.class
        );
        hotbarBinder.addBinding(8)
                .to(LeaveHotbarButtonAdapter.class)
                .in(Singleton.class);
    }
}
