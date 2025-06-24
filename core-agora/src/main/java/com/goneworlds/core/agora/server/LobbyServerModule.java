package com.goneworlds.core.agora.server;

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
        Multibinder<PostLoadTask> postLoadTasks = Multibinder.newSetBinder(binder(), PostLoadTask.class);
        postLoadTasks.addBinding().to(LobbyServerLoadTask.class).in(Singleton.class);
    }
}
