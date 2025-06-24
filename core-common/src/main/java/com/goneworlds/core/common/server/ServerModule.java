package com.goneworlds.core.common.server;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import com.google.inject.multibindings.ProvidesIntoSet;

/**
 * Created by Violetow9 (Paquito) on 30/04/2024
 */

public class ServerModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), ServerStateChangeObserver.class);
        bind(ServerService.class).asEagerSingleton();
    }

    @Provides
    @Singleton
    @ServerId
    public String serverId() {
        return System.getenv("SERVER_ID");
    }

    @ProvidesIntoSet
    @Singleton
    public PostLoadTask provideServerStartPostLoadTask(ServerService serverService) {
        return () -> serverService.changeState(ServerState.RUNNING);
    }
}
