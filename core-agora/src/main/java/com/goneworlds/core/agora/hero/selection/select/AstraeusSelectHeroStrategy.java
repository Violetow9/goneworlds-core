package com.goneworlds.core.agora.hero.selection.select;

import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.SelectHeroMessage;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class AstraeusSelectHeroStrategy implements SelectHeroStrategy {
    private final AstraeusRabbitPublisher rabbitPublisher;
    private final SelectHeroPriorityMapper selectHeroPriorityMapper;

    @Inject
    public AstraeusSelectHeroStrategy(
            AstraeusRabbitPublisher rabbitPublisher,
            SelectHeroPriorityMapper selectHeroPriorityMapper
    ) {
        this.rabbitPublisher = rabbitPublisher;
        this.selectHeroPriorityMapper = selectHeroPriorityMapper;
    }

    @Override
    public @NotNull CompletableFuture<Void> selectHero(
            @NotNull UUID playerId,
            @NotNull String heroId,
            @NotNull SelectHeroPriority priority
    ) {
        SelectHeroMessage.Priority protoPriority = this.selectHeroPriorityMapper.toProto(priority).orElseThrow();

        SelectHeroMessage selectHeroMessage = SelectHeroMessage.newBuilder()
                .setPlayerId(playerId.toString())
                .setHeroId(heroId)
                .setPriority(protoPriority)
                .build();
        return this.rabbitPublisher.publishMessage(
                "",
                "select_hero_selection",
                selectHeroMessage.toByteArray()
        );
    }
}
