package com.goneworlds.agora.heroselection.leave;

import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.heroselection.HeroSelectionLeaveRequest;
import com.goneworlds.proto.heroselection.HeroSelectionServiceGrpc;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

@Singleton
public class AstraeusLeaveStrategy implements LeaveStrategy {
    private static final Logger LOGGER = LoggerFactory.getLogger(AstraeusLeaveStrategy.class);

    private final GrpcService grpcService;
    private final HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub blockingStub;

    @Inject
    public AstraeusLeaveStrategy(
            GrpcService grpcService,
            HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub blockingStub
    ) {
        this.grpcService = grpcService;
        this.blockingStub = blockingStub;
    }

    @Override
    public @NotNull CompletableFuture<Void> leaveHeroSelection(@NotNull UUID playerId) {
        return this.grpcService.run(() -> this.blockingStub.heroSelectionLeave(HeroSelectionLeaveRequest.newBuilder()
                        .setPlayerId(playerId.toString())
                        .build()))
                .orTimeout(10, TimeUnit.SECONDS)
                .thenAcceptAsync(response -> {
                    if (!response.hasSuccess()) {
                        LOGGER.error("Received invalid response when player {} tried to leave hero selection",
                                playerId
                        );
                        throw new IllegalStateException("Invalid response from hero selection service");
                    }
                })
                .exceptionallyAsync(throwable -> {
                    LOGGER.error("Failed to leave hero selection for player {}", playerId, throwable);
                    throw new IllegalStateException(throwable);
                });
    }
}
