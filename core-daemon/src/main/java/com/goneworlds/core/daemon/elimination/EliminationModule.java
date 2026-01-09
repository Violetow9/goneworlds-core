package com.goneworlds.core.daemon.elimination;

import com.goneworlds.core.daemon.phase.running.RunningBinding;
import com.google.inject.AbstractModule;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 02/11/2024
 */

public class EliminationModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(EliminationService.class);

        Multibinder.newSetBinder(
                binder(),
                EliminationObserver.class
        );

        Multibinder.newSetBinder(binder(), Listener.class, RunningBinding.class)
                .addBinding()
                .to(EliminationListener.class);

        Multibinder.newSetBinder(binder(), EliminationObserver.class)
                .addBinding()
                .to(AstraeusTeamEliminationObserver.class);
    }
}
