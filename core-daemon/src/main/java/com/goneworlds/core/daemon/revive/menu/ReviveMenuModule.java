package com.goneworlds.core.daemon.revive.menu;

import com.goneworlds.core.daemon.elimination.EliminationObserver;
import com.goneworlds.core.daemon.phase.running.RunningBinding;
import com.goneworlds.core.daemon.revive.ReviveObserver;
import com.goneworlds.core.daemon.revive.area.ReviveAreaObserver;
import com.google.inject.AbstractModule;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

public class ReviveMenuModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(ReviveMenuEntryRepository.class);
        bind(ReviveMenuService.class);

        Multibinder.newSetBinder(binder(), ReviveAreaObserver.class)
                .addBinding()
                .to(ReviveMenuAreaObserver.class);

        Multibinder.newSetBinder(binder(), ReviveObserver.class)
                .addBinding()
                .to(ReviveMenuReviveObserver.class);

        Multibinder.newSetBinder(binder(), EliminationObserver.class)
                .addBinding()
                .to(ReviveMenuEliminationObserver.class);

        Multibinder.newSetBinder(binder(), Listener.class, RunningBinding.class)
                .addBinding()
                .to(ReviveMenuListener.class);
    }
}
