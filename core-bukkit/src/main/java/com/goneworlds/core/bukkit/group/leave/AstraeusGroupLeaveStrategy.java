package com.goneworlds.core.bukkit.group.leave;

import com.goneworlds.proto.astraeus.group.GroupServiceGrpc;
import com.goneworlds.proto.astraeus.group.LeaveRequest;
import com.goneworlds.proto.astraeus.group.LeaveResponse;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 1/14/25
 */

public class AstraeusGroupLeaveStrategy implements GroupLeaveStrategy {
    private final GroupServiceGrpc.GroupServiceBlockingStub groupServiceBlockingStub;
    private final GroupLeaveResultMapper groupLeaveResultMapper;

    @Inject
    public AstraeusGroupLeaveStrategy(GroupServiceGrpc.GroupServiceBlockingStub groupServiceBlockingStub,
                                      GroupLeaveResultMapper groupLeaveResultMapper) {
        this.groupServiceBlockingStub = groupServiceBlockingStub;
        this.groupLeaveResultMapper = groupLeaveResultMapper;
    }

    @Override
    public @NotNull GroupLeaveResult leave(@NotNull UUID senderId) {
        LeaveRequest request = LeaveRequest.newBuilder()
                .setPlayerId(senderId.toString())
                .build();
        LeaveResponse response = this.groupServiceBlockingStub.leave(request);
        return this.groupLeaveResultMapper.fromProto(response.getResponseCase());
    }
}
