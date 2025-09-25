package com.goneworlds.core.bukkit.player;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 7/1/25
 */

public class PlayerPendingModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(PlayerPendingService.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(PlayerPendingEventListener.class)
                .in(Singleton.class);
    }
}
