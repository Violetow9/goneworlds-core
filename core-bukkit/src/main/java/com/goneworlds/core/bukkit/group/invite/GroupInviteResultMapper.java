package com.goneworlds.core.bukkit.group.invite;

import com.goneworlds.proto.astraeus.group.InviteResponse;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupInviteResultMapper {

    public @NotNull GroupInviteResult fromProto(@NotNull InviteResponse.ResponseCase responseCase) {
        return switch (responseCase) {
            case SUCCESS -> GroupInviteResult.SUCCESS;
            case INVITEE_NOT_FOUND -> GroupInviteResult.TARGET_NOT_FOUND;
            case INVITEE_ALREADY_INVITED -> GroupInviteResult.TARGET_ALREADY_INVITED;
            case GROUP_IS_FULL -> GroupInviteResult.GROUP_IS_FULL;
            case RESPONSE_NOT_SET -> throw new IllegalStateException("Response not set");
        };
    }
}
