package com.goneworlds.core.bukkit.group.invitation.decline;

import com.goneworlds.proto.astraeus.group.DeclineInvitationResponse;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupInvitationDeclineResultMapper {

    public @NotNull GroupInvitationDeclineResult fromProto(@NotNull DeclineInvitationResponse.ResponseCase responseCase) {
        return switch (responseCase) {
            case SUCCESS -> GroupInvitationDeclineResult.SUCCESS;
            case NOT_INVITED -> GroupInvitationDeclineResult.NOT_INVITED;
            case INVITER_NOT_FOUND -> GroupInvitationDeclineResult.TARGET_NOT_FOUND;
            case RESPONSE_NOT_SET -> throw new IllegalStateException("Response not set");
            default -> throw new IllegalStateException("Unexpected value: " + responseCase);
        };
    }
}
