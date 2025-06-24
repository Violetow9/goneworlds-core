package com.goneworlds.core.daemon.phase.waiting;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 2/5/25
 */

public class WaitingProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), Listener.class, WaitingBinding.class)
                .addBinding()
                .to(AstraeusWaitingPhaseListener.class)
                .in(Singleton.class);
    }
}
