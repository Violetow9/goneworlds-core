package com.goneworlds.core.daemon.phase;

import com.goneworlds.core.common.CoreEnvironment;
import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.goneworlds.core.daemon.phase.ending.EndingModule;
import com.goneworlds.core.daemon.phase.idling.IdlingModule;
import com.goneworlds.core.daemon.phase.running.RunningModule;
import com.goneworlds.core.daemon.phase.starting.StartingModule;
import com.goneworlds.core.daemon.phase.terminated.TerminatedModule;
import com.goneworlds.core.daemon.phase.waiting.WaitingModule;
import com.google.inject.AbstractModule;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import lombok.RequiredArgsConstructor;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 24/01/2025
 */

@RequiredArgsConstructor
public class PhaseModule extends AbstractModule {
    private final CoreEnvironment environment;

    @Override
    protected void configure() {
        install(new EndingModule(this.environment));
        install(new IdlingModule(this.environment));
        install(new RunningModule());
        install(new StartingModule());
        install(new TerminatedModule());
        install(new WaitingModule());

        bind(PhaseMapper.class);
        bind(PhaseTransitionValidator.class);
        bind(PhaseService.class);

        MapBinder.newMapBinder(
                binder(),
                Phase.class,
                PhaseObserver.class
        );

        Multibinder<Listener> listenerMultibinder = Multibinder.newSetBinder(binder(), Listener.class);
        listenerMultibinder.addBinding().to(ObservablePhaseListener.class);

        Multibinder.newSetBinder(binder(), PostLoadTask.class)
                .addBinding()
                .to(PhasePostLoadTask.class);

        if (this.environment.isProd()) {
            listenerMultibinder.addBinding().to(AstraeusPhaseListener.class);
        }
    }
}
