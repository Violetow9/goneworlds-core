package com.goneworlds.core.bukkit.group.chat;

import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupChatProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GroupChatStrategy.class).to(AstraeusGroupChatStrategy.class).in(Singleton.class);

        MapBinder<String, RabbitMessageConsumer> rabbitMessageConsumerMapBinder = MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class);
        rabbitMessageConsumerMapBinder.addBinding("group_member_send_chat_message").to(GroupMemberSendChatRabbitConsumer.class).in(Singleton.class);
    }
}
