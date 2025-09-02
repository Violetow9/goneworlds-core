package com.goneworlds.core.daemon.phase.running.spectator;

import com.goneworlds.core.bukkit.hotbar.HashMapHotbarAdapter;
import com.goneworlds.core.bukkit.hotbar.Hotbar;
import com.goneworlds.core.bukkit.hotbar.HotbarAdapter;
import com.goneworlds.core.bukkit.hotbar.button.HotbarButtonAdapter;
import com.goneworlds.core.bukkit.scheduler.RepeatingTask;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.phase.RepeatingTaskPhaseObserver;
import com.goneworlds.core.daemon.phase.running.RunningBinding;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import com.google.inject.multibindings.ProvidesIntoSet;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Map;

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

        MapBinder<Integer, HotbarButtonAdapter> hotbarBinder = MapBinder.newMapBinder(
                binder(),
                Integer.class,
                HotbarButtonAdapter.class,
                SpectatorBinding.class
        );
        hotbarBinder.addBinding(0)
                .to(SpectatorTargetChangeHotbarButtonAdapter.class)
                .in(Singleton.class);
        hotbarBinder.addBinding(8)
                .to(SpectatorLeaveHotbarButtonAdapter.class)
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

    @Provides
    @Singleton
    @SpectatorBinding
    public HotbarAdapter provideSpectatorHotbarAdapter(@SpectatorBinding Map<Integer, HotbarButtonAdapter> buttons) {
        return new HashMapHotbarAdapter(buttons);
    }

    @Provides
    @Singleton
    @SpectatorBinding
    public Hotbar provideSpectatorHotbar(@SpectatorBinding HotbarAdapter hotbarAdapter) {
        return Hotbar.of(hotbarAdapter);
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
