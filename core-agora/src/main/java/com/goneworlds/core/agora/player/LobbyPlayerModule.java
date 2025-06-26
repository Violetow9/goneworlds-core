package com.goneworlds.core.agora.player;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 12/24/24
 */

public class LobbyPlayerModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(LobbyPlayerJoinHotbarAdapter.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(LobbyPlayerEventListener.class)
                .in(Singleton.class);
    }
}
