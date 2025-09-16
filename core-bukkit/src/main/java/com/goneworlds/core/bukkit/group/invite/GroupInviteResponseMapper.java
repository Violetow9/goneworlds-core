package com.goneworlds.core.bukkit.group.invite;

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

    public @NotNull GroupInviteResult fromProto(@NotNull InviteResponse response) {
        return switch (response.getResponseCase()) {
            case SUCCESS -> {
                InviteResponse.Success success = response.getSuccess();
                yield new GroupInviteResult(
                        this.groupMapper.fromProto(success.getGroup()),
                        null
                );
            }
            case ERROR -> {
                GroupInviteError error = switch (response.getError().getErrorCase()) {
                    case GROUP_IS_FULL -> GroupInviteError.GROUP_IS_FULL;
                    case INVITEE_NOT_FOUND -> GroupInviteError.TARGET_NOT_FOUND;
                    case INVITEE_ALREADY_INVITED -> GroupInviteError.TARGET_ALREADY_INVITED;
                    default -> GroupInviteError.INTERNAL_ERROR;
                };
                yield new GroupInviteResult(null, error);
            }
            case RESPONSE_NOT_SET -> new GroupInviteResult(null, GroupInviteError.INTERNAL_ERROR);
        };
    }
}
