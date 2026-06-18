package com.goneworlds.core.bukkit.friend.disconnect;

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
public class FriendDisconnectedEventRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final FriendDisconnectService friendDisconnectService;

    @Inject
    public FriendDisconnectedEventRabbitConsumer(
            TaskService taskService,
            PlayerAdapter playerAdapter,
            FriendDisconnectService friendDisconnectService
    ) {
        this.taskService = taskService;
        this.friendDisconnectService = friendDisconnectService;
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
            this.friendDisconnectService.friendDisconnect(player, friendName);
        }).execute();
    }
}
