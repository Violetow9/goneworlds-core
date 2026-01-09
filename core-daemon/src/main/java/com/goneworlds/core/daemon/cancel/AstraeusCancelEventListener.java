package com.goneworlds.core.daemon.cancel;

import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.proto.astraeus.game.CancelMessage;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.Server;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 05/01/2025
 */

@Singleton
public class AstraeusCancelEventListener implements Listener {
    private final Server server;
    private final AstraeusRabbitPublisher rabbitPublisher;

    @Inject
    public AstraeusCancelEventListener(
            Server server,
            AstraeusRabbitPublisher rabbitPublisher
    ) {
        this.server = server;
        this.rabbitPublisher = rabbitPublisher;
    }

    @EventHandler
    public void onGameCancel(CancelEvent event) {
        CancelMessage.Builder cancelMessageBuilder = CancelMessage.newBuilder()
                .addAllOnlinePlayers(this.server.getOnlinePlayers().stream()
                        .map(player -> player.getUniqueId().toString())
                        .toList()
                );

        switch (event.getReason()) {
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
            default -> throw new IllegalStateException("Unexpected value: " + event.getReason());
        }

        this.rabbitPublisher.publishMessage(
                "",
                "cancel_game",
                cancelMessageBuilder.build().toByteArray()
        );
    }
}
