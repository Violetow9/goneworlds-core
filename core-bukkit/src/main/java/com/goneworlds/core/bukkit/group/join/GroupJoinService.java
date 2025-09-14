package com.goneworlds.core.bukkit.group.join;

import com.goneworlds.core.bukkit.group.Group;
import com.goneworlds.core.bukkit.group.GroupMember;
import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.goneworlds.core.bukkit.group.GroupRepository;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupJoinService {
    private static final Logger LOGGER = LoggerFactory.getLogger(GroupJoinService.class);

    private final PlayerAdapter playerAdapter;
    private final GroupRepository groupRepository;
    private final GroupMessageSender groupMessageSender;

    @Inject
    public GroupJoinService(
            PlayerAdapter playerAdapter,
            GroupRepository groupRepository,
            GroupMessageSender groupMessageSender
    ) {
        this.playerAdapter = playerAdapter;
        this.groupRepository = groupRepository;
        this.groupMessageSender = groupMessageSender;
    }

    public void playerJoin(@NotNull UUID playerId, @NotNull Group group) {
        Preconditions.checkNotNull(playerId);
        Preconditions.checkNotNull(group);

        Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();

        if (this.groupRepository.isInGroup(playerId)) {
            LOGGER.warn("Player {} tried to join a group but is already in a group", playerId);
            return;
        }
        
        this.groupRepository.save(playerId, group);
        this.groupMessageSender.sendGroupMessage(player, new PlayerJoinGroupMessage());
    }

    public void groupMemberJoin(@NotNull UUID playerId, @NotNull GroupMember member) {
        Preconditions.checkNotNull(playerId);
        Preconditions.checkNotNull(member);

        Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
        Group group = this.groupRepository.getByPlayerId(playerId).orElseThrow();

        group.addMember(member);
        this.groupMessageSender.sendGroupMessage(player, new MemberJoinGroupMessage(member.name()));
    }
}
