package com.goneworlds.core.daemon.revive.entity;

import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.revive.area.ReviveAreaRepository;
import com.google.inject.Inject;
import com.google.inject.Singleton;

@Singleton
public class ReviveEntityPhaseObserver implements PhaseObserver {
    private final ReviveEntityService reviveEntityService;
    private final ReviveAreaRepository reviveAreaRepository;

    @Inject
    public ReviveEntityPhaseObserver(
            ReviveEntityService reviveEntityService,
            ReviveAreaRepository reviveAreaRepository
    ) {
        this.reviveEntityService = reviveEntityService;
        this.reviveAreaRepository = reviveAreaRepository;
    }

    @Override
    public void onStart() {
        this.reviveEntityService.spawnAll(this.reviveAreaRepository);
    }

    @Override
    public void onEnd() {
        this.reviveEntityService.removeAll();
    }
}
