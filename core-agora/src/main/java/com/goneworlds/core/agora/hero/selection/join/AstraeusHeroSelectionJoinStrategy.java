package com.goneworlds.core.agora.hero.selection.join;

import com.goneworlds.core.agora.hero.selection.HeroSelection;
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
    private final HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub heroSelectionServiceBlockingStub;
    private final HeroSelectionJoinResultMapper heroSelectionJoinResultMapper;

    @Inject
    public AstraeusHeroSelectionJoinStrategy(
            GrpcService grpcService,
            HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub heroSelectionServiceBlockingStub,
            HeroSelectionJoinResultMapper heroSelectionJoinResultMapper
    ) {
        this.grpcService = grpcService;
        this.heroSelectionServiceBlockingStub = heroSelectionServiceBlockingStub;
        this.heroSelectionJoinResultMapper = heroSelectionJoinResultMapper;
    }

    @Override
    public @NotNull CompletableFuture<HeroSelection> join(@NotNull UUID playerId) {
        JoinRequest request = JoinRequest.newBuilder()
                .setPlayerId(playerId.toString())
                .build();

        return this.grpcService.run(() -> {
            JoinResponse response = this.heroSelectionServiceBlockingStub.join(request);
            switch (response.getResponseCase()) {
                case JOINED -> {

                }
                case NOT_GROUP_LEADER -> {
                    
                }
                case RESPONSE_NOT_SET -> {
                    throw new IllegalStateException("Response case is not set in JoinResponse");
                }
            }

            return this.heroSelectionJoinResultMapper
                    .fromProto(response.getResponseCase())
                    .orElse(HeroSelectionJoinResult.INTERNAL_ERROR);
        });
    }
}
