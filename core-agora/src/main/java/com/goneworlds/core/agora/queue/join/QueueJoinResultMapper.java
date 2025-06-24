package com.goneworlds.core.agora.queue.join;

import com.goneworlds.proto.astraeus.matchmaking.lobby.queue.JoinResponse;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 19/01/2025
 */

public class QueueJoinResultMapper {

    public @NotNull QueueJoinResult fromProto(@NotNull JoinResponse response) {
        return switch (response.getResponseCase()) {
            case SUCCESS -> QueueJoinResult.SUCCESS;
            case ERROR_IN_SELECTION -> switch (response.getErrorInSelection().getReasonCase()) {
                case ONE_OR_MORE_NO_SELECTION -> QueueJoinResult.ONE_OR_MORE_PLAYERS_NO_HERO_SELECTION;
                case TWO_OR_MORE_PLAYERS_SAME_SELECTION -> QueueJoinResult.TWO_OR_MORE_PLAYERS_SAME_HERO_SELECTION;
                case REASON_NOT_SET -> throw new IllegalStateException("Reason not set");
            };
            case RESPONSE_NOT_SET -> throw new IllegalStateException("Response not set");
            default -> throw new IllegalStateException("Unexpected value: " + response.getResponseCase());
        };
    }
}
