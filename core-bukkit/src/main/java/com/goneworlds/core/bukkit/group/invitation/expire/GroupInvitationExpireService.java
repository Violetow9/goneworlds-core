package com.goneworlds.core.bukkit.group.invitation.expire;

import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 14/09/2025
 */

public class GroupInvitationExpireService {
    private final PlayerAdapter playerAdapter;
    private final GroupMessageSender groupMessageSender;

    @Inject
    public GroupInvitationExpireService(
            PlayerAdapter playerAdapter,
            GroupMessageSender groupMessageSender
    ) {
        this.playerAdapter = playerAdapter;
        this.groupMessageSender = groupMessageSender;
    }

    public void invitationExpire(@NotNull UUID playerId, @NotNull String inviteeName) {
        Preconditions.checkNotNull(playerId);
        Preconditions.checkNotNull(inviteeName);

        Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();

        this.groupMessageSender.sendGroupMessage(
                player,
                new InvitationExpireGroupMessage(inviteeName)
        );
    }
}
