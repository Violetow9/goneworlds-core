package com.goneworlds.core.bukkit.group.invitation.decline;

import com.goneworlds.proto.astraeus.group.DeclineInvitationResponse;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 18/01/2025
 */

public interface GroupInvitationDeclineStrategy {

    @NotNull CompletableFuture<DeclineInvitationResponse> declineInvitation(
            @NotNull UUID playerId,
            @NotNull String targetName
    );
}
