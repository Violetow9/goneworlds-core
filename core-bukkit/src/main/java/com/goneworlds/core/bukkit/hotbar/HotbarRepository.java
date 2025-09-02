package com.goneworlds.core.bukkit.hotbar;

import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * Created by Violetow9 on 7/8/25
 */

public class HotbarRepository {
    private final Map<UUID, HotbarEntry> hotbars = new HashMap<>();

    public @NotNull Optional<HotbarEntry> getHotbar(@NotNull UUID playerId) {
        return Optional.ofNullable(this.hotbars.get(playerId));
    }

    public boolean hasHotbar(@NotNull UUID playerId) {
        return this.hotbars.containsKey(playerId);
    }

    public void addHotbar(@NotNull UUID playerId, @NotNull HotbarEntry hotbar) {
        this.hotbars.put(playerId, hotbar);
    }

    public void removeHotbar(@NotNull UUID playerId) {
        this.hotbars.remove(playerId);
    }

}
