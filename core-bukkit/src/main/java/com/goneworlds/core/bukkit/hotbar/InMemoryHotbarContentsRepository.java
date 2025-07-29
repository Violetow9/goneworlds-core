package com.goneworlds.core.bukkit.hotbar;

import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * Created by Violetow9 (Paquito) on 5/4/24
 */

public class InMemoryHotbarContentsRepository implements HotbarContentsRepository {
    private final Map<UUID, HashMapHotbarContents> hotbars = new HashMap<>();

    @Override
    public void save(@NotNull UUID userId, @NotNull HashMapHotbarContents contents) {
        this.hotbars.put(userId, contents);
    }

    @Override
    public void remove(@NotNull UUID userId) {
        this.hotbars.remove(userId);
    }

    @Override
    public @NotNull Optional<HashMapHotbarContents> get(@NotNull UUID userId) {
        return Optional.ofNullable(this.hotbars.get(userId));
    }

    @Override
    public boolean contains(@NotNull UUID userId) {
        return this.hotbars.containsKey(userId);
    }
}
