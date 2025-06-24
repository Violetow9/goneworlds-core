package com.goneworlds.core.agora.hero.selection.leave;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class HeroSelectionLeaveDevelopmentModule extends AbstractModule {

    @Provides
    @Singleton
    public HeroSelectionLeaveStrategy provideHeroSelectionLeaveStrategy() {
        return new HeroSelectionLeaveStrategy() {
            @Override
            public @NotNull CompletableFuture<Void> leave(@NotNull UUID playerId) {
                return CompletableFuture.completedFuture(null);
            }
        };
    }
}
