package com.goneworlds.core.daemon.phase.running.dropout;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 31/01/2025
 */

public class DropOutModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(DropOutService.class)
                .in(Singleton.class);
    }
}
