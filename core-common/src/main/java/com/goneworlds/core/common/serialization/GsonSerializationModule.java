package com.goneworlds.core.common.serialization;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;

import java.util.Set;

/**
 * Created by Violetow9 (Paquito) on 31/03/2024
 */

public class GsonSerializationModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), GsonSerializer.class);
        bind(GsonSerializationService.class).asEagerSingleton();
    }

    @Provides
    @Singleton
    public GsonBuilder gsonBuilder() {
        return new GsonBuilder().setPrettyPrinting();
    }

    @Provides
    @Singleton
    public Gson gson(GsonBuilder gsonBuilder, Set<GsonSerializer> serializers) {
        for (GsonSerializer serializer : serializers) {
            gsonBuilder.registerTypeAdapter(serializer.getType(), serializer);
        }

        return gsonBuilder.create();
    }
}
