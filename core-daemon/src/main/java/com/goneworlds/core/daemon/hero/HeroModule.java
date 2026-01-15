package com.goneworlds.core.daemon.hero;

import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class HeroModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(HeroRepository.class).to(InMemoryHeroRepository.class);
        bind(HeroService.class);
    }

    @Provides
    @Singleton
    public HeroConfig provideHeroConfig(
            Plugin plugin,
            GsonSerializationService gsonSerializationService
    ) throws FileNotFoundException {
        File file = new File(plugin.getDataFolder(), "heroes.json");
        FileReader fileReader = new FileReader(file);
        return gsonSerializationService.fromReader(fileReader, HeroConfig.class);
    }
}
