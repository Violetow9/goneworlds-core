package com.goneworlds.core.bukkit.hotbar;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 (Paquito) on 5/6/24
 */

public class HotbarModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(HotbarRepository.class)
                .in(Singleton.class);
        bind(HotbarService.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(HotbarEventListener.class)
                .in(Singleton.class);
    }
}
