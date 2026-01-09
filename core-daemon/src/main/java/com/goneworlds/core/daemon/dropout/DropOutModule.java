package com.goneworlds.core.daemon.dropout;

import com.google.inject.AbstractModule;

/**
 * Created by Violetow9 on 31/01/2025
 */

public class DropOutModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(DropOutService.class);
    }
}
