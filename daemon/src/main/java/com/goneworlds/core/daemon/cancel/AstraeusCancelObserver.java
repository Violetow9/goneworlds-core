package com.goneworlds.core.daemon.cancel;

import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.proto.astraeus.game.CancelMessage;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.Server;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 05/01/2025
 */

@Singleton
public class AstraeusCancelObserver implements CancelObserver {
    private final Server server;
    private final AstraeusRabbitPublisher rabbitPublisher;

    @Inject
    public AstraeusCancelObserver(Server server, AstraeusRabbitPublisher rabbitPublisher) {
        this.server = server;
        this.rabbitPublisher = rabbitPublisher;
    }

    @Override
    public void onCancel(@NotNull CancelCause cause) {
        CancelMessage.Builder cancelMessageBuilder = CancelMessage.newBuilder()
                .addAllOnlinePlayers(this.server.getOnlinePlayers().stream()
                        .map(player -> player.getUniqueId().toString())
                        .toList()
                );

        switch (cause) {
            case NOT_ENOUGH_PLAYERS -> cancelMessageBuilder
                    .setNotEnoughPlayers(CancelMessage.NotEnoughPlayers
                            .newBuilder()
                            .build()
                    );
            case INTERNAL_ERROR -> cancelMessageBuilder
                    .setInternalError(CancelMessage.InternalError
                            .newBuilder()
                            .build()
                    );
            default -> throw new IllegalStateException("Unexpected value: " + cause);
        }

        this.rabbitPublisher.publishMessage(
                "",
                "cancel_game",
                cancelMessageBuilder.build().toByteArray()
        );
    }
}
