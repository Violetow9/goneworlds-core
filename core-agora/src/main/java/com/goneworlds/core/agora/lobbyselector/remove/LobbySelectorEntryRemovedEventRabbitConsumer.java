package com.goneworlds.core.agora.lobbyselector.remove;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.lobby.LobbySelectorEntryRemovedEvent;
import com.google.inject.Inject;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class LobbySelectorEntryRemovedEventRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PluginManager pluginManager;

    @Inject
    public LobbySelectorEntryRemovedEventRabbitConsumer(
            TaskService taskService,
            PluginManager pluginManager
    ) {
        this.taskService = taskService;
        this.pluginManager = pluginManager;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) throws IllegalArgumentException {
        LobbySelectorEntryRemovedEvent event;
        try {
            event = LobbySelectorEntryRemovedEvent.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }
        this.taskService.newSyncTask(() -> this.pluginManager.callEvent(
                new LobbySelectorEntryRemoveEvent(
                        event.getId()
                ))
        ).execute();
    }
}
