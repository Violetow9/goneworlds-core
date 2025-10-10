package com.goneworlds.agora.common.global;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.lobby.GlobalPlayerCountUpdatedEvent;
import com.google.inject.Inject;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 11/01/2025
 */

public class GlobalPlayerCountUpdatedEventRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PluginManager pluginManager;

    @Inject
    public GlobalPlayerCountUpdatedEventRabbitConsumer(
            TaskService taskService,
            PluginManager pluginManager
    ) {
        this.taskService = taskService;
        this.pluginManager = pluginManager;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        GlobalPlayerCountUpdatedEvent event;
        try {
            event = GlobalPlayerCountUpdatedEvent.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        this.taskService.newSyncTask(() -> this.pluginManager.callEvent(
                new GlobalPlayerCountUpdateEvent(event.getCount()))
        ).execute();
    }
}
