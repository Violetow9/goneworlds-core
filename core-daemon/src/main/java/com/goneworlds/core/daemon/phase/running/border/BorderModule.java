package com.goneworlds.core.daemon.phase.running.border;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.bukkit.scheduler.Timer;
import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.phase.running.RunningBinding;
import com.goneworlds.core.daemon.phase.running.world.GameWorldBinding;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import com.google.inject.multibindings.ProvidesIntoSet;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.World;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

/**
 * Created by Violetow9 on 13/07/2024
 */

public class BorderModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(BorderShrinkCountdownTask.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Listener.class, RunningBinding.class)
                .addBinding()
                .to(MessageBorderShrinkListener.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    @BorderBinding
    public Component provideBorderPrefix() {
        return Component.text("[Border]", NamedTextColor.DARK_AQUA);
    }

    @Provides
    @Singleton
    public BorderConfig provideBorderConfig(
            Plugin plugin,
            GsonSerializationService gsonSerializationService
    ) throws FileNotFoundException {
        File configFolder = plugin.getDataFolder();
        File configFile = new File(configFolder, "border.json");
        FileReader fileReader = new FileReader(configFile);
        return gsonSerializationService.fromReader(fileReader, BorderConfig.class);
    }

    @Provides
    @Singleton
    public Border provideBorder(@GameWorldBinding World world) {
        return new BukkitBorder(world);
    }

    @ProvidesIntoSet
    @Singleton
    @RunningBinding
    public PhaseObserver provideBorderPhaseObserver(
            TaskService taskService,
            BorderConfig borderConfig,
            Border border,
            BorderShrinkCountdownTask borderShrinkCountdownTask
    ) {
        Timer timer = taskService.newAsyncTimer(
                borderShrinkCountdownTask,
                20,
                borderConfig.secondsBeforeStartShrinking()
        );
        return new BorderPhaseObserver(borderConfig, border, timer);
    }
}
