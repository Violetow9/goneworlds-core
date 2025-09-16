package com.goneworlds.core.bukkit.group.invite;

import com.goneworlds.core.bukkit.group.Group;
import com.goneworlds.core.bukkit.group.GroupMapper;
import com.goneworlds.proto.astraeus.group.InviteResponse;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupInviteResponseMapper {
    private final GroupMapper groupMapper;

    @Inject
    public GroupInviteResponseMapper(
            GroupMapper groupMapper
    ) {
        this.groupMapper = groupMapper;
    }

    public @NotNull Group fromProtoSuccess(@NotNull InviteResponse.Success success) {
        return this.groupMapper.fromProto(success.getGroup());
    }

    public @NotNull GroupInviteError fromProtoError(@NotNull InviteResponse.Error error) {
        return switch (error.getErrorCase()) {
            case GROUP_IS_FULL -> GroupInviteError.GROUP_IS_FULL;
            case INVITEE_NOT_FOUND -> GroupInviteError.TARGET_NOT_FOUND;
            case INVITEE_ALREADY_INVITED -> GroupInviteError.TARGET_ALREADY_INVITED;
            case INVITEE_IN_GAME -> GroupInviteError.TARGET_IN_GAME;
            default -> GroupInviteError.INTERNAL_ERROR;
        };
    }
}
