package com.goneworlds.core.daemon.ability.cooldown;

import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Singleton
public class InMemoryCooldownRepository implements CooldownRepository {
    private final Map<String, CooldownEntry> cooldowns = new ConcurrentHashMap<>();

    private @NotNull String key(@NotNull UUID playerId, @NotNull String abilityId) {
        return playerId.toString() + ":" + abilityId;
    }

    @Override
    public void add(@NotNull CooldownEntry entry) {
        this.cooldowns.put(key(entry.playerId(), entry.abilityId()), entry);
    }

    @Override
    public void remove(@NotNull UUID playerId, @NotNull String abilityId) {
        this.cooldowns.remove(key(playerId, abilityId));
    }

    @Override
    public @NotNull Optional<CooldownEntry> find(@NotNull UUID playerId, @NotNull String abilityId) {
        CooldownEntry entry = this.cooldowns.get(key(playerId, abilityId));
        if (entry != null && entry.isExpired()) {
            this.cooldowns.remove(key(playerId, abilityId));
            return Optional.empty();
        }
        return Optional.ofNullable(entry);
    }

    @Override
    public void clearPlayer(@NotNull UUID playerId) {
        String prefix = playerId.toString() + ":";
        this.cooldowns.keySet().removeIf(key -> key.startsWith(prefix));
    }

    @Override
    public void clearExpired() {
        this.cooldowns.entrySet().removeIf(e -> e.getValue().isExpired());
    }
}
