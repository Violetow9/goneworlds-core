package com.goneworlds.core.bukkit.group.invite;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/14/25
 */

public interface GroupInviteService {
    void playerSendInvitation(@NotNull Player sender, @NotNull String targetName);

    void playerReceiveInvitation(@NotNull Player target, @NotNull String senderName);

    void groupMemberInvitePlayer(@NotNull Player sender, @NotNull String inviterName, @NotNull String inviteeName);
}
