package com.goneworlds.core.daemon.revive.area.scan;

import com.goneworlds.core.daemon.eliminated.EliminatedService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 4/4/25
 */

@Singleton
public class AlivePlayerReviveAreaScanEntityFilter implements ReviveAreaScanEntityFilter {
    private final EliminatedService eliminatedService;

    @Inject
    public AlivePlayerReviveAreaScanEntityFilter(EliminatedService eliminatedService) {
        this.eliminatedService = eliminatedService;
    }

    @Override
    public boolean shouldIncludeEntity(@NotNull UUID entityId) {
        return this.eliminatedService.isAlive(entityId);
    }
}
