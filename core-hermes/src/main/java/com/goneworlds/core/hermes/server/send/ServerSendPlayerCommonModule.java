package com.goneworlds.core.hermes.server.send;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 05/01/2025
 */

public class ServerSendPlayerCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(ServerSendPlayerService.class).in(Singleton.class);
    }
}
