package com.goneworlds.core.bukkit.friend.decline;

import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.player.friend.DeclineRequest;
import com.goneworlds.proto.astraeus.player.friend.DeclineResponse;
import com.goneworlds.proto.astraeus.player.friend.FriendServiceGrpc;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 17/09/2025
 */

public class AstraeusFriendDeclineStrategy implements FriendDeclineStrategy {
    private final GrpcService grpcService;
    private final FriendServiceGrpc.FriendServiceBlockingStub blockingStub;

    @Inject
    public AstraeusFriendDeclineStrategy(
            GrpcService grpcService,
            FriendServiceGrpc.FriendServiceBlockingStub blockingStub
    ) {
        this.grpcService = grpcService;
        this.blockingStub = blockingStub;
    }

    @Override
    public @NotNull CompletableFuture<DeclineResponse> decline(@NotNull UUID playerId, @NotNull String targetName) {
        DeclineRequest request = DeclineRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .setTargetName(targetName)
                .build();
        return this.grpcService.run(() -> this.blockingStub.decline(request));
    }
}
