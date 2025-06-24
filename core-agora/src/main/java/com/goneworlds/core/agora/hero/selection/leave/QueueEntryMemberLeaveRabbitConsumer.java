package com.goneworlds.core.agora.hero.selection.leave;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.lobby.matchmaking.queue.heroselection.MemberLeaveMessage;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class QueueEntryMemberLeaveRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final HeroSelectionLeaveService heroSelectionLeaveService;

    @Inject
    public QueueEntryMemberLeaveRabbitConsumer(TaskService taskService,
                                               PlayerAdapter playerAdapter,
                                               HeroSelectionLeaveService heroSelectionLeaveService) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.heroSelectionLeaveService = heroSelectionLeaveService;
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
            this.heroSelectionLeaveService.groupMemberLeaveHeroSelection(player, memberLeaveMessage.getMemberName());
        }).execute();
    }
}
