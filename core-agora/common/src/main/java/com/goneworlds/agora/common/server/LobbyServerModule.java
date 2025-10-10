package com.goneworlds.agora.common.server;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;

/**
 * Created by Violetow9 on 01/12/2024
 */

public class LobbyServerModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), PostLoadTask.class)
                .addBinding()
                .to(LobbyServerLoadTask.class)
                .in(Singleton.class);
    }
}
