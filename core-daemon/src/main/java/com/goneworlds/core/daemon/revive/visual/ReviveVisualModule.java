package com.goneworlds.core.daemon.revive.visual;

import com.goneworlds.core.daemon.map.game.GameMap;
import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.phase.running.RunningBinding;
import com.goneworlds.core.daemon.revive.ReviveObserver;
import com.goneworlds.core.daemon.revive.area.ReviveAreaObserver;
import com.goneworlds.core.daemon.revive.area.ReviveAreaRepository;
import com.goneworlds.core.daemon.revive.progression.ReviveProgressionObserver;
import com.goneworlds.core.daemon.revive.visual.area.ReviveAreaVisualConfig;
import com.goneworlds.core.daemon.revive.visual.area.ReviveAreaVisualObserver;
import com.goneworlds.core.daemon.revive.visual.area.ReviveAreaVisualService;
import com.goneworlds.core.daemon.revive.visual.completion.ReviveCompletionVisualObserver;
import com.goneworlds.core.daemon.revive.visual.progression.ReviveProgressionVisualObserver;
import com.goneworlds.core.daemon.revive.visual.progression.ReviveTargetVisualService;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import com.google.inject.multibindings.ProvidesIntoSet;
import org.bukkit.plugin.Plugin;

public class ReviveVisualModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(ReviveAreaVisualService.class);
        bind(ReviveTargetVisualService.class);

        // Register observers
        Multibinder.newSetBinder(binder(), ReviveAreaObserver.class)
                .addBinding()
                .to(ReviveAreaVisualObserver.class);

        Multibinder.newSetBinder(binder(), ReviveProgressionObserver.class)
                .addBinding()
                .to(ReviveProgressionVisualObserver.class);

        Multibinder.newSetBinder(binder(), ReviveObserver.class)
                .addBinding()
                .to(ReviveCompletionVisualObserver.class);
    }

    @Provides
    @Singleton
    public ReviveAreaVisualConfig provideVisualConfig() {
        return ReviveAreaVisualConfig.defaults();
    }

    @ProvidesIntoSet
    @Singleton
    @RunningBinding
    public PhaseObserver provideReviveVisualPhaseObserver(
            Plugin plugin,
            ReviveAreaVisualService areaVisualService,
            ReviveTargetVisualService targetVisualService,
            ReviveAreaRepository areaRepository,
            GameMap gameMap
    ) {
        return new ReviveVisualPhaseObserver(
                plugin,
                areaVisualService,
                targetVisualService,
                areaRepository,
                gameMap
        );
    }
}