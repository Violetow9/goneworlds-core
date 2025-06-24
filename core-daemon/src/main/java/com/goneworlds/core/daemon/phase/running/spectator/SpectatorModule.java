package com.goneworlds.core.daemon.phase.running.spectator;

import com.goneworlds.core.bukkit.scheduler.RepeatingTask;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.phase.RepeatingTaskPhaseObserver;
import com.goneworlds.core.daemon.phase.running.RunningBinding;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import com.google.inject.multibindings.ProvidesIntoSet;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

/**
 * Created by Violetow9 on 10/24/24
 */

public class SpectatorModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(SpectatorRepository.class)
                .in(Singleton.class);
        bind(SpectatorService.class)
                .in(Singleton.class);

        bind(SpectatorTargetChangeHotbarButtonAdapter.class)
                .in(Singleton.class);
        bind(SpectatorHotbarAdapter.class)
                .in(Singleton.class);

        Multibinder<Listener> listenerMultibinder = Multibinder.newSetBinder(
                binder(),
                Listener.class,
                RunningBinding.class
        );
        listenerMultibinder.addBinding()
                .to(SpectatorToggleOnListener.class)
                .in(Singleton.class);
        listenerMultibinder.addBinding()
                .to(SpectatorLeaveListener.class)
                .in(Singleton.class);
        listenerMultibinder.addBinding()
                .to(SpectatorPreventionListener.class)
                .in(Singleton.class);
        listenerMultibinder.addBinding()
                .to(NotifySpectatorsTargetLeaveListener.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public SpectatorConfig provideSpectatorConfig(
            Plugin plugin,
            GsonSerializationService gsonSerializationService
    ) throws FileNotFoundException {
        File file = new File(plugin.getDataFolder(), "spectator.json");
        FileReader fileReader = new FileReader(file);
        return gsonSerializationService.fromReader(fileReader, SpectatorConfig.class);
    }

    @ProvidesIntoSet
    @Singleton
    @RunningBinding
    public PhaseObserver provideSpectatorTargetHandler(
            TaskService taskService,
            SpectatorConfig spectatorConfig,
            SpectatorTargetDistanceCheckTask spectatorTargetDistanceCheckTask
    ) {
        RepeatingTask task = taskService.newAsyncRepeatingTask(
                spectatorTargetDistanceCheckTask,
                spectatorConfig.targetDistanceCheckerTickInterval()
        );
        return new RepeatingTaskPhaseObserver(task);
    }
}
