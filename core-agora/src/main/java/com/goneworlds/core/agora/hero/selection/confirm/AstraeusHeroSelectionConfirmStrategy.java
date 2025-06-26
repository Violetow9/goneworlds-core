package com.goneworlds.core.agora.hero.selection.confirm;

import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.ConfirmMessage;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class AstraeusHeroSelectionConfirmStrategy implements HeroSelectionConfirmStrategy {
    private final AstraeusRabbitPublisher rabbitPublisher;

    @Inject
    public AstraeusHeroSelectionConfirmStrategy(AstraeusRabbitPublisher rabbitPublisher) {
        this.rabbitPublisher = rabbitPublisher;
    }

    @Override
    public @NotNull CompletableFuture<Void> confirmHeroSelection(@NotNull UUID playerId) {
        ConfirmMessage confirmMessage = ConfirmMessage.newBuilder()
                .setPlayerId(playerId.toString())
                .build();
        return this.rabbitPublisher.publishMessage(
                "",
                "confirm_hero_selection",
                confirmMessage.toByteArray()
        );
    }
}
