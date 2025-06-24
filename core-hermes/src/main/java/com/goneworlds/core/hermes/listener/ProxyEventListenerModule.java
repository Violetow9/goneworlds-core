package com.goneworlds.core.hermes.listener;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;

/**
 * Created by Violetow9 on 21/06/2024
 */

public class ProxyEventListenerModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), Object.class, ProxyEventListener.class);

        Multibinder<PostLoadTask> postLoadTaskMultibinder = Multibinder.newSetBinder(binder(), PostLoadTask.class);
        postLoadTaskMultibinder.addBinding().to(ProxyEventListenerPostLoadTask.class).in(Singleton.class);
    }
}
