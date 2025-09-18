package com.goneworlds.core.agora.lobbyselector.add;

import com.goneworlds.core.agora.lobbyselector.LobbySelectorEntry;
import com.goneworlds.core.agora.lobbyselector.LobbySelectorEntryMapper;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.lobby.LobbySelectorEntriesAddedEvent;
import com.google.inject.Inject;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class LobbySelectorEntriesAddedEventRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PluginManager pluginManager;
    private final LobbySelectorEntryMapper lobbySelectorEntryMapper;

    @Inject
    public LobbySelectorEntriesAddedEventRabbitConsumer(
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
        LobbySelectorEntriesAddedEvent event;
        try {
            event = LobbySelectorEntriesAddedEvent.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        List<LobbySelectorEntry> entries = event.getEntriesList().stream()
                .map(lobbySelectorEntryMapper::fromProto)
                .toList();

        this.taskService.newSyncTask(() -> this.pluginManager.callEvent(
                new LobbySelectorEntriesAddEvent(entries))
        ).execute();
    }
}
