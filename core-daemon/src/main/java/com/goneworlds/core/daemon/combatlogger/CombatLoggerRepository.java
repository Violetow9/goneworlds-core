package com.goneworlds.core.daemon.combatlogger;

import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.*;

/**
 * Created by Violetow9 on 1/29/25
 */

@Singleton
public class CombatLoggerRepository {
    private final Map<UUID, CombatLogger> combatTagMap = new HashMap<>();

    public boolean contains(@NotNull UUID playerId) {
        return this.combatTagMap.containsKey(playerId);
    }

    public void add(@NotNull UUID playerId, @NotNull CombatLogger combatLogger) {
        this.combatTagMap.put(playerId, combatLogger);
    }

    public void remove(@NotNull UUID playerId) {
        this.combatTagMap.remove(playerId);
    }

    public @NotNull Optional<CombatLogger> getByPlayerId(@NotNull UUID playerId) {
        return Optional.ofNullable(this.combatTagMap.get(playerId));
    }

    public @NotNull Optional<CombatLogger> getByNpcId(@NotNull UUID npcId) {
        return this.combatTagMap.values().stream()
                .filter(combatTag -> combatTag.entity().getId().equals(npcId))
                .findAny();
    }

    public @NotNull Set<CombatLogger> getAllTags() {
        return new HashSet<>(this.combatTagMap.values());
    }
}
