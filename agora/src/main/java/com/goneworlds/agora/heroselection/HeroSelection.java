package com.goneworlds.agora.heroselection;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Created by Violetow9 on 08/01/2025
 */

public record HeroSelection(
        @NotNull HeroSelectionMember leader,
        @NotNull List<HeroSelectionMember> members
) {

    public @NotNull Optional<HeroSelectionMember> getMemberById(@NotNull UUID playerId) {
        return this.members.stream()
                .filter(member -> member.profile().id().equals(playerId))
                .findFirst();
    }

    public boolean isAllReady() {
        return this.members.stream()
                .allMatch(member -> member.isSelectionFull(leader.selectedHeroes().size()));
    }
}
