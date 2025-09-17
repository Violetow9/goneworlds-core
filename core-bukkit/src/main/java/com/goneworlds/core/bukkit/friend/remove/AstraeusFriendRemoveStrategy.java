package com.goneworlds.core.bukkit.friend.remove;

import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.player.friend.FriendServiceGrpc;
import com.goneworlds.proto.astraeus.player.friend.RemoveRequest;
import com.goneworlds.proto.astraeus.player.friend.RemoveResponse;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 17/09/2025
 */

public class AstraeusFriendRemoveStrategy implements FriendRemoveStrategy {
    private final GrpcService grpcService;
    private final FriendServiceGrpc.FriendServiceBlockingStub blockingStub;

    @Inject
    public AstraeusFriendRemoveStrategy(
            GrpcService grpcService,
            FriendServiceGrpc.FriendServiceBlockingStub blockingStub
    ) {
        this.grpcService = grpcService;
        this.blockingStub = blockingStub;
    }

    @Override
    public @NotNull CompletableFuture<RemoveResponse> remove(@NotNull UUID playerId, @NotNull String targetName) {
        RemoveRequest request = RemoveRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .setTargetName(targetName)
                .build();
        return this.grpcService.run(() -> this.blockingStub.remove(request));
    }
}
