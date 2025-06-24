package com.goneworlds.core.daemon.phase.running.eliminated;

import com.goneworlds.core.daemon.phase.running.RunningBinding;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 31/01/2025
 */

public class EliminatedModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(EliminatedRepository.class)
                .in(Singleton.class);
        bind(EliminatedService.class)
                .in(Singleton.class);

        Multibinder<Listener> listenerMultibinder = Multibinder.newSetBinder(
                binder(),
                Listener.class,
                RunningBinding.class
        );
        listenerMultibinder.addBinding()
                .to(EliminatedListener.class)
                .in(Singleton.class);
    }
}
