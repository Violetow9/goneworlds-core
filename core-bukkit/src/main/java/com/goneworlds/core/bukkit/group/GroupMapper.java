package com.goneworlds.core.bukkit.group;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/16/25
 */

public class GroupMapper {

    public @NotNull Group fromProto(@NotNull com.goneworlds.proto.astraeus.group.Group proto) {
        GroupMember leader = new GroupMember(UU)

        return new Group(
                proto.getId(),
                proto.getLeaderId(),
                proto.getMembersMap()
        );
    }
}
