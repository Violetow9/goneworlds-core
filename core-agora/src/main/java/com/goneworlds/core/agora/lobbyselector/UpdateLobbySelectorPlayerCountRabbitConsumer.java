package com.goneworlds.core.agora.lobbyselector;

import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.lobby.selector.UpdateEntriesPlayerCountMessage;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 10/01/2025
 */

public class UpdateLobbySelectorPlayerCountRabbitConsumer implements RabbitMessageConsumer {
    private static final Logger LOGGER = LoggerFactory.getLogger(UpdateLobbySelectorPlayerCountRabbitConsumer.class);
    private final LobbySelectorRepository lobbySelectorRepository;

    @Inject
    public UpdateLobbySelectorPlayerCountRabbitConsumer(LobbySelectorRepository lobbySelectorRepository) {
        this.lobbySelectorRepository = lobbySelectorRepository;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        UpdateEntriesPlayerCountMessage updateEntriesPlayerCountMessage;
        try {
            updateEntriesPlayerCountMessage = UpdateEntriesPlayerCountMessage.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        for (UpdateEntriesPlayerCountMessage.Entry entry : updateEntriesPlayerCountMessage.getEntriesList()) {
            String id = entry.getId();
            LobbySelectorEntry lobbySelectorEntry = this.lobbySelectorRepository.findById(id).orElse(null);
            if (lobbySelectorEntry == null) {
                LOGGER.warn("Received player count update for unknown lobby selector entry: {}", id);
                continue;
            }
            lobbySelectorEntry.setPlayerCount(entry.getPlayerCount());
        }
    }
}
