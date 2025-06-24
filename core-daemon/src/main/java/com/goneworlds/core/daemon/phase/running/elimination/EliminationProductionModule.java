package com.goneworlds.core.daemon.phase.running.elimination;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;

/**
 * Created by Violetow9 on 31/01/2025
 */

public class EliminationProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), EliminationObserver.class)
                .addBinding()
                .to(AstraeusTeamEliminationObserver.class)
                .in(Singleton.class);
    }
}
