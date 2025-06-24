package com.goneworlds.core.agora.lobbyselector;

import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.lobby.selector.AddEntriesMessage;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 09/01/2025
 */

public class AddLobbySelectorEntryRabbitConsumer implements RabbitMessageConsumer {
    private final LobbySelectorRepository lobbySelectorRepository;
    private final LobbySelectorEntryMapper lobbySelectorEntryMapper;

    @Inject
    public AddLobbySelectorEntryRabbitConsumer(LobbySelectorRepository lobbySelectorRepository,
                                               LobbySelectorEntryMapper lobbySelectorEntryMapper) {
        this.lobbySelectorRepository = lobbySelectorRepository;
        this.lobbySelectorEntryMapper = lobbySelectorEntryMapper;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        AddEntriesMessage.Entry entry;
        try {
            entry = AddEntriesMessage.Entry.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        LobbySelectorEntry lobbySelectorEntry = this.lobbySelectorEntryMapper.fromProto(entry);
        this.lobbySelectorRepository.save(lobbySelectorEntry);
    }
}
