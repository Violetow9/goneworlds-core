package com.goneworlds.core.bukkit.group.kick;

import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.player.group.GroupMemberKickRequest;
import com.goneworlds.proto.astraeus.player.group.GroupMemberKickResponse;
import com.goneworlds.proto.astraeus.player.group.GroupServiceGrpc;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class AstraeusGroupKickStrategy implements GroupKickStrategy {
    private final GrpcService grpcService;
    private final GroupServiceGrpc.GroupServiceBlockingStub blockingStub;

    @Inject
    public AstraeusGroupKickStrategy(
            GrpcService grpcService,
            GroupServiceGrpc.GroupServiceBlockingStub blockingStub
    ) {
        this.grpcService = grpcService;
        this.blockingStub = blockingStub;
    }

    @Override
    public @NotNull CompletableFuture<GroupMemberKickResponse> kick(@NotNull UUID playerId, @NotNull String targetName) {
        GroupMemberKickRequest request = GroupMemberKickRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .setTargetName(targetName)
                .build();
        return this.grpcService.run(() -> this.blockingStub.groupMemberKick(request));
    }
}
