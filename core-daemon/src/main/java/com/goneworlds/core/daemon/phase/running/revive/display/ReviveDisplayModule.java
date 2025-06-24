package com.goneworlds.core.daemon.phase.running.revive.display;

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
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;
import java.util.List;

/**
 * Created by Violetow9 on 2/20/25
 */

public class ReviveDisplayModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(ReviveDisplaySender.class)
                .to(BukkitReviveDisplaySender.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public ReviveDisplayConfig provideReviveDisplayConfig(
            Plugin plugin,
            GsonSerializationService gsonSerializationService
    ) throws FileNotFoundException {
        File file = new File(plugin.getDataFolder() + "/revive", "display.json");
        FileReader fileReader = new FileReader(file);
        return gsonSerializationService.fromReader(fileReader, ReviveDisplayConfig.class);
    }

    @Provides
    @Singleton
    public ReviveDisplayRepository provideReviveDisplayRepository() {
        return new ReviveDisplayRepository(new HashMap<>());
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
