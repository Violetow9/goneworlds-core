package com.goneworlds.core.daemon.passive;

import com.google.inject.AbstractModule;

public class PassiveModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(PassiveService.class);
    }
}
