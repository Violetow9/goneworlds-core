package com.goneworlds.core.agora.heroselection.join;

import com.goneworlds.core.agora.heroselection.HeroSelection;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.HeroSelectionServiceGrpc;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.JoinRequest;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.JoinResponse;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class AstraeusHeroSelectionJoinStrategy implements HeroSelectionJoinStrategy {
    private final GrpcService grpcService;
    private final HeroSelectionJoinMapper heroSelectionJoinMapper;
    private final HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub stub;
    private final InternalErrorHeroSelectionJoinHandler internalErrorHeroSelectionJoinHandler;
    private final NotGroupLeaderHeroSelectionJoinHandler notGroupLeaderHeroSelectionJoinHandler;

    @Inject
    public AstraeusHeroSelectionJoinStrategy(
            GrpcService grpcService,
            HeroSelectionJoinMapper heroSelectionJoinMapper,
            HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub stub,
            InternalErrorHeroSelectionJoinHandler internalErrorHeroSelectionJoinHandler,
            NotGroupLeaderHeroSelectionJoinHandler notGroupLeaderHeroSelectionJoinHandler
    ) {
        this.grpcService = grpcService;
        this.heroSelectionJoinMapper = heroSelectionJoinMapper;
        this.stub = stub;
        this.internalErrorHeroSelectionJoinHandler = internalErrorHeroSelectionJoinHandler;
        this.notGroupLeaderHeroSelectionJoinHandler = notGroupLeaderHeroSelectionJoinHandler;
    }

    @Override
    public @NotNull CompletableFuture<HeroSelectionJoinHandler> join(@NotNull UUID playerId) {
        JoinRequest request = JoinRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .build();

        return this.grpcService.run(() -> this.stub.join(request))
                .thenApply(joinResponse -> {
                    JoinResponse.ResponseCase responseCase = joinResponse.getResponseCase();
                    return switch (responseCase) {
                        case RESPONSE_NOT_SET -> this.internalErrorHeroSelectionJoinHandler;
                        case NOT_GROUP_LEADER -> this.notGroupLeaderHeroSelectionJoinHandler;
                        case JOINED -> {
                            HeroSelection heroSelection = this.heroSelectionJoinMapper.fromProto(
                                    playerId,
                                    joinResponse.getJoined()
                            );
                            yield new SuccessHeroSelectionJoinHandler(heroSelection);
                        }
                        default -> throw new IllegalStateException("Unexpected response case: " + responseCase);
                    };
                });
    }
}
