package com.goneworlds.core.bukkit.group.chat;

import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.proto.astraeus.group.SendChat;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 1/14/25
 */

public class AstraeusGroupChatStrategy implements GroupChatStrategy {
    private final AstraeusRabbitPublisher rabbitPublisher;

    @Inject
    public AstraeusGroupChatStrategy(
            AstraeusRabbitPublisher rabbitPublisher
    ) {
        this.rabbitPublisher = rabbitPublisher;
    }

    @Override
    public @NotNull CompletableFuture<Void> playerChat(@NotNull UUID senderId, @NotNull String message) {
        SendChat sendChat = SendChat.newBuilder()
                .setSenderId(senderId.toString())
                .setMessage(message)
                .build();
        return this.rabbitPublisher.publishMessage(
                "",
                "group_member_send_chat",
                sendChat.toByteArray()
        );
    }
}
