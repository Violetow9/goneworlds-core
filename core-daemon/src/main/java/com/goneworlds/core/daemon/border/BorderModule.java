package com.goneworlds.core.daemon.border;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.bukkit.scheduler.Timer;
import com.goneworlds.core.daemon.phase.PhaseConfig;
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

/**
 * Created by Violetow9 on 13/07/2024
 */

public class BorderModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(BorderShrinkCountdownTask.class);

        Multibinder.newSetBinder(binder(), Listener.class, RunningBinding.class)
                .addBinding()
                .to(MessageBorderShrinkListener.class);
    }

    @Provides
    @Singleton
    @BorderBinding
    public Component provideBorderPrefix() {
        return Component.text("[Border]", NamedTextColor.DARK_AQUA);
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
            PhaseConfig phaseConfig,
            Border border,
            BorderShrinkCountdownTask borderShrinkCountdownTask
    ) {
        Timer timer = taskService.newTimer(
                borderShrinkCountdownTask,
                20,
                phaseConfig.running().border().secondsBeforeStartShrinking()
        );
        return new BorderPhaseObserver(phaseConfig, border, timer);
    }
}
