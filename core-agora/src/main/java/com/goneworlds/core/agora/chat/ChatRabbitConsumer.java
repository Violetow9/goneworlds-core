package com.goneworlds.core.agora.chat;

import com.goneworlds.core.common.rabbitmq.consumer.IncomingMessage;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.goneworlds.proto.lobby.player.ChatMessage;
import com.google.inject.Inject;
import com.google.protobuf.InvalidProtocolBufferException;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 11/01/2025
 */

public class ChatRabbitConsumer implements RabbitMessageConsumer {
    private final ChatSender chatSender;

    @Inject
    public ChatRabbitConsumer(ChatSender chatSender) {
        this.chatSender = chatSender;
    }

    @Override
    public void consumeMessage(@NotNull IncomingMessage message) {
        ChatMessage chatMessage;
        try {
            chatMessage = ChatMessage.parseFrom(message.body());
        } catch (InvalidProtocolBufferException e) {
            throw new IllegalArgumentException(e);
        }

        Chat chat = new Chat(chatMessage.getLobbyServerId(),
                UUID.fromString(chatMessage.getPlayerId()),
                chatMessage.getPlayerName(),
                chatMessage.getContent()
        );
        this.chatSender.sendChat(chat);
    }
}
