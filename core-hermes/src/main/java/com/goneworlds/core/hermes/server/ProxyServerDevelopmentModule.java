package com.goneworlds.core.hermes.server;

import com.goneworlds.core.hermes.server.fallback.FallbackServerDevelopmentModule;
import com.goneworlds.core.hermes.server.ping.ServerPingDevelopmentModule;
import com.goneworlds.core.hermes.server.send.ServerSendPlayerCommonModule;
import com.google.inject.AbstractModule;

/**
 * Created by Violetow9 on 05/01/2025
 */

public class ProxyServerDevelopmentModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new ServerPingDevelopmentModule());
        install(new FallbackServerDevelopmentModule());
        install(new ServerSendPlayerCommonModule());
    }
}
