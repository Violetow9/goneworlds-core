package com.goneworlds.core.daemon.cancel;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 05/01/2025
 */

public class CancelCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(CancelService.class)
                .in(Singleton.class);
    }
}
