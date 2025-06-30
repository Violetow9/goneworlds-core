package com.goneworlds.core.agora.hero.selection.join;

import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.JoinResponse;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class HeroSelectionJoinResultMapper {

    public @NotNull Optional<HeroSelectionJoinResult> fromProto(@NotNull JoinResponse.ResponseCase responseCase) {
        return switch (responseCase) {
            case ALLOWED -> Optional.of(HeroSelectionJoinResult.ALLOWED);
            case PLAYER_NOT_GROUP_LEADER -> Optional.of(HeroSelectionJoinResult.PLAYER_NOT_GROUP_LEADER);
            default -> Optional.empty();
        };
    }
}
