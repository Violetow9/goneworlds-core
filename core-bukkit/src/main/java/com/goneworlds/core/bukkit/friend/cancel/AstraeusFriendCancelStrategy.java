package com.goneworlds.core.bukkit.friend.cancel;

import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.player.friend.CancelRequest;
import com.goneworlds.proto.astraeus.player.friend.CancelResponse;
import com.goneworlds.proto.astraeus.player.friend.FriendServiceGrpc;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 17/09/2025
 */

public class AstraeusFriendCancelStrategy implements FriendCancelStrategy {
    private final GrpcService grpcService;
    private final FriendServiceGrpc.FriendServiceBlockingStub blockingStub;

    @Inject
    public AstraeusFriendCancelStrategy(
            GrpcService grpcService,
            FriendServiceGrpc.FriendServiceBlockingStub blockingStub
    ) {
        this.grpcService = grpcService;
        this.blockingStub = blockingStub;
    }

    @Override
    public @NotNull CompletableFuture<CancelResponse> decline(@NotNull UUID playerId, @NotNull String targetName) {
        CancelRequest request = CancelRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .setTargetName(targetName)
                .build();
        return this.grpcService.run(() -> this.blockingStub.cancel(request));
    }
}
