package com.goneworlds.core.agora.hero.selection;

import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * Created by Violetow9 on 08/01/2025
 */

public record HeroSelectionQueueEntry(@NotNull UUID leaderId,
                                      @NotNull Map<UUID, HeroSelectionQueueEntryMember> members) {

    public @NotNull Optional<HeroSelectionQueueEntryMember> member(@NotNull UUID playerId) {
        return Optional.ofNullable(this.members.get(playerId));
    }
}
