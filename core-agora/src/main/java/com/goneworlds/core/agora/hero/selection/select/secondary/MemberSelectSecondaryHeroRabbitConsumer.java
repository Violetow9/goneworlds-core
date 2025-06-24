package com.goneworlds.core.agora.hero.selection.select.secondary;

import com.goneworlds.core.agora.hero.Hero;
import com.goneworlds.core.agora.hero.HeroService;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.lobby.matchmaking.queue.heroselection.MemberSelectSecondaryHeroMessage;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class MemberSelectSecondaryHeroRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final HeroService heroService;
    private final SelectSecondaryHeroService selectSecondaryHeroService;

    @Inject
    public MemberSelectSecondaryHeroRabbitConsumer(TaskService taskService,
                                                   PlayerAdapter playerAdapter,
                                                   HeroService heroService,
                                                   SelectSecondaryHeroService selectSecondaryHeroService) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.heroService = heroService;
        this.selectSecondaryHeroService = selectSecondaryHeroService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        MemberSelectSecondaryHeroMessage memberSelectSecondaryHeroMessage;
        try {
            memberSelectSecondaryHeroMessage = MemberSelectSecondaryHeroMessage.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        this.taskService.newSyncTask(() -> {
            UUID playerId = UUID.fromString(memberSelectSecondaryHeroMessage.getPlayerId());
            Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
            Hero hero = this.heroService.getById(memberSelectSecondaryHeroMessage.getHeroId()).orElseThrow();
            UUID memberId = UUID.fromString(memberSelectSecondaryHeroMessage.getMemberId());
            this.selectSecondaryHeroService.groupMemberSelectSecondaryHero(player, memberId, hero);
        }).execute();
    }
}
