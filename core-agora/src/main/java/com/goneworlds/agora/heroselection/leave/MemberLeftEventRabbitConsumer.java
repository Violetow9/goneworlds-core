package com.goneworlds.agora.heroselection.leave;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.player.PlayerProfile;
import com.goneworlds.core.bukkit.player.PlayerProfileMapper;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.heroselection.HeroSelectionMemberLeftEvent;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class MemberLeftEventRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final PluginManager pluginManager;
    private final PlayerProfileMapper playerProfileMapper;

    @Inject
    public MemberLeftEventRabbitConsumer(
            TaskService taskService,
            PlayerAdapter playerAdapter,
            PluginManager pluginManager,
            PlayerProfileMapper playerProfileMapper
    ) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.pluginManager = pluginManager;
        this.playerProfileMapper = playerProfileMapper;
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
        com.goneworlds.proto.player.PlayerProfile memberProfile = event.getMemberProfile();

        this.taskService.newSyncTask(() -> {
            Player targetPlayer = this.playerAdapter.fromUuid(playerId).orElseThrow();
            PlayerProfile leaverProfile = this.playerProfileMapper.fromProto(memberProfile);
            this.pluginManager.callEvent(new LeaveEvent(targetPlayer, leaverProfile));
        }).execute();
    }
}
