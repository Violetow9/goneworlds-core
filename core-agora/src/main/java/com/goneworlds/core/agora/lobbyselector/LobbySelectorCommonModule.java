package com.goneworlds.core.agora.lobbyselector;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 (Paquito) on 10/05/2024
 */

public class LobbySelectorCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(LobbySelectorRepository.class).to(InMemoryLobbySelectorRepository.class).in(Singleton.class);
        bind(LobbySelectorService.class).in(Singleton.class);
        bind(LobbySelectorMenuAdapter.class).in(Singleton.class);
        bind(LobbySelectorHotbarButtonAdapter.class).in(Singleton.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(LobbySelectorJoinListener.class)
                .in(Singleton.class);
    }
}
