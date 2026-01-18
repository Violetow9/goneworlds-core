package com.goneworlds.core.daemon.passive;

import com.goneworlds.core.daemon.passive.applier.PassiveApplier;
import org.jetbrains.annotations.NotNull;

public record Passive(
        @NotNull String id,
        @NotNull String name,
        @NotNull String description,
        @NotNull PassiveApplier passiveApplier
) {
}
