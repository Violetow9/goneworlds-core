package com.goneworlds.core.agora.hero.selection.join;

import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.JoinResponse;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class HeroSelectionJoinResultMapper {

    public @NotNull HeroSelectionJoinResult fromProto(@NotNull JoinResponse.ResponseCase responseCase) {
        return switch (responseCase) {
            case ALLOWED -> HeroSelectionJoinResult.ALLOWED;
            case PLAYER_NOT_GROUP_LEADER -> HeroSelectionJoinResult.PLAYER_NOT_GROUP_LEADER;
            case RESPONSE_NOT_SET -> throw new IllegalStateException("Response not set");
            default -> throw new IllegalStateException("Unexpected value: " + responseCase);
        };
    }
}
