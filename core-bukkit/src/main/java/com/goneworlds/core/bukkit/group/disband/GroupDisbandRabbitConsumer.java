package com.goneworlds.core.bukkit.group.disband;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.core.GroupDisbandedEvent;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 14/09/2025
 */

public class GroupDisbandRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PluginManager pluginManager;
    private final PlayerAdapter playerAdapter;

    @Inject
    public GroupDisbandRabbitConsumer(
            TaskService taskService,
            PluginManager pluginManager,
            PlayerAdapter playerAdapter
    ) {
        this.taskService = taskService;
        this.pluginManager = pluginManager;
        this.playerAdapter = playerAdapter;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        GroupDisbandedEvent event;
        try {
            event = GroupDisbandedEvent.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        UUID playerId = UUID.fromString(event.getPlayerId());

        this.taskService.newSyncTask(() -> {
            Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
            this.pluginManager.callEvent(new com.goneworlds.core.bukkit.group.disband.GroupDisbandedEvent(player));
        }).execute();
    }
}
