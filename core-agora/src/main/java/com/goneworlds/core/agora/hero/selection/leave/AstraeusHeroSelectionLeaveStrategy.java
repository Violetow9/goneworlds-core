package com.goneworlds.core.agora.hero.selection.leave;

import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.LeaveMessage;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class AstraeusHeroSelectionLeaveStrategy implements HeroSelectionLeaveStrategy {
    private final AstraeusRabbitPublisher rabbitPublisher;

    @Inject
    public AstraeusHeroSelectionLeaveStrategy(AstraeusRabbitPublisher rabbitPublisher) {
        this.rabbitPublisher = rabbitPublisher;
    }

    @Override
    public @NotNull CompletableFuture<Void> leave(@NotNull UUID playerId) {
        LeaveMessage leaveMessage = LeaveMessage.newBuilder()
                .setPlayerId(playerId.toString())
                .build();
        return this.rabbitPublisher.publishMessage("", "leave_hero_selection", leaveMessage.toByteArray());
    }
}
