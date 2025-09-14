package com.goneworlds.core.bukkit.group.chat;

import com.goneworlds.core.bukkit.group.GroupCommandExecutor;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupChatModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), GroupChatObserver.class)
                .addBinding()
                .to(AstraeusGroupChatObserver.class)
                .in(Singleton.class);

        bind(GroupChatService.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, GroupCommandExecutor.class)
                .addBinding("chat")
                .to(GroupChatCommandExecutor.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding("group_member_receive_chat")
                .to(ReceiveChatRabbitConsumer.class)
                .in(Singleton.class);
    }
}
