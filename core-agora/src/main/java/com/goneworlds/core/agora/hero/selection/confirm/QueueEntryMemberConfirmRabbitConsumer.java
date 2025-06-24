package com.goneworlds.core.agora.hero.selection.confirm;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.lobby.matchmaking.queue.heroselection.MemberConfirmMessage;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class QueueEntryMemberConfirmRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final HeroSelectionConfirmService heroSelectionConfirmService;

    @Inject
    public QueueEntryMemberConfirmRabbitConsumer(TaskService taskService,
                                                 PlayerAdapter playerAdapter,
                                                 HeroSelectionConfirmService heroSelectionConfirmService) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.heroSelectionConfirmService = heroSelectionConfirmService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        MemberConfirmMessage memberConfirmMessage;
        try {
            memberConfirmMessage = MemberConfirmMessage.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        this.taskService.newSyncTask(() -> {
            UUID playerId = UUID.fromString(memberConfirmMessage.getPlayerId());
            Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
            UUID memberId = UUID.fromString(memberConfirmMessage.getMemberId());
            this.heroSelectionConfirmService.groupMemberConfirmHeroSelection(player, memberId);
        }).execute();
    }
}
