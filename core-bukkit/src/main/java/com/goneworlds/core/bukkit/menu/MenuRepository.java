package com.goneworlds.core.bukkit.menu;

import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

/**
 * Created by Violetow9 (Paquito) on 26/05/2024
 */

public interface MenuRepository {
    void save(@NotNull UUID playerId, @NotNull MenuEntry menuEntry);

    @NotNull Optional<MenuEntry> findByPlayerId(@NotNull UUID playerId);

    boolean exists(@NotNull UUID playerId);

    void remove(@NotNull UUID playerId);

    @NotNull
    Set<MenuEntry> all();
}
