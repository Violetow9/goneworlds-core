package com.goneworlds.core.bukkit.group.kick;

import com.goneworlds.proto.astraeus.group.KickResponse;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupKickResultMapper {

    public @NotNull GroupKickResult fromProto(@NotNull KickResponse.ResponseCase responseCase) {
        return switch (responseCase) {
            case SUCCESS -> GroupKickResult.SUCCESS;
            case SENDER_NOT_LEADER -> GroupKickResult.NOT_LEADER;
            case TARGET_NOT_FOUND -> GroupKickResult.TARGET_NOT_FOUND;
            case TARGET_NOT_IN_GROUP -> GroupKickResult.TARGET_NOT_IN_GROUP;
            case RESPONSE_NOT_SET -> throw new IllegalArgumentException("Response not set");
            default -> throw new IllegalArgumentException("Unknown response case: " + responseCase);
        };
    }
}
