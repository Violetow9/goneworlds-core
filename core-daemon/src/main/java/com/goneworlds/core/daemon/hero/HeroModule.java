package com.goneworlds.core.daemon.hero;

import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class HeroModule extends AbstractModule {

    @Override
    protected void configure() {
        MapBinder.newMapBinder(binder(), String.class, Hero.class);
        bind(HeroRepository.class).to(InMemoryHeroRepository.class);
        bind(HeroService.class);
    }

    @Provides
    @Singleton
    public HeroConfig provideHeroConfig(
            Plugin plugin,
            GsonSerializationService gsonSerializationService
    ) throws IOException {
        File file = new File(plugin.getDataFolder(), "heroes.json");
        try (FileReader fileReader = new FileReader(file)) {
            return gsonSerializationService.fromReader(fileReader, HeroConfig.class);
        }
    }
}
