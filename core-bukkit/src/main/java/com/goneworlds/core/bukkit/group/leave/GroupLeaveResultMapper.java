package com.goneworlds.core.bukkit.group.leave;

import com.goneworlds.proto.astraeus.group.LeaveResponse;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupLeaveResultMapper {

    public @NotNull GroupLeaveResult fromProto(@NotNull LeaveResponse.ResponseCase responseCase) {
        return switch (responseCase) {
            case SUCCESS -> GroupLeaveResult.SUCCESS;
            case NOT_IN_GROUP -> GroupLeaveResult.NOT_IN_GROUP;
            default -> throw new IllegalArgumentException("Unknown response case: " + responseCase);
        };
    }
}
