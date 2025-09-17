package com.goneworlds.core.bukkit.group.chat;

import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.group.GroupServiceGrpc;
import com.goneworlds.proto.astraeus.group.SendChatRequest;
import com.goneworlds.proto.astraeus.group.SendChatResponse;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 1/14/25
 */

public class AstraeusGroupChatStrategy implements GroupChatStrategy {
    private final GrpcService grpcService;
    private final GroupServiceGrpc.GroupServiceBlockingStub blockingStub;

    @Inject
    public AstraeusGroupChatStrategy(
            GrpcService grpcService,
            GroupServiceGrpc.GroupServiceBlockingStub blockingStub
    ) {
        this.grpcService = grpcService;
        this.blockingStub = blockingStub;
    }

    @Override
    public @NotNull CompletableFuture<SendChatResponse> chat(@NotNull UUID playerId, @NotNull String message) {
        SendChatRequest request = SendChatRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .setMessage(message)
                .build();

        return this.grpcService.run(() -> this.blockingStub.sendChat(request));
    }
}
