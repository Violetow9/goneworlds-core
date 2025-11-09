package com.goneworlds.core.agora.heroselection.leave;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.player.PlayerProfile;
import com.goneworlds.core.bukkit.player.PlayerProfileName;
import com.goneworlds.core.bukkit.player.PlayerProfilePunishments;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.lobby.HeroSelectionMemberLeftEvent;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class MemberLeftEventRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final LeaveService leaveService;

    @Inject
    public MemberLeftEventRabbitConsumer(
            TaskService taskService,
            PlayerAdapter playerAdapter,
            LeaveService leaveService
    ) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.leaveService = leaveService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        HeroSelectionMemberLeftEvent event;
        try {
            event = HeroSelectionMemberLeftEvent.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        UUID playerId = UUID.fromString(event.getPlayerId());
        String memberName = event.getMemberName();

        this.taskService.newSyncTask(() -> {
            Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
            PlayerProfile member = new PlayerProfile(
                    UUID.randomUUID(),
                    new PlayerProfileName(memberName, memberName),
                    new PlayerProfilePunishments(List.of())
            );

            this.leaveService.memberLeaveHeroSelection(player, member);
        }).execute();
    }
}
