package com.goneworlds.core.bukkit.group.kick;

import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.group.GroupServiceGrpc;
import com.goneworlds.proto.astraeus.group.KickRequest;
import com.goneworlds.proto.astraeus.group.KickResponse;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class AstraeusGroupKickStrategy implements GroupKickStrategy {
    private final GrpcService grpcService;
    private final GroupServiceGrpc.GroupServiceBlockingStub groupServiceBlockingStub;
    private final GroupKickResultMapper groupKickResultMapper;

    @Inject
    public AstraeusGroupKickStrategy(GrpcService grpcService,
                                     GroupServiceGrpc.GroupServiceBlockingStub groupServiceBlockingStub,
                                     GroupKickResultMapper groupKickResultMapper) {
        this.grpcService = grpcService;
        this.groupServiceBlockingStub = groupServiceBlockingStub;
        this.groupKickResultMapper = groupKickResultMapper;
    }

    @Override
    public @NotNull CompletableFuture<GroupKickResult> playerKickMember(@NotNull UUID playerId, @NotNull String targetName) {
        KickRequest request = KickRequest.newBuilder()
                .setSenderId(playerId.toString())
                .setTargetName(targetName)
                .build();

        return this.grpcService.run(() -> {
            KickResponse response = this.groupServiceBlockingStub.kick(request);
            return this.groupKickResultMapper.fromProto(response.getResponseCase());
        });
    }
}
