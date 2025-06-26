package com.goneworlds.core.agora.hero.selection.select.tertiary;

import com.goneworlds.core.agora.hero.Hero;
import com.goneworlds.core.agora.hero.HeroService;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.lobby.matchmaking.queue.heroselection.MemberSelectTertiaryHeroMessage;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class MemberSelectTertiaryHeroRabbitConsumer implements RabbitMessageConsumer {
    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final HeroService heroService;
    private final SelectTertiaryHeroService selectTertiaryHeroService;

    @Inject
    public MemberSelectTertiaryHeroRabbitConsumer(
            TaskService taskService,
            PlayerAdapter playerAdapter,
            HeroService heroService,
            SelectTertiaryHeroService selectTertiaryHeroService
    ) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.heroService = heroService;
        this.selectTertiaryHeroService = selectTertiaryHeroService;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        MemberSelectTertiaryHeroMessage memberSelectTertiaryHeroMessage;
        try {
            memberSelectTertiaryHeroMessage = MemberSelectTertiaryHeroMessage.parseFrom(message.body());
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }

        this.taskService.newSyncTask(() -> {
            UUID playerId = UUID.fromString(memberSelectTertiaryHeroMessage.getPlayerId());
            Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
            Hero hero = this.heroService.getById(memberSelectTertiaryHeroMessage.getHeroId()).orElseThrow();
            UUID memberId = UUID.fromString(memberSelectTertiaryHeroMessage.getMemberId());
            this.selectTertiaryHeroService.groupMemberSelectTertiaryHero(player, memberId, hero);
        }).execute();
    }
}
