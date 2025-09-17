package com.goneworlds.core.bukkit.friend.request.receive;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.core.FriendRequestReceivedEvent;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class FriendRequestReceiveRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PluginManager pluginManager;
    private final PlayerAdapter playerAdapter;

    @Inject
    public FriendRequestReceiveRabbitConsumer(
            TaskService taskService,
            PluginManager pluginManager,
            PlayerAdapter playerAdapter
    ) {
        this.taskService = taskService;
        this.pluginManager = pluginManager;
        this.playerAdapter = playerAdapter;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) throws IllegalArgumentException {
        FriendRequestReceivedEvent event;
        try {
            event = FriendRequestReceivedEvent.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        UUID inviteeId = UUID.fromString(event.getInviteeId());
        String inviterName = event.getInviterName();

        this.taskService.newSyncTask(() -> {
            Player invitee = this.playerAdapter.fromUuid(inviteeId).orElseThrow();

            this.pluginManager.callEvent(new FriendRequestReceiveEvent(
                    invitee,
                    inviterName
            ));
        }).execute();
    }
}
