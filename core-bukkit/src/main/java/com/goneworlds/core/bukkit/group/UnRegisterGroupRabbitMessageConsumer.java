package com.goneworlds.core.bukkit.group;

import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.bukkit.group.UnregisterGroupMessage;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 12/09/2025
 */

public class UnRegisterGroupRabbitMessageConsumer implements RabbitMessageConsumer {
    private final GroupRepository groupRepository;

    @Inject
    public UnRegisterGroupRabbitMessageConsumer(GroupRepository groupRepository) {
        this.groupRepository = groupRepository;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        UnregisterGroupMessage unregisterGroupMessage;
        try {
            unregisterGroupMessage = UnregisterGroupMessage.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }
        UUID playerId = UUID.fromString(unregisterGroupMessage.getPlayerId());
        this.groupRepository.delete(playerId);
    }
}
