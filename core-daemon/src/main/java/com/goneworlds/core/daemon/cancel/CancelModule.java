package com.goneworlds.core.daemon.cancel;

import com.goneworlds.core.common.CoreEnvironment;
import com.google.inject.AbstractModule;
import com.google.inject.multibindings.Multibinder;
import lombok.RequiredArgsConstructor;

/**
 * Created by Violetow9 on 05/01/2025
 */

@RequiredArgsConstructor
public class CancelModule extends AbstractModule {
    private final CoreEnvironment environment;

    @Override
    protected void configure() {
        bind(CancelService.class);

        Multibinder<CancelObserver> cancelObserverMultibinder = Multibinder.newSetBinder(binder(), CancelObserver.class);

        if (this.environment.isProd()) {
            cancelObserverMultibinder.addBinding().to(AstraeusCancelObserver.class);
        }
    }
}
