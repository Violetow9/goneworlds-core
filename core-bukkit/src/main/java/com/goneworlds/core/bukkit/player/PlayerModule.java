package com.goneworlds.core.bukkit.player;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 12/24/24
 */

public class PlayerModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new PlayerPendingModule());

        bind(PlayerProfileRepository.class)
                .to(InMemoryPlayerProfileRepository.class)
                .in(Singleton.class);

        bind(PlayerProfileFetcher.class)
                .to(AstraeusPlayerProfileFetcher.class)
                .in(Singleton.class);

        bind(PlayerService.class)
                .in(Singleton.class);

        bind(PlayerAdapter.class)
                .in(Singleton.class);
    }
}
