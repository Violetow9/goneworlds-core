package com.goneworlds.core.daemon.phase;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.goneworlds.core.daemon.phase.ending.EndingCommonModule;
import com.goneworlds.core.daemon.phase.idling.IdlingCommonModule;
import com.goneworlds.core.daemon.phase.running.RunningCommonModule;
import com.goneworlds.core.daemon.phase.starting.StartingCommonModule;
import com.goneworlds.core.daemon.phase.terminated.TerminatedCommonModule;
import com.goneworlds.core.daemon.phase.waiting.WaitingCommonModule;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 24/01/2025
 */

public class PhaseCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new EndingCommonModule());
        install(new IdlingCommonModule());
        install(new RunningCommonModule());
        install(new StartingCommonModule());
        install(new TerminatedCommonModule());
        install(new WaitingCommonModule());

        bind(PhaseService.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(
                binder(),
                Phase.class,
                PhaseObserver.class
        );

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(ObservablePhaseListener.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), PostLoadTask.class)
                .addBinding()
                .to(PhasePostLoadTask.class)
                .in(Singleton.class);
    }
}
