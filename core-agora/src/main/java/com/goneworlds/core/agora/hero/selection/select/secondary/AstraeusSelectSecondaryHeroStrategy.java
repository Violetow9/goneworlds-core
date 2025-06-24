package com.goneworlds.core.agora.hero.selection.select.secondary;

import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.SelectSecondaryHeroMessage;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class AstraeusSelectSecondaryHeroStrategy implements SelectSecondaryHeroStrategy {
    private final AstraeusRabbitPublisher rabbitPublisher;

    @Inject
    public AstraeusSelectSecondaryHeroStrategy(AstraeusRabbitPublisher rabbitPublisher) {
        this.rabbitPublisher = rabbitPublisher;
    }

    @Override
    public @NotNull CompletableFuture<Void> selectSecondaryHero(@NotNull UUID playerId, @NotNull String heroId) {
        SelectSecondaryHeroMessage selectSecondaryHeroMessage = SelectSecondaryHeroMessage.newBuilder()
                .setPlayerId(playerId.toString())
                .setHeroId(heroId)
                .build();
        return this.rabbitPublisher.publishMessage("", "select_secondary_hero_selection", selectSecondaryHeroMessage.toByteArray());
    }
}
