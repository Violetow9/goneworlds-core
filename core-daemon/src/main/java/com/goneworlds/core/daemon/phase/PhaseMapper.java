package com.goneworlds.core.daemon.phase;

import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 12/01/2025
 */

@Singleton
public class PhaseMapper {

    public @NotNull com.goneworlds.proto.astraeus.game.Phase toProto(@NotNull Phase phase) {
        return switch (phase) {
            case IDLING -> com.goneworlds.proto.astraeus.game.Phase.PHASE_IDLING;
            case WAITING -> com.goneworlds.proto.astraeus.game.Phase.PHASE_WAITING;
            case STARTING -> com.goneworlds.proto.astraeus.game.Phase.PHASE_STARTING;
            case RUNNING -> com.goneworlds.proto.astraeus.game.Phase.PHASE_RUNNING;
            case ENDING -> com.goneworlds.proto.astraeus.game.Phase.PHASE_ENDING;
            case TERMINATED -> com.goneworlds.proto.astraeus.game.Phase.PHASE_TERMINATED;
        };
    }
}
