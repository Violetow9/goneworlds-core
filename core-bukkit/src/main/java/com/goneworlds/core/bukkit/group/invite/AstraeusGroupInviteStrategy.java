package com.goneworlds.core.bukkit.group.invite;

import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.player.group.GroupInviteRequest;
import com.goneworlds.proto.astraeus.player.group.GroupInviteResponse;
import com.goneworlds.proto.astraeus.player.group.GroupServiceGrpc;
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

    @Inject
    public AstraeusGroupInviteStrategy(
            GrpcService grpcService,
            GroupServiceGrpc.GroupServiceBlockingStub groupServiceBlockingStub
    ) {
        this.grpcService = grpcService;
        this.groupServiceBlockingStub = groupServiceBlockingStub;
    }

    @Override
    public @NotNull CompletableFuture<GroupInviteResponse> invite(
            @NotNull UUID senderId,
            @NotNull String targetName
    ) {
        GroupInviteRequest request = GroupInviteRequest.newBuilder()
                .setInviterId(senderId.toString())
                .setInviteeName(targetName)
                .build();

        return this.grpcService.run(() -> this.groupServiceBlockingStub.groupInvite(request));
    }
}
