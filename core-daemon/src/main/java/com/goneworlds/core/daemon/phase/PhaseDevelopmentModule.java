package com.goneworlds.core.daemon.phase;

import com.goneworlds.core.daemon.phase.idling.IdlingDevelopmentModule;
import com.google.inject.AbstractModule;

/**
 * Created by Violetow9 on 21/05/2025
 */

public class PhaseDevelopmentModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new IdlingDevelopmentModule());
    }
}
