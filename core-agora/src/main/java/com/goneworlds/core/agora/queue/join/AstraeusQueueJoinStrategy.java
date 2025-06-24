package com.goneworlds.core.agora.queue.join;

import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.matchmaking.lobby.queue.JoinRequest;
import com.goneworlds.proto.astraeus.matchmaking.lobby.queue.JoinResponse;
import com.goneworlds.proto.astraeus.matchmaking.lobby.queue.QueueServiceGrpc;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 14/12/2024
 */

public class AstraeusQueueJoinStrategy implements QueueJoinStrategy {
    private final GrpcService grpcService;
    private final QueueServiceGrpc.QueueServiceBlockingStub queueServiceBlockingStub;
    private final QueueJoinResultMapper queueJoinResultMapper;

    @Inject
    public AstraeusQueueJoinStrategy(
            GrpcService grpcService,
            QueueServiceGrpc.QueueServiceBlockingStub queueServiceBlockingStub,
            QueueJoinResultMapper queueJoinResultMapper
    ) {
        this.grpcService = grpcService;
        this.queueServiceBlockingStub = queueServiceBlockingStub;
        this.queueJoinResultMapper = queueJoinResultMapper;
    }

    @Override
    public @NotNull CompletableFuture<QueueJoinResult> queueJoin(@NotNull UUID playerId) {
        JoinRequest request = JoinRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .build();

        return this.grpcService.run(() -> {
            JoinResponse response = this.queueServiceBlockingStub.join(request);
            return this.queueJoinResultMapper.fromProto(response);
        });
    }
}
