package com.goneworlds.core.bukkit.group;

import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Created by Violetow9 on 16/09/2025
 */

public class GroupMapper {

    public @NotNull Group fromProto(@NotNull com.goneworlds.proto.astraeus.player.group.Group protoGroup) {
        Map<UUID, GroupMember> members = new HashMap<>();
        for (com.goneworlds.proto.astraeus.player.group.Group.Member protoMember : protoGroup.getMembersList()) {
            GroupMember member = new GroupMember(
                    UUID.fromString(protoMember.getId()),
                    protoMember.getName()
            );
            members.put(member.id(), member);
        }

        return new Group(members.get(UUID.fromString(protoGroup.getLeaderId())), members);
    }
}
