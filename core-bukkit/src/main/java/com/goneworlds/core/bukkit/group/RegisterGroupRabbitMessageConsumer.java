package com.goneworlds.core.bukkit.group;

import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 12/09/2025
 */

public class RegisterGroupRabbitMessageConsumer implements RabbitMessageConsumer {
    private final GroupRepository groupRepository;

    @Inject
    public RegisterGroupRabbitMessageConsumer(GroupRepository groupRepository) {
        this.groupRepository = groupRepository;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        
    }
}
