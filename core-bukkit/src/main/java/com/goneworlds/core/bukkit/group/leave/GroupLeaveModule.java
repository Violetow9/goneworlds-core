package com.goneworlds.core.bukkit.group.leave;

import com.goneworlds.core.bukkit.group.GroupCommandExecutor;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupLeaveModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), GroupLeaveObserver.class)
                .addBinding()
                .to(AstraeusGroupLeaveObserver.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(GroupLeaveListener.class)
                .in(Singleton.class);

        bind(GroupLeaveService.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, GroupCommandExecutor.class)
                .addBinding("leave")
                .to(GroupLeaveCommandExecutor.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding("group_member_leave_message")
                .to(GroupMemberLeaveRabbitConsumer.class)
                .in(Singleton.class);
    }
}
