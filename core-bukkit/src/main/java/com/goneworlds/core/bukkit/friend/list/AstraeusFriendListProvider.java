package com.goneworlds.core.bukkit.friend.list;

import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.player.friend.FriendServiceGrpc;
import com.goneworlds.proto.astraeus.player.friend.ListFriendshipsRequest;
import com.goneworlds.proto.astraeus.player.friend.ListFriendshipsResponse;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 14/09/2025
 */

public class AstraeusFriendListProvider implements FriendListProvider {
    private final GrpcService grpcService;
    private final FriendServiceGrpc.FriendServiceBlockingStub friendServiceBlockingStub;
    private final FriendListMapper friendListMapper;

    @Inject
    public AstraeusFriendListProvider(
            GrpcService grpcService,
            FriendServiceGrpc.FriendServiceBlockingStub friendServiceBlockingStub,
            FriendListMapper friendListMapper
    ) {
        this.grpcService = grpcService;
        this.friendServiceBlockingStub = friendServiceBlockingStub;
        this.friendListMapper = friendListMapper;
    }

    @Override
    public @NotNull CompletableFuture<FriendList> fetchFriendList(@NotNull UUID playerId) {
        ListFriendshipsRequest request = ListFriendshipsRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .build();

        return this.grpcService.run(() -> {
            ListFriendshipsResponse response = this.friendServiceBlockingStub.listFriendships(request);
            return switch (response.getResponseCase()) {
                case SUCCESS -> this.friendListMapper.fromProto(response.getSuccess().getPlayersList());
                case INTERNAL_ERROR ->
                        throw new IllegalStateException("Internal error occurred while fetching friend list for player " + playerId);
                case RESPONSE_NOT_SET ->
                        throw new IllegalStateException("No response set when fetching friend list for player " + playerId);
            };
        });
    }
}
