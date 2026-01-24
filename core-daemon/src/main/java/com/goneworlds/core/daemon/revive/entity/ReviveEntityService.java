package com.goneworlds.core.daemon.revive.entity;

import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.goneworlds.core.daemon.revive.area.ReviveAreas;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

@Singleton
public class ReviveEntityService {
    private final ReviveEntitySpawner reviveEntitySpawner;
    private final ReviveEntityRepository reviveEntityRepository;

    @Inject
    public ReviveEntityService(
            ReviveEntitySpawner reviveEntitySpawner,
            ReviveEntityRepository reviveEntityRepository
    ) {
        this.reviveEntitySpawner = reviveEntitySpawner;
        this.reviveEntityRepository = reviveEntityRepository;
    }

    public void spawnAll(@NotNull ReviveAreas reviveAreas) {
        for (ReviveArea area : reviveAreas) {
            ReviveEntity entity = this.reviveEntitySpawner.spawn(area);
            this.reviveEntityRepository.save(entity);
        }
    }

    public void removeAll() {
        for (ReviveEntity entity : this.reviveEntityRepository.findAll()) {
            entity.remove();
        }
        this.reviveEntityRepository.clear();
    }

    public @NotNull Optional<ReviveEntity> findByEntityId(@NotNull UUID entityId) {
        return this.reviveEntityRepository.findByEntityId(entityId);
    }
}
