package com.goneworlds.core.bukkit.group.invitation.decline;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 27/01/2025
 */

public class GroupInvitationDeclineDevelopmentModule extends AbstractModule {

    @Provides
    @Singleton
    public GroupInvitationDeclineStrategy provideGroupInvitationDeclineStrategy() {
        return new GroupInvitationDeclineStrategy() {
            @Override
            public @NotNull CompletableFuture<GroupInvitationDeclineResult> declineInvitation(@NotNull UUID playerId, @NotNull String targetName) {
                return CompletableFuture.completedFuture(GroupInvitationDeclineResult.SUCCESS);
            }
        };
    }
}
