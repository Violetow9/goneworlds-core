package com.goneworlds.core.daemon.phase.idling;

import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.proto.astraeus.game.GameCreationFailedMessage;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

@Singleton
public class AstraeusGameCreationFailedListener implements Listener {
    private final AstraeusRabbitPublisher rabbitPublisher;

    @Inject
    public AstraeusGameCreationFailedListener(AstraeusRabbitPublisher rabbitPublisher) {
        this.rabbitPublisher = rabbitPublisher;
    }

    @EventHandler
    public void onCreationFailed(GameCreationFailedEvent event) {
        GameCreationFailedMessage gameCreationFailedMessage = GameCreationFailedMessage.newBuilder().build();
        this.rabbitPublisher.publishMessage(
                "",
                "game_creation_failed",
                gameCreationFailedMessage.toByteArray()
        );
    }
}
