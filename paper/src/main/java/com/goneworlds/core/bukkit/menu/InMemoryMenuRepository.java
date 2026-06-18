package com.goneworlds.core.bukkit.menu;

import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Created by Violetow9 (Paquito) on 26/05/2024
 */

public class InMemoryMenuRepository implements MenuRepository {
    private final Map<UUID, MenuEntry> menus = new ConcurrentHashMap<>();

    @Override
    public void save(@NotNull UUID playerId, @NotNull MenuEntry menuEntry) {
        this.menus.put(playerId, menuEntry);
    }

    @Override
    public @NotNull Optional<MenuEntry> findByPlayerId(@NotNull UUID playerId) {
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
    public @NotNull Set<MenuEntry> all() {
        return Set.copyOf(this.menus.values());
    }
}
