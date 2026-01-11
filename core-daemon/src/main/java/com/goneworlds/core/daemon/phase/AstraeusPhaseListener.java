package com.goneworlds.core.daemon.phase;

import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.proto.astraeus.game.UpdateMessage;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 29/05/2025
 */

@Singleton
public class AstraeusPhaseListener implements Listener {
    private final AstraeusRabbitPublisher rabbitPublisher;
    private final PhaseMapper phaseMapper;

    @Inject
    public AstraeusPhaseListener(
            AstraeusRabbitPublisher rabbitPublisher,
            PhaseMapper phaseMapper
    ) {
        this.rabbitPublisher = rabbitPublisher;
        this.phaseMapper = phaseMapper;
    }

    @EventHandler
    public void onStart(PhaseStartEvent event) {
        Phase phase = event.getPhase();
        if (phase == Phase.IDLING) {
            // The IDLING phase does not send updates, as it is the initial phase
            return;
        }

        com.goneworlds.proto.astraeus.game.Phase protoPhase = this.phaseMapper.toProto(phase);
        UpdateMessage updateMessage = UpdateMessage.newBuilder()
                .setPhase(protoPhase)
                .build();
        this.rabbitPublisher.publishMessage(
                "",
                "update_game_phase",
                updateMessage.toByteArray()
        );
    }
}
