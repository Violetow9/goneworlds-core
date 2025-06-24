package com.goneworlds.core.common.postloadtask;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;

/**
 * Created by Violetow9 on 11/06/2024
 */

public class PostLoadTaskModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), PostLoadTask.class);
        bind(PostLoadTaskService.class).in(Singleton.class);
    }
}
