package com.goneworlds.core.bukkit.hotbar;

import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

/**
 * Created by Violetow9 (Paquito) on 5/4/24
 */

public interface HotbarContentsRepository {
    void save(@NotNull UUID userId, @NotNull HotbarContents contents);

    void remove(@NotNull UUID userId);

    @NotNull Optional<HotbarContents> get(@NotNull UUID userId);

    boolean contains(@NotNull UUID userId);
}
