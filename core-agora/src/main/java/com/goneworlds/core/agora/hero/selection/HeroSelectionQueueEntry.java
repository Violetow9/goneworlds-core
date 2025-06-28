package com.goneworlds.core.agora.hero.selection;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Created by Violetow9 on 08/01/2025
 */

public record HeroSelectionQueueEntry(
        @NotNull UUID leaderId,
        @NotNull List<HeroSelectionQueueEntryMember> members
) {

    public @NotNull Optional<HeroSelectionQueueEntryMember> member(@NotNull UUID playerId) {
        return this.members.stream()
                .filter(member -> member.id().equals(playerId))
                .findFirst();
    }

    public boolean isEveryoneReady() {
        return this.members.stream()
                .allMatch(HeroSelectionQueueEntryMember::isReady);
    }
}
