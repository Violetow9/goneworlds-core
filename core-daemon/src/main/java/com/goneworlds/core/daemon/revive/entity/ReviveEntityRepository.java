package com.goneworlds.core.daemon.revive.entity;

import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.*;

@Singleton
public class ReviveEntityRepository {
    private final Map<UUID, ReviveEntity> entities = new HashMap<>();

    public void save(@NotNull ReviveEntity entity) {
        this.entities.put(entity.getId(), entity);
    }

    public @NotNull Optional<ReviveEntity> findByEntityId(@NotNull UUID entityId) {
        return Optional.ofNullable(this.entities.get(entityId));
    }

    public @NotNull Collection<ReviveEntity> findAll() {
        return Collections.unmodifiableCollection(this.entities.values());
    }

    public void remove(@NotNull UUID entityId) {
        this.entities.remove(entityId);
    }

    public void clear() {
        this.entities.clear();
    }
}
