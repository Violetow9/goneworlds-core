package com.goneworlds.core.agora.lobbyselector;

import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.lobby.selector.RemoveEntryMessage;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 09/01/2025
 */

public class RemoveLobbySelectorEntryRabbitConsumer implements RabbitMessageConsumer {
    private final LobbySelectorRepository lobbySelectorRepository;

    @Inject
    public RemoveLobbySelectorEntryRabbitConsumer(LobbySelectorRepository lobbySelectorRepository) {
        this.lobbySelectorRepository = lobbySelectorRepository;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        RemoveEntryMessage removeEntryMessage;
        try {
            removeEntryMessage = RemoveEntryMessage.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }
        this.lobbySelectorRepository.deleteById(removeEntryMessage.getId());
    }
}
