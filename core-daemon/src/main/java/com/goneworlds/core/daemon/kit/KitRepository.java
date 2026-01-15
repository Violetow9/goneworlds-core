package com.goneworlds.core.daemon.kit;

import org.jetbrains.annotations.NotNull;

import java.util.Optional;

public interface KitRepository {

    @NotNull Optional<Kit> findById(@NotNull String id);

    @NotNull Optional<Kit> getBaseKit();

    @NotNull Optional<Kit> getReviveKit();
}
