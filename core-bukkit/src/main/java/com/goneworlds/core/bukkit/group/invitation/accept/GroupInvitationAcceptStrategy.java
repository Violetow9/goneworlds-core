package com.goneworlds.core.bukkit.group.invitation.accept;

import com.goneworlds.proto.astraeus.group.AcceptInvitationResponse;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 18/01/2025
 */

public interface GroupInvitationAcceptStrategy {
    @NotNull CompletableFuture<AcceptInvitationResponse> acceptInvitation(
            @NotNull UUID playerId,
            @NotNull String targetName
    );
}
