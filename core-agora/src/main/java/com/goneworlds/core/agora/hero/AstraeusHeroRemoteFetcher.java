package com.goneworlds.core.agora.hero;

import com.goneworlds.proto.astraeus.hero.HeroServiceGrpc;
import com.goneworlds.proto.astraeus.hero.ListHeroesRequest;
import com.goneworlds.proto.astraeus.hero.ListHeroesResponse;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 06/01/2025
 */

public class AstraeusHeroRemoteFetcher implements HeroRemoteFetcher {
    private final HeroServiceGrpc.HeroServiceBlockingStub heroServiceBlockingStub;
    private final HeroMapper heroMapper;

    @Inject
    public AstraeusHeroRemoteFetcher(HeroServiceGrpc.HeroServiceBlockingStub heroServiceBlockingStub,
                                     HeroMapper heroMapper) {
        this.heroServiceBlockingStub = heroServiceBlockingStub;
        this.heroMapper = heroMapper;
    }

    @Override
    public @NotNull CompletableFuture<List<Hero>> fetchHeroes() {
        return CompletableFuture.supplyAsync(() -> {
            ListHeroesRequest request = ListHeroesRequest.newBuilder().build();
            ListHeroesResponse response = this.heroServiceBlockingStub.listHeroes(request);
            List<Hero> heroes = new ArrayList<>();

            for (ListHeroesResponse.Hero protoHero : response.getHeroesList()) {
                Hero hero = this.heroMapper.fromProto(protoHero);
                heroes.add(hero);
            }
            return heroes;
        });
    }
}
