package com.goneworlds.core.bukkit.group.leave;

import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.player.group.GroupLeaveRequest;
import com.goneworlds.proto.astraeus.player.group.GroupLeaveResponse;
import com.goneworlds.proto.astraeus.player.group.GroupServiceGrpc;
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
    public @NotNull CompletableFuture<GroupLeaveResponse> leave(@NotNull UUID playerId) {
        GroupLeaveRequest request = GroupLeaveRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .build();
        return this.grpcService.run(() -> this.blockingStub.groupLeave(request));
    }
}
