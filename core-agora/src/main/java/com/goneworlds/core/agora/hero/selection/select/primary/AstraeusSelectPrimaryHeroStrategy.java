package com.goneworlds.core.agora.hero.selection.select.primary;

import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.SelectPrimaryHeroMessage;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class AstraeusSelectPrimaryHeroStrategy implements SelectPrimaryHeroStrategy {
    private final AstraeusRabbitPublisher rabbitPublisher;

    @Inject
    public AstraeusSelectPrimaryHeroStrategy(AstraeusRabbitPublisher rabbitPublisher) {
        this.rabbitPublisher = rabbitPublisher;
    }

    @Override
    public @NotNull CompletableFuture<Void> selectPrimaryHero(@NotNull UUID playerId, @NotNull String heroId) {
        SelectPrimaryHeroMessage selectPrimaryHeroMessage = SelectPrimaryHeroMessage.newBuilder()
                .setPlayerId(playerId.toString())
                .setHeroId(heroId)
                .build();
        return this.rabbitPublisher.publishMessage("", "select_primary_hero_selection", selectPrimaryHeroMessage.toByteArray());
    }
}
