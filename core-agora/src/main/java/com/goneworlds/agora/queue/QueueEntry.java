package com.goneworlds.agora.queue;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

/**
 * Created by Violetow9 on 21/12/2025
 */

public record QueueEntry(
        @NotNull Member leader,
        @NotNull List<Member> members
) {

    public record Member(@NotNull UUID id, @NotNull String name) {
    }
}
