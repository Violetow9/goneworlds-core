package com.goneworlds.core.daemon.border;

import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.bukkit.scheduler.Timer;
import com.goneworlds.core.daemon.map.game.GameMap;
import com.goneworlds.core.daemon.map.game.GameMapCity;
import com.goneworlds.core.daemon.phase.PhaseConfig;
import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.phase.running.RunningBinding;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import com.google.inject.multibindings.ProvidesIntoSet;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

import java.util.Random;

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
    @BorderBinding
    public GameMapCity provideBorderCenterCity(GameMap gameMap) {
        Random random = new Random();
        int cityIndex = random.nextInt(gameMap.cities().size());
        return gameMap.cities().get(cityIndex);
    }

    @ProvidesIntoSet
    @Singleton
    @RunningBinding
    public PhaseObserver provideBorderPhaseObserver(
            Plugin plugin,
            TaskService taskService,
            PhaseConfig phaseConfig,
            GameMap gameMap,
            @BorderBinding GameMapCity borderCenterCity,
            BorderShrinkCountdownTask borderShrinkCountdownTask
    ) {
        Timer timer = taskService.newTimer(
                borderShrinkCountdownTask,
                20,
                phaseConfig.running().border().secondsBeforeStartShrinking()
        );
        return new BorderPhaseObserver(plugin, phaseConfig, gameMap, borderCenterCity, timer);
    }
}
