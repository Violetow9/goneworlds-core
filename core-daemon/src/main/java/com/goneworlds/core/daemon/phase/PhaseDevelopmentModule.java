package com.goneworlds.core.daemon.phase;

import com.goneworlds.core.daemon.phase.ending.EndingDevelopmentModule;
import com.google.inject.AbstractModule;

/**
 * Created by Violetow9 on 10/01/2026
 */

public class PhaseDevelopmentModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new EndingDevelopmentModule());
    }
}
