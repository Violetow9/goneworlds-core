package com.goneworlds.core.bukkit.group.invitation.decline;

import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.group.DeclineInvitationRequest;
import com.goneworlds.proto.astraeus.group.DeclineInvitationResponse;
import com.goneworlds.proto.astraeus.group.GroupServiceGrpc;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class AstraeusGroupInvitationDeclineStrategy implements GroupInvitationDeclineStrategy {
    private final GrpcService grpcService;
    private final GroupServiceGrpc.GroupServiceBlockingStub blockingStub;

    @Inject
    public AstraeusGroupInvitationDeclineStrategy(
            GrpcService grpcService,
            GroupServiceGrpc.GroupServiceBlockingStub blockingStub
    ) {
        this.grpcService = grpcService;
        this.blockingStub = blockingStub;
    }

    @Override
    public @NotNull CompletableFuture<DeclineInvitationResponse> declineInvitation(
            @NotNull UUID playerId,
            @NotNull String targetName
    ) {
        DeclineInvitationRequest request = DeclineInvitationRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .setInviterName(targetName)
                .build();
        return this.grpcService.run(() -> this.blockingStub.declineInvitation(request));
    }
}
