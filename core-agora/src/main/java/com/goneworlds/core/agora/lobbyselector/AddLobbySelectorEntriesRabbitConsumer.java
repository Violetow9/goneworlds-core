package com.goneworlds.core.agora.lobbyselector;

import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.lobby.selector.AddEntriesMessage;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 09/01/2025
 */

public class AddLobbySelectorEntriesRabbitConsumer implements RabbitMessageConsumer {
    private final LobbySelectorRepository lobbySelectorRepository;
    private final LobbySelectorEntryMapper lobbySelectorEntryMapper;

    @Inject
    public AddLobbySelectorEntriesRabbitConsumer(LobbySelectorRepository lobbySelectorRepository,
                                                 LobbySelectorEntryMapper lobbySelectorEntryMapper) {
        this.lobbySelectorRepository = lobbySelectorRepository;
        this.lobbySelectorEntryMapper = lobbySelectorEntryMapper;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        AddEntriesMessage addEntriesMessage;
        try {
            addEntriesMessage = AddEntriesMessage.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        for (AddEntriesMessage.Entry protoEntry : addEntriesMessage.getEntriesList()) {
            LobbySelectorEntry lobbySelectorEntry = this.lobbySelectorEntryMapper.fromProto(protoEntry);
            this.lobbySelectorRepository.save(lobbySelectorEntry);
        }
    }
}
