package com.goneworlds.agora.common.scoreboard;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 10/01/2025
 */

public class LobbyScoreboardModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(LobbyScoreboardAdapter.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(LobbyScoreboardEventListener.class)
                .in(Singleton.class);
    }
}
