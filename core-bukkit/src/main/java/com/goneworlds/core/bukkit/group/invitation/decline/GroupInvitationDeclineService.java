package com.goneworlds.core.bukkit.group.invitation.decline;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 18/01/2025
 */

public interface GroupInvitationDeclineService {
    void declineInvitation(@NotNull Player player, @NotNull String targetName);
}
