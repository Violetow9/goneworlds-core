package com.goneworlds.core.bukkit.friend.accept;

import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.player.friend.AcceptRequest;
import com.goneworlds.proto.astraeus.player.friend.AcceptResponse;
import com.goneworlds.proto.astraeus.player.friend.FriendServiceGrpc;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 17/09/2025
 */

public class AstraeusFriendAcceptStrategy implements FriendAcceptStrategy {
    private final GrpcService grpcService;
    private final FriendServiceGrpc.FriendServiceBlockingStub blockingStub;

    @Inject
    public AstraeusFriendAcceptStrategy(
            GrpcService grpcService,
            FriendServiceGrpc.FriendServiceBlockingStub blockingStub
    ) {
        this.grpcService = grpcService;
        this.blockingStub = blockingStub;
    }

    @Override
    public @NotNull CompletableFuture<AcceptResponse> accept(@NotNull UUID playerId, @NotNull String targetName) {
        AcceptRequest request = AcceptRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .setTargetName(targetName)
                .build();
        return this.grpcService.run(() -> this.blockingStub.accept(request));
    }
}
