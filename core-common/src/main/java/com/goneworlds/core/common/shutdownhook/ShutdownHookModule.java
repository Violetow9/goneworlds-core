package com.goneworlds.core.common.shutdownhook;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;

/**
 * Created by Violetow9 on 11/06/2024
 */

public class ShutdownHookModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), ShutdownHook.class);
        
        bind(ShutdownHookService.class)
                .in(Singleton.class);
    }
}
