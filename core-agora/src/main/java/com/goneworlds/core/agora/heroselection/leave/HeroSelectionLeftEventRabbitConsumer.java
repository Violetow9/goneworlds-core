package com.goneworlds.core.agora.heroselection.leave;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.lobby.matchmaking.queue.heroselection.MemberLeaveMessage;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class HeroSelectionLeftEventRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final PluginManager pluginManager;

    @Inject
    public HeroSelectionLeftEventRabbitConsumer(
            TaskService taskService,
            PlayerAdapter playerAdapter,
            PluginManager pluginManager
    ) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.pluginManager = pluginManager;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        MemberLeaveMessage memberLeaveMessage;
        try {
            memberLeaveMessage = MemberLeaveMessage.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        UUID playerId = UUID.fromString(memberLeaveMessage.getPlayerId());
        String memberName = memberLeaveMessage.getMemberName();

        this.taskService.newSyncTask(() -> {
            Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
            this.pluginManager.callEvent(new HeroSelectionLeaveEvent(
                    player,
                    memberName
            ));
        }).execute();
    }
}
