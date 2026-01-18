package com.goneworlds.core.bukkit.player;

import com.goneworlds.core.common.CoreEnvironment;
import com.goneworlds.proto.player.PlayerServiceGrpc;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import lombok.RequiredArgsConstructor;
import org.bukkit.event.Listener;

import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 12/24/24
 */

@RequiredArgsConstructor
public class PlayerModule extends AbstractModule {
    private final CoreEnvironment environment;

    @Override
    protected void configure() {
        install(new PlayerPendingModule());

        bind(PlayerProfileRepository.class).to(InMemoryPlayerProfileRepository.class);
        bind(PlayerService.class);
        bind(PlayerAdapter.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(PlayerEventListener.class);

        if (this.environment.isProd()) {
            bind(PlayerProfileFetcher.class).to(AstraeusPlayerProfileFetcher.class);
            bind(PlayerServiceGrpc.PlayerServiceBlockingStub.class)
                    .toProvider(GrpcPlayerServiceProvider.class)
                    .in(Singleton.class);
        } else {
            bind(PlayerProfileFetcher.class).toInstance(playerId -> CompletableFuture.completedFuture(new PlayerProfile(
                    playerId,
                    new PlayerProfileName("TestPlayer", "TestPlayer"),
                    Role.PLAYER,
                    Rank.NONE
            )));
        }
    }
}
