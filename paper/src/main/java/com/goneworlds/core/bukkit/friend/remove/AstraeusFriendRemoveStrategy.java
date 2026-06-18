package com.goneworlds.core.bukkit.friend.remove;

import com.goneworlds.core.bukkit.friend.CantDoThatFriendMessage;
import com.goneworlds.core.bukkit.friend.FriendMessage;
import com.goneworlds.core.bukkit.friend.InternalErrorFriendMessage;
import com.goneworlds.core.bukkit.friend.TargetNotFriendMessage;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.player.friend.FriendRemoveRequest;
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
public class AstraeusFriendRemoveStrategy implements FriendRemoveStrategy {
    private static final Logger LOGGER = LoggerFactory.getLogger(AstraeusFriendRemoveStrategy.class);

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
    public @NotNull CompletableFuture<FriendMessage> removeFriend(@NotNull UUID playerId, @NotNull String targetName) {
        FriendRemoveRequest request = FriendRemoveRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .setTargetName(targetName)
                .build();

        return this.grpcService.run(() -> this.blockingStub.friendRemove(request))
                .orTimeout(10, TimeUnit.SECONDS)
                .thenApplyAsync(response -> switch (response.getResponseCase()) {
                    case SUCCESS -> new FriendRemoveSuccessMessage(targetName);
                    case ERROR -> switch (response.getError().getErrorCase()) {
                        case IS_NOT_FRIEND -> new TargetNotFriendMessage(targetName);
                        case CANNOT_REMOVE_SELF -> new CantDoThatFriendMessage();
                        case ERROR_NOT_SET -> new InternalErrorFriendMessage();
                    };
                    case RESPONSE_NOT_SET -> {
                        LOGGER.error(
                                "An error occurred while player {} was trying to remove friend {}: response not set",
                                playerId,
                                targetName
                        );
                        yield new InternalErrorFriendMessage();
                    }
                })
                .exceptionally(throwable -> {
                    LOGGER.error(
                            "An error occurred while player {} was trying to remove friend {}",
                            playerId,
                            targetName,
                            throwable
                    );
                    return new InternalErrorFriendMessage();
                });
    }
}
