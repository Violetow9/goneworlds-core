package com.goneworlds.core.bukkit.group.chat;

import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.proto.astraeus.group.MemberSendChat;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 1/14/25
 */

public class AstraeusGroupChatObserver implements GroupChatObserver {
    private static final Logger LOGGER = LoggerFactory.getLogger(AstraeusGroupChatObserver.class);

    private final AstraeusRabbitPublisher rabbitPublisher;

    @Inject
    public AstraeusGroupChatObserver(
            AstraeusRabbitPublisher rabbitPublisher
    ) {
        this.rabbitPublisher = rabbitPublisher;
    }

    @Override
    public void onChat(@NotNull UUID senderId, @NotNull String message) {
        MemberSendChat sendChat = MemberSendChat.newBuilder()
                .setSenderId(senderId.toString())
                .setMessage(message)
                .build();

        this.rabbitPublisher.publishMessage("", "group_member_send_chat", sendChat.toByteArray())
                .orTimeout(10, TimeUnit.SECONDS)
                .exceptionally(throwable -> {
                    LOGGER.error(
                            "An error occurred while trying to send a group chat message for player {}",
                            senderId,
                            throwable
                    );
                    return null;
                });
    }
}
