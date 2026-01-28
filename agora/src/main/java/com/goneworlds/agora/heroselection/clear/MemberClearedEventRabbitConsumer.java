package com.goneworlds.agora.heroselection.clear;

import com.goneworlds.agora.heroselection.HeroSelection;
import com.goneworlds.agora.heroselection.HeroSelectionMember;
import com.goneworlds.agora.heroselection.HeroSelectionRepository;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.heroselection.HeroSelectionMemberClearedEvent;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 9/26/25
 */

@Singleton
public class MemberClearedEventRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final PluginManager pluginManager;
    private final HeroSelectionRepository heroSelectionRepository;

    @Inject
    public MemberClearedEventRabbitConsumer(
            TaskService taskService,
            PlayerAdapter playerAdapter,
            PluginManager pluginManager,
            HeroSelectionRepository heroSelectionRepository
    ) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.pluginManager = pluginManager;
        this.heroSelectionRepository = heroSelectionRepository;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) throws IllegalArgumentException {
        HeroSelectionMemberClearedEvent event;
        try {
            event = HeroSelectionMemberClearedEvent.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        UUID playerId = UUID.fromString(event.getPlayerId());
        UUID memberId = UUID.fromString(event.getMemberId());

        this.taskService.newSyncTask(() -> {
            Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
            HeroSelection heroSelection = this.heroSelectionRepository.getByPlayerId(playerId).orElseThrow();
            HeroSelectionMember member = heroSelection.getMemberById(memberId).orElseThrow();
            this.pluginManager.callEvent(new ClearEvent(
                    player,
                    member
            ));
        }).execute();
    }
}
