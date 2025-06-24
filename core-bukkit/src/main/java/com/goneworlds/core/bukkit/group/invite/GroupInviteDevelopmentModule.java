package com.goneworlds.core.bukkit.group.invite;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 27/01/2025
 */

public class GroupInviteDevelopmentModule extends AbstractModule {

    @Provides
    @Singleton
    public GroupInviteStrategy provideGroupInviteStrategy() {
        return new GroupInviteStrategy() {
            @Override
            public @NotNull CompletableFuture<GroupInviteResult> invite(@NotNull UUID senderId, @NotNull String targetName) {
                return CompletableFuture.completedFuture(GroupInviteResult.SUCCESS);
            }
        };
    }
}
