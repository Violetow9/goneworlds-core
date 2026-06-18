package com.goneworlds.core.bukkit.friend.connect;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.core.FriendConnectedEvent;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 18/09/2025
 */

@Singleton
public class FriendConnectedEventRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final FriendConnectService friendConnectService;

    @Inject
    public FriendConnectedEventRabbitConsumer(
            TaskService taskService,
            PlayerAdapter playerAdapter,
            FriendConnectService friendConnectService
    ) {
        this.taskService = taskService;
        this.friendConnectService = friendConnectService;
        this.playerAdapter = playerAdapter;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) throws IllegalArgumentException {
        FriendConnectedEvent event;
        try {
            event = FriendConnectedEvent.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        UUID playerId = UUID.fromString(event.getPlayerId());
        String friendName = event.getFriendName();

        this.taskService.newSyncTask(() -> {
            Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
            this.friendConnectService.friendConnect(player, friendName);
        }).execute();
    }
}
