package com.goneworlds.core.bukkit.friend.remove;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.core.FriendRemovedEvent;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class FriendRemovedEventRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final FriendRemoveService friendRemoveService;

    @Inject
    public FriendRemovedEventRabbitConsumer(
            TaskService taskService,
            PlayerAdapter playerAdapter,
            FriendRemoveService friendRemoveService
    ) {
        this.taskService = taskService;
        this.friendRemoveService = friendRemoveService;
        this.playerAdapter = playerAdapter;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) throws IllegalArgumentException {
        FriendRemovedEvent event;
        try {
            event = FriendRemovedEvent.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        UUID playerId = UUID.fromString(event.getPlayerId());
        String removerName = event.getRemoverName();

        this.taskService.newSyncTask(() -> {
            Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
            this.friendRemoveService.friendRemoved(player, removerName);
        }).execute();
    }
}
