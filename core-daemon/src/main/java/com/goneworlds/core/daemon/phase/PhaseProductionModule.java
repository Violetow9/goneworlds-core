package com.goneworlds.core.daemon.phase;

import com.goneworlds.core.daemon.phase.ending.EndingProductionModule;
import com.goneworlds.core.daemon.phase.idling.IdlingProductionModule;
import com.goneworlds.core.daemon.phase.running.RunningProductionModule;
import com.goneworlds.core.daemon.phase.waiting.WaitingProductionModule;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 12/01/2025
 */

public class PhaseProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(PhaseMapper.class).in(Singleton.class);

        install(new EndingProductionModule());
        install(new IdlingProductionModule());
        install(new RunningProductionModule());
        install(new WaitingProductionModule());

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(AstraeusPhaseListener.class)
                .in(Singleton.class);
    }
}
