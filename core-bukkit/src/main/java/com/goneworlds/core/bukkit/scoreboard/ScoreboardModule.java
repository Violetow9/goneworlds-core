package com.goneworlds.core.bukkit.scoreboard;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 24/07/2024
 */

public class ScoreboardModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(ScoreboardFactory.class)
                .to(FastBoardScoreboardFactory.class)
                .in(Singleton.class);

        bind(ScoreboardRepository.class)
                .to(InMemoryScoreboardRepository.class)
                .in(Singleton.class);

        bind(ScoreboardService.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(ScoreboardEventListener.class)
                .in(Singleton.class);
    }
}
