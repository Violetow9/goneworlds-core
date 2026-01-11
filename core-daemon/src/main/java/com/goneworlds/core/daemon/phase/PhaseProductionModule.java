package com.goneworlds.core.daemon.phase;

import com.goneworlds.core.daemon.phase.ending.EndingProductionModule;
import com.google.inject.AbstractModule;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 10/01/2026
 */

public class PhaseProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new EndingProductionModule());

        Multibinder<Listener> listenerMultibinder = Multibinder.newSetBinder(binder(), Listener.class);
        listenerMultibinder.addBinding().to(AstraeusPhaseListener.class);
    }
}
