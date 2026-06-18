package com.goneworlds.core.daemon.revive.area;

import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.goneworlds.core.daemon.revive.area.scan.ReviveAreaScanModule;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;

public class ReviveAreaModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new ReviveAreaScanModule());

        Multibinder<ReviveAreaObserver> reviveAreaObserverMultibinder = Multibinder.newSetBinder(binder(), ReviveAreaObserver.class);
        reviveAreaObserverMultibinder.addBinding().to(SendMessageReviveAreaObserver.class);
    }

    @Provides
    @Singleton
    public ReviveAreaRepository provideReviveAreas(
            Plugin plugin,
            GsonSerializationService gsonSerializationService
    ) throws IOException {
        try (FileReader fileReader = new FileReader(new File(plugin.getDataFolder(), "revive_areas.json"))) {
            ReviveArea[] reviveAreas = gsonSerializationService.fromReader(fileReader, ReviveArea[].class);
            return new ReviveAreaRepository(Arrays.asList(reviveAreas));
        }
    }
}
