package com.goneworlds.core.bukkit.friend.request.accept;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.Inject;
import com.google.protobuf.InvalidProtocolBufferException;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 17/09/2025
 */

public class FriendRequestAcceptedEventRabbitConsumer implements RabbitMessageConsumer {
    private final PluginManager pluginManager;
    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;

    @Inject
    public FriendRequestAcceptedEventRabbitConsumer(
            PluginManager pluginManager,
            TaskService taskService,
            PlayerAdapter playerAdapter
    ) {
        this.pluginManager = pluginManager;
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) throws IllegalArgumentException {
        com.goneworlds.proto.core.FriendRequestAcceptedEvent event;
        try {
            event = com.goneworlds.proto.core.FriendRequestAcceptedEvent.parseFrom(message.body());
        } catch (InvalidProtocolBufferException e) {
            throw new IllegalArgumentException(e);
        }

        UUID inviteeId = UUID.fromString(event.getInviterId());
        String inviterName = event.getInviteeName();

        this.taskService.newSyncTask(() -> {
            Player player = this.playerAdapter.fromUuid(inviteeId).orElseThrow();
            this.pluginManager.callEvent(new FriendRequestAcceptedEvent(
                    player,
                    inviterName
            ));
        }).execute();
    }
}
