package com.goneworlds.core.daemon.kit;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

@Singleton
public class KitService {
    private final KitRepository kitRepository;

    @Inject
    public KitService(KitRepository kitRepository) {
        this.kitRepository = kitRepository;
    }

    public @NotNull Optional<Kit> findById(@NotNull String id) {
        return this.kitRepository.findById(id);
    }

    public @NotNull Optional<Kit> getBaseKit() {
        return this.kitRepository.getBaseKit();
    }

    public @NotNull Optional<Kit> getReviveKit() {
        return this.kitRepository.getReviveKit();
    }
}
