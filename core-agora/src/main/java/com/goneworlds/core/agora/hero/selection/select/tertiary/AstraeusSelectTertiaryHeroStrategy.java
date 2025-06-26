package com.goneworlds.core.agora.hero.selection.select.tertiary;

import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.SelectTertiaryHeroMessage;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class AstraeusSelectTertiaryHeroStrategy implements SelectTertiaryHeroStrategy {
    private final AstraeusRabbitPublisher rabbitPublisher;

    @Inject
    public AstraeusSelectTertiaryHeroStrategy(AstraeusRabbitPublisher rabbitPublisher) {
        this.rabbitPublisher = rabbitPublisher;
    }

    @Override
    public @NotNull CompletableFuture<Void> selectTertiaryHero(@NotNull UUID playerId, @NotNull String heroId) {
        SelectTertiaryHeroMessage selectTertiaryHeroMessage = SelectTertiaryHeroMessage.newBuilder()
                .setPlayerId(playerId.toString())
                .setHeroId(heroId)
                .build();
        return this.rabbitPublisher.publishMessage(
                "",
                "select_tertiary_hero_selection",
                selectTertiaryHeroMessage.toByteArray()
        );
    }
}
