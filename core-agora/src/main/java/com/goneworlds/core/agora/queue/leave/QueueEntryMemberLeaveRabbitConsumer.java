package com.goneworlds.core.agora.queue.leave;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.lobby.matchmaking.queue.MemberLeaveMessage;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 09/01/2025
 */

public class QueueEntryMemberLeaveRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final QueueLeaveService queueLeaveService;

    @Inject
    public QueueEntryMemberLeaveRabbitConsumer(
            TaskService taskService,
            PlayerAdapter playerAdapter,
            QueueLeaveService queueLeaveService
    ) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.queueLeaveService = queueLeaveService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        MemberLeaveMessage memberLeaveMessage;
        try {
            memberLeaveMessage = MemberLeaveMessage.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        this.taskService.newSyncTask(() -> {
            UUID playerId = UUID.fromString(memberLeaveMessage.getPlayerId());
            Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
            this.queueLeaveService.queueEntryMemberLeaveQueue(
                    player, memberLeaveMessage.getMemberName()
            );
        }).execute();
    }
}
