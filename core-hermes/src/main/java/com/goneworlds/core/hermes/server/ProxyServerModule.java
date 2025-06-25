package com.goneworlds.core.hermes.server;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.goneworlds.core.hermes.server.fallback.FallbackServerProxyModule;
import com.goneworlds.core.hermes.server.ping.ServerPingModule;
import com.goneworlds.core.hermes.server.playercount.GlobalPlayerCountModule;
import com.goneworlds.core.hermes.server.send.ServerSendPlayerModule;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;

/**
 * Created by Violetow9 on 6/25/25
 */

public class ProxyServerModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new FallbackServerProxyModule());
        install(new ServerPingModule());
        install(new GlobalPlayerCountModule());
        install(new ServerSendPlayerModule());

        bind(ProxyServerLoadedTask.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), PostLoadTask.class)
                .addBinding()
                .to(ProxyServerLoadedTask.class)
                .in(Singleton.class);
    }
}
