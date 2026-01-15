package com.goneworlds.core.daemon.kit;

import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.goneworlds.core.daemon.kit.config.KitsFileConfig;
import com.goneworlds.core.daemon.kit.identity.KitItemDropPreventionListener;
import com.goneworlds.core.daemon.kit.identity.KitItemIdentityService;
import com.goneworlds.core.daemon.phase.running.RunningBinding;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class KitModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(KitRepository.class).to(InMemoryKitRepository.class);
        bind(KitService.class);
        bind(KitDistributionService.class);
        bind(KitItemIdentityService.class);
        bind(KitFactory.class);

        Multibinder<Listener> listenerMultibinder = Multibinder.newSetBinder(
                binder(),
                Listener.class,
                RunningBinding.class
        );
        listenerMultibinder.addBinding().to(KitItemDropPreventionListener.class);
    }

    @Provides
    @Singleton
    public KitsFileConfig provideKitsFileConfig(
            Plugin plugin,
            GsonSerializationService gsonSerializationService
    ) throws IOException {
        File file = new File(plugin.getDataFolder(), "kits.json");
        try (FileReader fileReader = new FileReader(file)) {
            return gsonSerializationService.fromReader(fileReader, KitsFileConfig.class);
        }
    }

    @Provides
    @Singleton
    public KitConfig provideKitConfig(
            KitsFileConfig kitsFileConfig,
            KitFactory kitFactory
    ) {
        return new KitConfig(
                kitFactory.fromConfig(kitsFileConfig.baseKit()),
                kitFactory.fromConfig(kitsFileConfig.reviveKit()),
                kitsFileConfig.heroKits().stream()
                        .map(kitFactory::fromConfig)
                        .toList()
        );
    }
}
