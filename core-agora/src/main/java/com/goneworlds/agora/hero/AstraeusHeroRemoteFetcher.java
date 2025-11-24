package com.goneworlds.agora.hero;

import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.hero.HeroServiceGrpc;
import com.goneworlds.proto.hero.ListHeroesRequest;
import com.goneworlds.proto.hero.ListHeroesResponse;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 06/01/2025
 */

public class AstraeusHeroRemoteFetcher implements HeroRemoteFetcher {
    private final GrpcService grpcService;
    private final HeroServiceGrpc.HeroServiceBlockingStub heroServiceBlockingStub;
    private final HeroMapper heroMapper;

    @Inject
    public AstraeusHeroRemoteFetcher(
            GrpcService grpcService,
            HeroServiceGrpc.HeroServiceBlockingStub heroServiceBlockingStub,
            HeroMapper heroMapper
    ) {
        this.grpcService = grpcService;
        this.heroServiceBlockingStub = heroServiceBlockingStub;
        this.heroMapper = heroMapper;
    }

    @Override
    public @NotNull CompletableFuture<List<Hero>> fetchHeroes() {
        return this.grpcService.run(() -> {
            ListHeroesResponse response = this.heroServiceBlockingStub.listHeroes(ListHeroesRequest.newBuilder().build());
            return response.getHeroesList().stream().map(this.heroMapper::fromProto).toList();
        });
    }
}
