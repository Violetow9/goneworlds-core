package com.goneworlds.core.daemon.revive.entity;

import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.goneworlds.core.daemon.revive.area.ReviveAreaRepository;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;
import java.util.UUID;

@Singleton
public class ReviveEntityService {
    private static final Logger LOGGER = LoggerFactory.getLogger(ReviveEntityService.class);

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

    public void spawnAll(@NotNull ReviveAreaRepository reviveAreaRepository) {
        for (ReviveArea area : reviveAreaRepository.getAll()) {
            LOGGER.info("Spawning revive entity for area {}", area.getCenter());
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
