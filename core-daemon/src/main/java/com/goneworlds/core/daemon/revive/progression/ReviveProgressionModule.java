package com.goneworlds.core.daemon.revive.progression;

import com.google.inject.AbstractModule;

public class ReviveProgressionModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(ReviveProgressionService.class);
        bind(ReviveProgressionTask.class);
    }
}
