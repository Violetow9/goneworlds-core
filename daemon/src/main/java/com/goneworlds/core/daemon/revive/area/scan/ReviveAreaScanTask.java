package com.goneworlds.core.daemon.revive.area.scan;

import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.goneworlds.core.daemon.revive.area.ReviveAreaRepository;
import com.google.inject.Inject;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 4/3/25
 */

@Singleton
public class ReviveAreaScanTask implements Runnable {
    private final ReviveAreaScanService reviveAreaScanService;
    private final ReviveAreaRepository reviveAreaRepository;

    @Inject
    public ReviveAreaScanTask(ReviveAreaScanService reviveAreaScanService, ReviveAreaRepository reviveAreaRepository) {
        this.reviveAreaScanService = reviveAreaScanService;
        this.reviveAreaRepository = reviveAreaRepository;
    }

    @Override
    public void run() {
        for (ReviveArea area : this.reviveAreaRepository.getAll()) {
            this.reviveAreaScanService.scanArea(area);
        }
    }
}
