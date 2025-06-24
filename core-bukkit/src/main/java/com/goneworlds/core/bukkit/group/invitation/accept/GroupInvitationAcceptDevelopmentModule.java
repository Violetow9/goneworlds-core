package com.goneworlds.core.bukkit.group.invitation.accept;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 27/01/2025
 */

public class GroupInvitationAcceptDevelopmentModule extends AbstractModule {

    @Provides
    @Singleton
    public GroupInvitationAcceptStrategy provideGroupInvitationAcceptStrategy() {
        return new GroupInvitationAcceptStrategy() {
            @Override
            public @NotNull CompletableFuture<GroupInvitationAcceptResult> acceptInvitation(@NotNull UUID playerId, @NotNull String targetName) {
                return CompletableFuture.completedFuture(GroupInvitationAcceptResult.SUCCESS);
            }
        };
    }
}
