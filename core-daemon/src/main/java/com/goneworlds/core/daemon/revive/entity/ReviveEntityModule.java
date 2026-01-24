package com.goneworlds.core.daemon.revive.entity;

import com.goneworlds.core.bukkit.listener.ListenerRegistrationService;
import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.goneworlds.core.daemon.phase.PhaseListenerObserver;
import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.phase.running.RunningBinding;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.ProvidesIntoSet;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class ReviveEntityModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(ReviveEntitySpawner.class).to(ArmorStandReviveEntitySpawner.class);
        bind(ReviveEntityRepository.class);
        bind(ReviveEntityService.class);
    }

    @Provides
    @Singleton
    public ReviveEntityConfig provideReviveEntityConfig(
            Plugin plugin,
            GsonSerializationService gsonSerializationService
    ) throws IOException {
        File file = new File(plugin.getDataFolder() + File.separator + "revive", "entity.json");
        try (FileReader fileReader = new FileReader(file)) {
            return gsonSerializationService.fromReader(fileReader, ReviveEntityConfig.class);
        }
    }

    @ProvidesIntoSet
    @Singleton
    @RunningBinding
    public PhaseObserver provideReviveEntityPhaseObserver(
            ReviveEntityPhaseObserver reviveEntityPhaseObserver
    ) {
        return reviveEntityPhaseObserver;
    }

    @ProvidesIntoSet
    @Singleton
    @RunningBinding
    public PhaseObserver provideReviveEntityInteractListenerObserver(
            ListenerRegistrationService listenerRegistrationService,
            ReviveEntityInteractListener reviveEntityInteractListener
    ) {
        return new PhaseListenerObserver(
                listenerRegistrationService,
                List.of(reviveEntityInteractListener)
        );
    }
}
