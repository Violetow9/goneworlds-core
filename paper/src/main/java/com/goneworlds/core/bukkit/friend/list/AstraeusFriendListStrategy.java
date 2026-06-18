package com.goneworlds.core.bukkit.friend.list;

import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.player.friend.FriendListRequest;
import com.goneworlds.proto.astraeus.player.friend.FriendServiceGrpc;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

@Singleton
public class AstraeusFriendListStrategy implements FriendListStrategy {
    private static final Logger LOGGER = LoggerFactory.getLogger(AstraeusFriendListStrategy.class);

    private final GrpcService grpcService;
    private final FriendServiceGrpc.FriendServiceBlockingStub blockingStub;
    private final FriendListMapper friendListMapper;

    @Inject
    public AstraeusFriendListStrategy(
            GrpcService grpcService,
            FriendServiceGrpc.FriendServiceBlockingStub blockingStub,
            FriendListMapper friendListMapper
    ) {
        this.grpcService = grpcService;
        this.blockingStub = blockingStub;
        this.friendListMapper = friendListMapper;
    }

    @Override
    public @NotNull CompletableFuture<FriendList> getFriendList(@NotNull UUID playerId) {
        FriendListRequest request = FriendListRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .build();

        return this.grpcService.run(() -> this.blockingStub.friendList(request))
                .orTimeout(10, TimeUnit.SECONDS)
                .thenApplyAsync(response -> switch (response.getResponseCase()) {
                    case SUCCESS -> this.friendListMapper.fromProto(response.getSuccess().getPlayersList());
                    case RESPONSE_NOT_SET -> {
                        LOGGER.error(
                                "Received a RESPONSE_NOT_SET while player {} was trying to list their friends",
                                playerId
                        );
                        throw new IllegalStateException("Invalid response from friend service");
                    }
                })
                .exceptionally(throwable -> {
                    LOGGER.error(
                            "An error occurred while player {} was trying to list their friends",
                            playerId,
                            throwable
                    );
                    throw new IllegalStateException("Failed to retrieve friend list", throwable);
                });
    }
}
