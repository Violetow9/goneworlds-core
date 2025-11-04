package com.goneworlds.core.agora.chat;

import com.goneworlds.core.bukkit.chat.Chat;
import com.goneworlds.core.bukkit.chat.ChatObserver;
import com.goneworlds.core.bukkit.player.PlayerProfileMapper;
import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.core.common.server.ServerId;
import com.goneworlds.proto.chat.ChattedEvent;
import com.goneworlds.proto.chat.LobbyChat;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.google.inject.Inject;
import com.google.protobuf.Timestamp;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 11/4/25
 */

public class AgoraChatObserver implements ChatObserver {
    private final String serverId;
    private final AstraeusRabbitPublisher rabbitPublisher;
    private final PlayerProfileMapper playerProfileMapper;

    @Inject
    public AgoraChatObserver(
            @ServerId String serverId,
            AstraeusRabbitPublisher rabbitPublisher,
            PlayerProfileMapper playerProfileMapper
    ) {
        this.serverId = serverId;
        this.rabbitPublisher = rabbitPublisher;
        this.playerProfileMapper = playerProfileMapper;
    }

    @Override
    public void onChat(@NotNull Chat chat) {
        ChattedEvent event = ChattedEvent.newBuilder()
                .setLobbyId(this.serverId)
                .setChat(LobbyChat
                        .newBuilder()
                        .setProfile(this.playerProfileMapper.toProto(chat.profile()))
                        .setContent(chat.message())
                        .setIssuedAt(Timestamp.newBuilder().build())
                )
                .build();

        this.rabbitPublisher.publishMessage(
                "",
                event.getDescriptorForType()
                        .getOptions()
                        .getExtension(EventOptionsProto.routingKey),
                event.toByteArray()
        );
    }
}
