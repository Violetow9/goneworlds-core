package com.goneworlds.core.bukkit.group.chat;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.core.GroupMemberChattedEvent;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupMemberChattedEventRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PluginManager pluginManager;
    private final PlayerAdapter playerAdapter;

    @Inject
    public GroupMemberChattedEventRabbitConsumer(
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
        GroupMemberChattedEvent event;
        try {
            event = GroupMemberChattedEvent.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        UUID receiverId = UUID.fromString(event.getPlayerId());
        String senderName = event.getMemberName();
        String chatMessage = event.getMessage();

        this.taskService.newSyncTask(() -> {
            Player player = this.playerAdapter.fromUuid(receiverId).orElseThrow();
            this.pluginManager.callEvent(new com.goneworlds.core.bukkit.group.chat.GroupMemberChattedEvent(
                    player,
                    senderName,
                    chatMessage
            ));
        }).execute();
    }
}
