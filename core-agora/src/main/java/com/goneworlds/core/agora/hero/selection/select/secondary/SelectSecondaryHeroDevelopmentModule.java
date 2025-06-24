package com.goneworlds.core.agora.hero.selection.select.secondary;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class SelectSecondaryHeroDevelopmentModule extends AbstractModule {

    @Provides
    @Singleton
    public SelectSecondaryHeroStrategy provideSelectSecondaryHeroStrategy() {
        return new SelectSecondaryHeroStrategy() {
            @Override
            public @NotNull CompletableFuture<Void> selectSecondaryHero(@NotNull UUID playerId, @NotNull String heroId) {
                return CompletableFuture.completedFuture(null);
            }
        };
    }
}
