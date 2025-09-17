package com.goneworlds.core.bukkit.group.join;

import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupJoinService {
    private final PlayerAdapter playerAdapter;
    private final GroupMessageSender groupMessageSender;

    @Inject
    public GroupJoinService(
            PlayerAdapter playerAdapter,
            GroupMessageSender groupMessageSender
    ) {
        this.playerAdapter = playerAdapter;
        this.groupMessageSender = groupMessageSender;
    }

    public void groupMemberJoin(@NotNull UUID playerId, @NotNull String memberName) {
        Preconditions.checkNotNull(playerId);
        Preconditions.checkNotNull(memberName);

        Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
        this.groupMessageSender.sendGroupMessage(player, new MemberJoinGroupMessage(memberName));
    }
}
