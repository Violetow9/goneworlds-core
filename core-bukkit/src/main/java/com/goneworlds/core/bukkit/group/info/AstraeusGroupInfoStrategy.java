package com.goneworlds.core.bukkit.group.info;

import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.player.group.GroupGetFromPlayerRequest;
import com.goneworlds.proto.astraeus.player.group.GroupGetFromPlayerResponse;
import com.goneworlds.proto.astraeus.player.group.GroupServiceGrpc;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 17/09/2025
 */

public class AstraeusGroupInfoStrategy implements GroupInfoStrategy {
    private final GrpcService grpcService;
    private final GroupServiceGrpc.GroupServiceBlockingStub blockingStub;

    @Inject
    public AstraeusGroupInfoStrategy(
            GrpcService grpcService,
            GroupServiceGrpc.GroupServiceBlockingStub blockingStub
    ) {
        this.grpcService = grpcService;
        this.blockingStub = blockingStub;
    }

    @Override
    public @NotNull CompletableFuture<GroupGetFromPlayerResponse> getGroup(@NotNull UUID playerId) {
        GroupGetFromPlayerRequest request = GroupGetFromPlayerRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .build();
        return this.grpcService.run(() -> this.blockingStub.groupGetFromPlayer(request));
    }
}
