package com.goneworlds.core.agora.heroselection.select;

import com.goneworlds.core.agora.hero.Hero;
import com.goneworlds.core.agora.hero.HeroRepository;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.lobby.HeroSelectionMemberSelectedEvent;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class MemberSelectedEventRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PluginManager pluginManager;
    private final PlayerAdapter playerAdapter;
    private final HeroRepository heroRepository;
    private final SelectPriorityMapper selectPriorityMapper;

    @Inject
    public MemberSelectedEventRabbitConsumer(
            TaskService taskService,
            PluginManager pluginManager,
            PlayerAdapter playerAdapter,
            HeroRepository heroRepository,
            SelectPriorityMapper selectPriorityMapper
    ) {
        this.taskService = taskService;
        this.pluginManager = pluginManager;
        this.playerAdapter = playerAdapter;
        this.heroRepository = heroRepository;
        this.selectPriorityMapper = selectPriorityMapper;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        HeroSelectionMemberSelectedEvent event;
        try {
            event = HeroSelectionMemberSelectedEvent.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        UUID playerId = UUID.fromString(event.getPlayerId());
        UUID memberId = UUID.fromString(event.getMemberId());
        String heroId = event.getHeroId();
        SelectPriority priority = this.selectPriorityMapper
                .fromProto(event.getPriority())
                .orElseThrow();

        this.taskService.newSyncTask(() -> {
            Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
            Hero hero = this.heroRepository.getById(heroId).orElseThrow();
            this.pluginManager.callEvent(new MemberSelectEvent(
                    player,
                    memberId,
                    hero,
                    priority
            ));
        }).execute();
    }
}
