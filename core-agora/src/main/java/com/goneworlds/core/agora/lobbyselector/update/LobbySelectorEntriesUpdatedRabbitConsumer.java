package com.goneworlds.core.agora.lobbyselector.update;

import com.goneworlds.core.agora.lobbyselector.LobbySelectorEntryMapper;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.lobby.LobbySelectorEntriesUpdatedEvent;
import com.google.inject.Inject;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class LobbySelectorEntriesUpdatedRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PluginManager pluginManager;
    private final LobbySelectorEntryMapper lobbySelectorEntryMapper;

    @Inject
    public LobbySelectorEntriesUpdatedRabbitConsumer(
            TaskService taskService,
            PluginManager pluginManager,
            LobbySelectorEntryMapper lobbySelectorEntryMapper
    ) {
        this.taskService = taskService;
        this.pluginManager = pluginManager;
        this.lobbySelectorEntryMapper = lobbySelectorEntryMapper;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) throws IllegalArgumentException {
        LobbySelectorEntriesUpdatedEvent event;
        try {
            event = LobbySelectorEntriesUpdatedEvent.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        this.taskService.newSyncTask(() -> this.pluginManager.callEvent(
                new LobbySelectorEntriesUpdateEvent(event.getEntriesList().stream()
                        .map(this.lobbySelectorEntryMapper::fromProto)
                        .toList()
                ))
        ).execute();
    }
}
