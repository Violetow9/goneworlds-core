package com.goneworlds.core.agora.heroselection;

import com.goneworlds.core.agora.heroselection.join.HeroSelectionJoinModule;
import com.goneworlds.core.agora.heroselection.leave.HeroSelectionLeaveModule;
import com.goneworlds.core.agora.heroselection.select.SelectHeroModule;
import com.goneworlds.core.common.grpc.GrpcBinding;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.HeroSelectionServiceGrpc;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import io.grpc.Channel;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 06/01/2025
 */

public class HeroSelectionModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(HeroSelectionRepository.class)
                .to(InMemoryHeroSelectionRepository.class)
                .in(Singleton.class);

        install(new HeroSelectionJoinModule());
        install(new HeroSelectionLeaveModule());
        install(new SelectHeroModule());
    }

    @Provides
    @Singleton
    @HeroSelectionBinding
    public ExecutorService provideHeroSelectionExecutor() {
        return Executors.newVirtualThreadPerTaskExecutor();
    }

    @Provides
    @Singleton
    public HeroSelectionServiceGrpc.HeroSelectionServiceBlockingStub provideHeroSelectionServiceBlockingStub(
            Channel channel,
            @GrpcBinding ExecutorService executorService
    ) {
        return HeroSelectionServiceGrpc.newBlockingStub(channel)
                .withDeadlineAfter(10, TimeUnit.SECONDS)
                .withExecutor(executorService);
    }
}
