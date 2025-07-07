package com.goneworlds.core.agora.heroselection.join;

import com.goneworlds.core.agora.heroselection.HeroSelection;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.HeroSelectionServiceGrpc;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.JoinRequest;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.JoinResponse;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class AstraeusHeroSelectionJoinStrategy implements HeroSelectionJoinStrategy {
    private static final Logger LOGGER = LoggerFactory.getLogger(AstraeusHeroSelectionJoinStrategy.class);

    private final GrpcService grpcService;
    private final HeroSelectionJoinMapper heroSelectionJoinMapper;
    private final HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub stub;

    @Inject
    public AstraeusHeroSelectionJoinStrategy(
            GrpcService grpcService,
            HeroSelectionJoinMapper heroSelectionJoinMapper,
            HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub stub
    ) {
        this.grpcService = grpcService;
        this.heroSelectionJoinMapper = heroSelectionJoinMapper;
        this.stub = stub;
    }

    @Override
    public @NotNull CompletableFuture<HeroSelection> join(@NotNull UUID playerId) {
        JoinRequest request = JoinRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .build();

        return this.grpcService.run(() -> this.stub.join(request))
                .thenApply(joinResponse -> {
                    JoinResponse.ResponseCase responseCase = joinResponse.getResponseCase();
                    return switch (responseCase) {
                        case RESPONSE_NOT_SET -> throw new IllegalStateException("Response not set in JoinResponse");
                        case NOT_GROUP_LEADER -> throw new HeroSelectionJoinNotLeaderException();
                        case JOINED -> {
                            LOGGER.info("LeaderId: {}", joinResponse.getJoined().getLeaderId());
                            yield this.heroSelectionJoinMapper.fromProto(playerId, joinResponse.getJoined());
                        }
                        default -> throw new IllegalStateException("Unexpected response case: " + responseCase);
                    };
                });
    }
}
