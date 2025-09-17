package com.goneworlds.core.bukkit.group.leave;

import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.group.GroupServiceGrpc;
import com.goneworlds.proto.astraeus.group.LeaveRequest;
import com.goneworlds.proto.astraeus.group.LeaveResponse;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 1/14/25
 */

public class AstraeusGroupLeaveStrategy implements GroupLeaveStrategy {
    private final GrpcService grpcService;
    private final GroupServiceGrpc.GroupServiceBlockingStub blockingStub;

    @Inject
    public AstraeusGroupLeaveStrategy(
            GrpcService grpcService,
            GroupServiceGrpc.GroupServiceBlockingStub blockingStub
    ) {
        this.grpcService = grpcService;
        this.blockingStub = blockingStub;
    }

    @Override
    public @NotNull CompletableFuture<LeaveResponse> leave(@NotNull UUID playerId) {
        LeaveRequest request = LeaveRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .build();
        return this.grpcService.run(() -> this.blockingStub.leave(request));
    }
}
