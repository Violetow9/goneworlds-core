package com.goneworlds.core.daemon.cancel;

import com.google.inject.AbstractModule;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 09/01/2026
 */

public class CancelProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(AstraeusCancelEventListener.class);
    }
}
