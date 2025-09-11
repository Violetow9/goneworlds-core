package com.goneworlds.core.bukkit.menu;

import org.jetbrains.annotations.NotNull;

import java.util.*;

/**
 * Created by Violetow9 (Paquito) on 26/05/2024
 */

public class InMemoryMenuRepository implements MenuRepository {
    private final Map<UUID, Menu> menus = new HashMap<>();

    @Override
    public void save(@NotNull UUID playerId, @NotNull Menu menu) {
        this.menus.put(playerId, menu);
    }

    @Override
    public @NotNull Optional<Menu> findByPlayerId(@NotNull UUID playerId) {
        return Optional.ofNullable(this.menus.get(playerId));
    }

    @Override
    public boolean exists(@NotNull UUID playerId) {
        return this.menus.containsKey(playerId);
    }

    @Override
    public void remove(@NotNull UUID playerId) {
        this.menus.remove(playerId);
    }

    @Override
    public @NotNull Set<Menu> all() {
        return Set.copyOf(this.menus.values());
    }
}
