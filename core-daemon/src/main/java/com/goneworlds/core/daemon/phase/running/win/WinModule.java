package com.goneworlds.core.daemon.phase.running.win;

import com.goneworlds.core.daemon.phase.running.RunningBinding;
import com.goneworlds.core.daemon.phase.running.elimination.EliminationObserver;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 05/09/2024
 */

public class WinModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(WinService.class).
                in(Singleton.class);

        Multibinder.newSetBinder(binder(), EliminationObserver.class)
                .addBinding()
                .to(WinCheckEliminationObserver.class)
                .in(Singleton.class);

        Multibinder<Listener> listenerMultibinder = Multibinder.newSetBinder(
                binder(),
                Listener.class,
                RunningBinding.class
        );
        listenerMultibinder.addBinding()
                .to(ChangePhaseWinListener.class)
                .in(Singleton.class);
        listenerMultibinder.addBinding()
                .to(MessageWinListener.class)
                .in(Singleton.class);
    }
}
