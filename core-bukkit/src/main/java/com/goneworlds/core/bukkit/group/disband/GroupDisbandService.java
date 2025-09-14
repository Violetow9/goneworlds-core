package com.goneworlds.core.bukkit.group.disband;

import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.goneworlds.core.bukkit.group.GroupRepository;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 14/09/2025
 */

public class GroupDisbandService {
    private final PlayerAdapter playerAdapter;
    private final GroupRepository groupRepository;
    private final GroupMessageSender groupMessageSender;

    @Inject
    public GroupDisbandService(
            PlayerAdapter playerAdapter,
            GroupRepository groupRepository,
            GroupMessageSender groupMessageSender
    ) {
        this.playerAdapter = playerAdapter;
        this.groupRepository = groupRepository;
        this.groupMessageSender = groupMessageSender;
    }

    public void disband(@NotNull UUID playerId) {
        Preconditions.checkNotNull(playerId);

        Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();

        this.groupRepository.delete(playerId);

        this.groupMessageSender.sendGroupMessage(
                player,
                new DisbandGroupMessage()
        );
    }
}
