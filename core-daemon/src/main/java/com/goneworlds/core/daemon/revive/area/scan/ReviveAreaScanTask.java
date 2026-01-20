package com.goneworlds.core.daemon.revive.area.scan;

import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.goneworlds.core.daemon.revive.area.ReviveAreas;
import com.google.inject.Inject;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 4/3/25
 */

@Singleton
public class ReviveAreaScanTask implements Runnable {
    private final ReviveAreaScanService scanService;
    private final ReviveAreas areas;

    @Inject
    public ReviveAreaScanTask(ReviveAreaScanService scanService, ReviveAreas areas) {
        this.scanService = scanService;
        this.areas = areas;
    }

    @Override
    public void run() {
        for (ReviveArea area : this.areas) {
            this.scanService.scanArea(area);
        }
    }
}
