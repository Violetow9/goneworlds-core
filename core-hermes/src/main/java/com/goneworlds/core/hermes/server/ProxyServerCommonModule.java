package com.goneworlds.core.hermes.server;

import com.goneworlds.core.hermes.server.fallback.FallbackServerCommonModule;
import com.goneworlds.core.hermes.server.ping.ServerPingCommonModule;
import com.goneworlds.core.hermes.server.playercount.GlobalPlayerCountCommonModule;
import com.google.inject.AbstractModule;

/**
 * Created by Violetow9 on 12/01/2025
 */

public class ProxyServerCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new FallbackServerCommonModule());
        install(new GlobalPlayerCountCommonModule());
        install(new ServerPingCommonModule());
    }
}
