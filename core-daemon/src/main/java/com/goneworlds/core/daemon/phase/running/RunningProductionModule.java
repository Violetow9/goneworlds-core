package com.goneworlds.core.daemon.phase.running;

import com.goneworlds.core.daemon.phase.running.elimination.EliminationProductionModule;
import com.google.inject.AbstractModule;

/**
 * Created by Violetow9 on 22/06/2024
 */

public class RunningProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new EliminationProductionModule());
    }
}

