package com.goneworlds.core.bukkit.player;

import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.player.GetByIdRequest;
import com.goneworlds.proto.player.PlayerServiceGrpc;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 11/4/25
 */

@Singleton
public class AstraeusPlayerProfileFetcher implements PlayerProfileFetcher {
    private final GrpcService grpcService;
    private final PlayerServiceGrpc.PlayerServiceBlockingStub blockingStub;

    @Inject
    public AstraeusPlayerProfileFetcher(
            GrpcService grpcService,
            PlayerServiceGrpc.PlayerServiceBlockingStub blockingStub
    ) {
        this.grpcService = grpcService;
        this.blockingStub = blockingStub;
    }

    @Override
    public @NotNull CompletableFuture<PlayerProfile> fetchById(@NotNull UUID playerId) {
        return this.grpcService.run(() -> {
            GetByIdRequest request = GetByIdRequest.newBuilder()
                    .setPlayerId(playerId.toString())
                    .build();
            return this.blockingStub.getById(request);
        }).thenApplyAsync(response -> {
            com.goneworlds.proto.player.PlayerProfile profile = response.getPlayerProfile();
            PlayerProfileName name = new PlayerProfileName(
                    profile.getName().getRealName(),
                    profile.getName().getDisplayName()
            );
            Role role = Role.fromSlug(profile.getRole()).orElse(Role.PLAYER);
            Rank rank = Rank.fromSlug(profile.getRank()).orElse(Rank.NONE);

            return new PlayerProfile(
                    playerId,
                    name,
                    role,
                    rank
            );
        });
    }
}
