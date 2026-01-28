package com.goneworlds.core.hermes.player.disconnect;

import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.proto.astraeus.player.DisconnectMessage;
import com.google.inject.Inject;
import com.velocitypowered.api.event.connection.DisconnectEvent;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 (Paquito) on 3/1/24
 */

public class PlayerDisconnectService {
    private final AstraeusRabbitPublisher rabbitPublisher;

    @Inject
    public PlayerDisconnectService(AstraeusRabbitPublisher rabbitPublisher) {
        this.rabbitPublisher = rabbitPublisher;
    }

    public void disconnect(
            @NotNull UUID playerId,
            @NotNull DisconnectEvent.LoginStatus status
    ) {
        DisconnectMessage.Builder builder = DisconnectMessage.newBuilder().setPlayerId(playerId.toString());

        switch (status) {
            case PRE_SERVER_JOIN -> builder.setPreServerJoin(DisconnectMessage.PreServerJoin.newBuilder().build());
            case SUCCESSFUL_LOGIN -> builder.setSuccessfulLogin(DisconnectMessage.SuccessfulLogin.newBuilder().build());
            case CANCELLED_BY_USER ->
                    builder.setCancelledByUser(DisconnectMessage.CancelledByUser.newBuilder().build());
            case CONFLICTING_LOGIN ->
                    builder.setConflictingLogin(DisconnectMessage.ConflictingLogin.newBuilder().build());
            case CANCELLED_BY_PROXY ->
                    builder.setCancelledByProxy(DisconnectMessage.CancelledByProxy.newBuilder().build());
            case CANCELLED_BY_USER_BEFORE_COMPLETE ->
                    builder.setCancelledByUserBeforeComplete(DisconnectMessage.CancelledByUserBeforeComplete.newBuilder().build());
            default -> throw new IllegalArgumentException("Unknown disconnect reason");
        }

        this.rabbitPublisher.publishMessage(
                "",
                "player_disconnect",
                builder.build().toByteArray()
        );
    }
}
