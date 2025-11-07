package com.goneworlds.core.bukkit.player;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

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

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(PlayerEventListener.class)
                .in(Singleton.class);
    }
}
