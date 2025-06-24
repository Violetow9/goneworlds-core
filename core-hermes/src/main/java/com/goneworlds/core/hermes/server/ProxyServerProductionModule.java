package com.goneworlds.core.hermes.server;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.goneworlds.core.hermes.server.fallback.FallbackServerProductionModule;
import com.goneworlds.core.hermes.server.ping.ServerPingProductionModule;
import com.goneworlds.core.hermes.server.playercount.GlobalPlayerCountProductionModule;
import com.goneworlds.core.hermes.server.send.ServerSendPlayerProductionModule;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;

/**
 * Created by Violetow9 on 12/24/24
 */

public class ProxyServerProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new ServerPingProductionModule());
        install(new FallbackServerProductionModule());
        install(new GlobalPlayerCountProductionModule());
        install(new ServerSendPlayerProductionModule());

        bind(ProxyServerLoadedTask.class).in(Singleton.class);

        Multibinder<PostLoadTask> postLoadTasks = Multibinder.newSetBinder(binder(), PostLoadTask.class);
        postLoadTasks.addBinding().to(ProxyServerLoadedTask.class).in(Singleton.class);
    }
}
