package com.goneworlds.core.bukkit.friend.list;

import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.player.friend.FriendServiceGrpc;
import com.goneworlds.proto.astraeus.player.friend.ListFriendsRequest;
import com.goneworlds.proto.astraeus.player.friend.ListFriendsResponse;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 14/09/2025
 */

public class AstraeusFriendListStrategy implements FriendListStrategy {
    private final GrpcService grpcService;
    private final FriendServiceGrpc.FriendServiceBlockingStub blockingStub;

    @Inject
    public AstraeusFriendListStrategy(
            GrpcService grpcService,
            FriendServiceGrpc.FriendServiceBlockingStub blockingStub
    ) {
        this.grpcService = grpcService;
        this.blockingStub = blockingStub;
    }

    @Override
    public @NotNull CompletableFuture<ListFriendsResponse> listFriends(@NotNull UUID playerId) {
        ListFriendsRequest request = ListFriendsRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .build();

        return this.grpcService.run(() -> this.blockingStub.listFriends(request));
    }
}
