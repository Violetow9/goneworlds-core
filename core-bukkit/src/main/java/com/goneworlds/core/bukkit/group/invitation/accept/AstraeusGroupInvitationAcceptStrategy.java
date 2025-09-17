package com.goneworlds.core.bukkit.group.invitation.accept;

import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.player.group.GroupInvitationAcceptRequest;
import com.goneworlds.proto.astraeus.player.group.GroupInvitationAcceptResponse;
import com.goneworlds.proto.astraeus.player.group.GroupServiceGrpc;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class AstraeusGroupInvitationAcceptStrategy implements GroupInvitationAcceptStrategy {
    private final GrpcService grpcService;
    private final GroupServiceGrpc.GroupServiceBlockingStub blockingStub;

    @Inject
    public AstraeusGroupInvitationAcceptStrategy(
            GrpcService grpcService,
            GroupServiceGrpc.GroupServiceBlockingStub blockingStub
    ) {
        this.grpcService = grpcService;
        this.blockingStub = blockingStub;
    }

    @Override
    public @NotNull CompletableFuture<GroupInvitationAcceptResponse> acceptInvitation(
            @NotNull UUID playerId,
            @NotNull String targetName
    ) {
        GroupInvitationAcceptRequest request = GroupInvitationAcceptRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .setInviterName(targetName)
                .build();

        return this.grpcService.run(() -> this.blockingStub.groupInvitationAccept(request));
    }
}
