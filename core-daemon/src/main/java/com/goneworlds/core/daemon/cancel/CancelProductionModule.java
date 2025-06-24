package com.goneworlds.core.daemon.cancel;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 05/01/2025
 */

public class CancelProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(AstraeusCancelEventListener.class)
                .in(Singleton.class);
    }
}
