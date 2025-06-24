package com.goneworlds.core.bukkit.group.invitation.accept;

import com.goneworlds.proto.astraeus.group.AcceptInvitationResponse;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupInvitationAcceptResultMapper {

    public @NotNull GroupInvitationAcceptResult fromProto(@NotNull AcceptInvitationResponse.ResponseCase responseCase) {
        return switch (responseCase) {
            case SUCCESS -> GroupInvitationAcceptResult.SUCCESS;
            case NOT_INVITED -> GroupInvitationAcceptResult.NOT_INVITED;
            case INVITER_NOT_FOUND -> GroupInvitationAcceptResult.TARGET_NOT_FOUND;
            case RESPONSE_NOT_SET -> throw new IllegalStateException("Response not set");
            default -> throw new IllegalStateException("Unexpected value: " + responseCase);
        };
    }
}
