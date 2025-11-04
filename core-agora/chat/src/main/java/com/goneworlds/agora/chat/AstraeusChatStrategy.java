package com.goneworlds.agora.chat;

import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.proto.astraeus.player.LobbyChatMessage;
import com.google.inject.Inject;
import com.google.protobuf.Timestamp;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 11/01/2025
 */

public class AstraeusChatStrategy implements ChatStrategy {
    private final AstraeusRabbitPublisher rabbitPublisher;

    @Inject
    public AstraeusChatStrategy(AstraeusRabbitPublisher rabbitPublisher) {
        this.rabbitPublisher = rabbitPublisher;
    }

    @Override
    public @NotNull CompletableFuture<Void> playerChat(@NotNull Chat chat) {
        LobbyChatMessage lobbyChatMessage = LobbyChatMessage.newBuilder()
                .setPlayerId(chat.playerId().toString())
                .setContent(chat.message())
                .setIssuedAt(Timestamp.newBuilder().build())
                .build();
        return this.rabbitPublisher.publishMessage(
                "",
                "player_lobby_chat",
                lobbyChatMessage.toByteArray()
        );
    }
}
