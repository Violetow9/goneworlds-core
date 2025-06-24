package com.goneworlds.core.agora.hero.selection.select.primary;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class SelectPrimaryHeroDevelopmentModule extends AbstractModule {

    @Provides
    @Singleton
    public SelectPrimaryHeroStrategy provideSelectPrimaryHeroStrategy() {
        return new SelectPrimaryHeroStrategy() {
            @Override
            public @NotNull CompletableFuture<Void> selectPrimaryHero(@NotNull UUID playerId, @NotNull String heroId) {
                return CompletableFuture.completedFuture(null);
            }
        };
    }
}
