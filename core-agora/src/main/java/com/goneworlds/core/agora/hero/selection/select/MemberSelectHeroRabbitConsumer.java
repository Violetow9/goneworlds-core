package com.goneworlds.core.agora.hero.selection.select;

import com.goneworlds.core.agora.hero.Hero;
import com.goneworlds.core.agora.hero.HeroRepository;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.lobby.matchmaking.queue.heroselection.MemberSelectHeroMessage;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class MemberSelectHeroRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final HeroRepository heroRepository;
    private final SelectHeroService selectHeroService;
    private final SelectHeroPriorityMapper selectHeroPriorityMapper;

    @Inject
    public MemberSelectHeroRabbitConsumer(
            TaskService taskService,
            PlayerAdapter playerAdapter,
            HeroRepository heroRepository,
            SelectHeroService selectHeroService,
            SelectHeroPriorityMapper selectHeroPriorityMapper
    ) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.heroRepository = heroRepository;
        this.selectHeroService = selectHeroService;
        this.selectHeroPriorityMapper = selectHeroPriorityMapper;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        MemberSelectHeroMessage memberSelectHeroMessage;
        try {
            memberSelectHeroMessage = MemberSelectHeroMessage.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        this.taskService.newSyncTask(() -> {
            UUID playerId = UUID.fromString(memberSelectHeroMessage.getPlayerId());
            Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
            Hero hero = this.heroRepository.getById(memberSelectHeroMessage.getHeroId()).orElseThrow();
            UUID memberId = UUID.fromString(memberSelectHeroMessage.getMemberId());
            SelectHeroPriority priority = this.selectHeroPriorityMapper
                    .fromProto(memberSelectHeroMessage.getPriority())
                    .orElseThrow();

            this.selectHeroService.groupMemberSelectHero(
                    player,
                    memberId,
                    hero,
                    priority
            );
        }).execute();
    }
}
