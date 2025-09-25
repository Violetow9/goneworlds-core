package com.goneworlds.core.bukkit.group;

import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * Created by Violetow9 on 11/09/2025
 */

public record Group(
        @NotNull GroupMember leader,
        @NotNull Map<UUID, GroupMember> members
) {

    public boolean isLeader(@NotNull UUID playerId) {
        return this.leader().id().equals(playerId);
    }

    public boolean isMember(@NotNull UUID playerId) {
        return this.members().containsKey(playerId);
    }

    public boolean isMember(@NotNull String playerName) {
        return this.members().values().stream()
                .anyMatch(member -> member.name().equalsIgnoreCase(playerName));
    }

    public @NotNull Optional<GroupMember> getMember(@NotNull UUID playerId) {
        return Optional.ofNullable(this.members().get(playerId));
    }

    public @NotNull Optional<GroupMember> getMember(@NotNull String playerName) {
        return this.members().values().stream()
                .filter(member -> member.name().equalsIgnoreCase(playerName))
                .findFirst();
    }

    public void addMember(@NotNull GroupMember member) {
        this.members().put(member.id(), member);
    }

    public void removeMember(@NotNull UUID playerId) {
        this.members().remove(playerId);
    }
}
