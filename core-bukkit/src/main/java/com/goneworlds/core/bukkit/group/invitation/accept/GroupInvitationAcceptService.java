package com.goneworlds.core.bukkit.group.invitation.accept;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 18/01/2025
 */

public interface GroupInvitationAcceptService {
    void acceptInvitation(@NotNull Player player, @NotNull String targetName);
}
