package com.goneworlds.core.daemon.revive.entity;

import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.revive.area.ReviveAreas;
import com.google.inject.Inject;
import com.google.inject.Singleton;

@Singleton
public class ReviveEntityPhaseObserver implements PhaseObserver {
    private final ReviveEntityService reviveEntityService;
    private final ReviveAreas reviveAreas;

    @Inject
    public ReviveEntityPhaseObserver(
            ReviveEntityService reviveEntityService,
            ReviveAreas reviveAreas
    ) {
        this.reviveEntityService = reviveEntityService;
        this.reviveAreas = reviveAreas;
    }

    @Override
    public void onStart() {
        this.reviveEntityService.spawnAll(this.reviveAreas);
    }

    @Override
    public void onEnd() {
        this.reviveEntityService.removeAll();
    }
}
