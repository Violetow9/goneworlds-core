package com.goneworlds.core.bukkit.group.invitation.decline;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 18/01/2025
 */

public interface GroupInvitationDeclineStrategy {
    
    @NotNull CompletableFuture<GroupInvitationDeclineResult> declineInvitation(
            @NotNull UUID playerId,
            @NotNull String targetName
    );
}
