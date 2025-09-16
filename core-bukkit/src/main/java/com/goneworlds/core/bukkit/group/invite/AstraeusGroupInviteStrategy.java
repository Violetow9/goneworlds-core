package com.goneworlds.core.bukkit.group.invite;

import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.group.GroupServiceGrpc;
import com.goneworlds.proto.astraeus.group.InviteRequest;
import com.goneworlds.proto.astraeus.group.InviteResponse;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 1/14/25
 */

public class AstraeusGroupInviteStrategy implements GroupInviteStrategy {
    private final GrpcService grpcService;
    private final GroupServiceGrpc.GroupServiceBlockingStub groupServiceBlockingStub;
    private final GroupInviteResponseMapper groupInviteResponseMapper;

    @Inject
    public AstraeusGroupInviteStrategy(
            GrpcService grpcService,
            GroupServiceGrpc.GroupServiceBlockingStub groupServiceBlockingStub,
            GroupInviteResponseMapper groupInviteResponseMapper
    ) {
        this.grpcService = grpcService;
        this.groupServiceBlockingStub = groupServiceBlockingStub;
        this.groupInviteResponseMapper = groupInviteResponseMapper;
    }

    @Override
    public @NotNull CompletableFuture<GroupInviteResult> invite(
            @NotNull UUID senderId,
            @NotNull String targetName
    ) {
        InviteRequest request = InviteRequest.newBuilder()
                .setInviterId(senderId.toString())
                .setInviteeName(targetName)
                .build();

        return this.grpcService.run(() -> {
            InviteResponse response = this.groupServiceBlockingStub.invite(request);
            return this.groupInviteResponseMapper.fromProto(response);
        });
    }
}
