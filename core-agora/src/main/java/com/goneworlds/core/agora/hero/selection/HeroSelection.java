package com.goneworlds.core.agora.hero.selection;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 06/01/2025
 */

public record HeroSelection(
        @NotNull UUID playerId,
        @NotNull HeroSelectionQueueEntry queueEntry
) {

    public @NotNull HeroSelectionQueueEntryMember getMember() {
        return this.queueEntry.member(this.playerId).orElseThrow();
    }

    public boolean isLeader() {
        return this.queueEntry.leaderId().equals(this.playerId);
    }
}
