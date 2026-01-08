package com.goneworlds.core.common.serialization;

import com.google.inject.AbstractModule;
import com.google.inject.multibindings.Multibinder;

/**
 * Created by Violetow9 (Paquito) on 31/03/2024
 */

public class GsonSerializationModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), GsonSerializer.class);
        bind(GsonSerializationService.class);
    }
}
