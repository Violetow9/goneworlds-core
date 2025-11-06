package com.goneworlds.core.agora.lobbyselector.join;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class LobbySelectorJoinModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(LobbySelectorJoinEventListener.class)
                .in(Singleton.class);
    }
}
