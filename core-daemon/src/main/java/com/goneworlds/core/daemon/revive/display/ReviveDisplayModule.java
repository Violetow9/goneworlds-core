package com.goneworlds.core.daemon.revive.display;

import com.goneworlds.core.bukkit.listener.ListenerRegistrationService;
import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.goneworlds.core.daemon.elimination.EliminationObserver;
import com.goneworlds.core.daemon.phase.PhaseListenerObserver;
import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.phase.running.RunningBinding;
import com.goneworlds.core.daemon.revive.ReviveObserver;
import com.goneworlds.core.daemon.revive.area.ReviveAreaObserver;
import com.goneworlds.core.daemon.revive.menu.ReviveMenuEliminationObserver;
import com.goneworlds.core.daemon.revive.progression.ReviveProgressionObserver;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import com.google.inject.multibindings.ProvidesIntoSet;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class ReviveDisplayModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(ReviveDisplayRepository.class);
        bind(ReviveDisplayService.class);
        bind(ReviveDisplaySender.class).to(BukkitReviveDisplaySender.class);

        Multibinder.newSetBinder(binder(), ReviveAreaObserver.class)
                .addBinding()
                .to(ReviveDisplayAreaObserver.class);

        Multibinder.newSetBinder(binder(), EliminationObserver.class)
                .addBinding()
                .to(ReviveMenuEliminationObserver.class);

        Multibinder.newSetBinder(binder(), ReviveObserver.class)
                .addBinding()
                .to(ReviveDisplayReviveObserver.class);

        Multibinder.newSetBinder(binder(), ReviveProgressionObserver.class)
                .addBinding()
                .to(ReviveDisplayProgressionObserver.class);
    }

    @Provides
    @Singleton
    public ReviveDisplayConfig provideReviveDisplayConfig(
            Plugin plugin,
            GsonSerializationService gsonSerializationService
    ) throws IOException {
        File file = new File(plugin.getDataFolder() + "/revive", "display.json");
        try (FileReader fileReader = new FileReader(file)) {
            return gsonSerializationService.fromReader(fileReader, ReviveDisplayConfig.class);
        }
    }

    @ProvidesIntoSet
    @Singleton
    @RunningBinding
    public PhaseObserver provideReviveDisplayHandler(
            ListenerRegistrationService listenerRegistrationService,
            ReviveDisplayDetectionListener reviveDisplayDetectionListener
    ) {
        return new PhaseListenerObserver(
                listenerRegistrationService,
                List.of(reviveDisplayDetectionListener)
        );
    }
}
