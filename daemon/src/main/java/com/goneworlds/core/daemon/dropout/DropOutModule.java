package com.goneworlds.core.daemon.dropout;

import com.google.inject.AbstractModule;
import com.google.inject.multibindings.Multibinder;

/**
 * Created by Violetow9 on 31/01/2025
 */

public class DropOutModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(DropOutStrategy.class).to(BukkitDropOutStrategy.class);
        bind(DropOutService.class);

        Multibinder<DropOutFilter> dropOutFilterMultibinder = Multibinder.newSetBinder(binder(), DropOutFilter.class);
        dropOutFilterMultibinder.addBinding().to(KitDropOutFilter.class);

        bind(DropOutFilter.class).to(CompositeDropOutFilter.class);
    }
}
