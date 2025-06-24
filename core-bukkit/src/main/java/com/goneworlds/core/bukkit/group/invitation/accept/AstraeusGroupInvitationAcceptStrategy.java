package com.goneworlds.core.bukkit.group.invitation.accept;

import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.group.AcceptInvitationRequest;
import com.goneworlds.proto.astraeus.group.AcceptInvitationResponse;
import com.goneworlds.proto.astraeus.group.GroupServiceGrpc;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class AstraeusGroupInvitationAcceptStrategy implements GroupInvitationAcceptStrategy {
    private final GrpcService grpcService;
    private final GroupServiceGrpc.GroupServiceBlockingStub groupServiceBlockingStub;
    private final GroupInvitationAcceptResultMapper groupInvitationAcceptResultMapper;

    @Inject
    public AstraeusGroupInvitationAcceptStrategy(GrpcService grpcService,
                                                 GroupServiceGrpc.GroupServiceBlockingStub groupServiceBlockingStub,
                                                 GroupInvitationAcceptResultMapper groupInvitationAcceptResultMapper) {
        this.grpcService = grpcService;
        this.groupServiceBlockingStub = groupServiceBlockingStub;
        this.groupInvitationAcceptResultMapper = groupInvitationAcceptResultMapper;
    }

    @Override
    public @NotNull CompletableFuture<GroupInvitationAcceptResult> acceptInvitation(@NotNull UUID playerId, @NotNull String targetName) {
        AcceptInvitationRequest request = AcceptInvitationRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .setInviterName(targetName)
                .build();

        return this.grpcService.run(() -> {
            AcceptInvitationResponse response = this.groupServiceBlockingStub.acceptInvitation(request);
            return this.groupInvitationAcceptResultMapper.fromProto(response.getResponseCase());
        });
    }
}
