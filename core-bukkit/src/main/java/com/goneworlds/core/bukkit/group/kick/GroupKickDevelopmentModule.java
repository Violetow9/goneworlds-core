package com.goneworlds.core.bukkit.group.kick;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 27/01/2025
 */

public class GroupKickDevelopmentModule extends AbstractModule {

    @Provides
    @Singleton
    public GroupKickStrategy provideGroupKickStrategy() {
        return new GroupKickStrategy() {
            @Override
            public @NotNull CompletableFuture<GroupKickResult> playerKickMember(@NotNull UUID playerId, @NotNull String targetName) {
                return CompletableFuture.completedFuture(GroupKickResult.SUCCESS);
            }
        };
    }
}
