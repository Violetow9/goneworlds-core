package com.goneworlds.core.daemon.revive.progression;

import com.goneworlds.core.daemon.revive.area.ReviveAreaLeaveObserver;
import com.google.inject.AbstractModule;
import com.google.inject.multibindings.Multibinder;

public class ReviveProgressionModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(ReviveProgressionService.class);
        bind(ReviveProgressionTask.class);

        Multibinder.newSetBinder(binder(), ReviveAreaLeaveObserver.class)
                .addBinding()
                .to(ReviveProgressionAreaLeaveObserver.class);

        Multibinder.newSetBinder(binder(), ReviveProgressionObserver.class)
                .addBinding()
                .to(SendMessageReviveProgressionObserver.class);
    }
}
