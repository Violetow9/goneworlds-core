package com.goneworlds.core.daemon.revive.area.scan;

import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.goneworlds.core.daemon.revive.area.ReviveAreaEnterObserver;
import com.goneworlds.core.daemon.revive.area.ReviveAreaLeaveObserver;
import com.goneworlds.core.daemon.revive.area.ReviveAreas;
import com.google.inject.Inject;

import java.util.Set;
import java.util.UUID;

/**
 * Created by Violetow9 on 4/3/25
 */

public class ReviveAreaScanTask implements Runnable {
    private final ReviveAreas reviveAreas;
    private final ReviveAreaScanRepository reviveAreaScanRepository;
    private final ReviveAreaScanner reviveAreaScanner;
    private final Set<ReviveAreaEnterObserver> reviveAreaEnterObservers;
    private final Set<ReviveAreaLeaveObserver> reviveAreaLeaveObservers;

    @Inject
    public ReviveAreaScanTask(
            ReviveAreas reviveAreas,
            ReviveAreaScanRepository reviveAreaScanRepository,
            ReviveAreaScanner reviveAreaScanner,
            Set<ReviveAreaEnterObserver> reviveAreaEnterObservers,
            Set<ReviveAreaLeaveObserver> reviveAreaLeaveObservers
    ) {
        this.reviveAreas = reviveAreas;
        this.reviveAreaScanRepository = reviveAreaScanRepository;
        this.reviveAreaScanner = reviveAreaScanner;
        this.reviveAreaEnterObservers = reviveAreaEnterObservers;
        this.reviveAreaLeaveObservers = reviveAreaLeaveObservers;
    }

    @Override
    public void run() {
        for (ReviveArea reviveArea : this.reviveAreas) {
            ReviveAreaScanResult previousScanResult = this.reviveAreaScanRepository.getByArea(reviveArea).orElse(null);
            ReviveAreaScanResult newScanResult = reviveArea.scan(this.reviveAreaScanner);

            // Persist the new scan result
            this.reviveAreaScanRepository.put(reviveArea, newScanResult);

            if (previousScanResult == null) {
                for (UUID playerId : newScanResult) {
                    for (ReviveAreaEnterObserver reviveAreaEnterObserver : this.reviveAreaEnterObservers) {
                        reviveAreaEnterObserver.onEnter(reviveArea, playerId);
                    }
                }
                continue;
            }

            // Detect players who have left the area
            for (UUID playerId : previousScanResult) {
                if (!newScanResult.contains(playerId)) {
                    for (ReviveAreaLeaveObserver reviveAreaLeaveObserver : this.reviveAreaLeaveObservers) {
                        reviveAreaLeaveObserver.onLeave(reviveArea, playerId);
                    }
                }
            }

            // Detect players who have entered the area
            for (UUID playerId : newScanResult) {
                if (!previousScanResult.contains(playerId)) {
                    for (ReviveAreaEnterObserver reviveAreaEnterObserver : this.reviveAreaEnterObservers) {
                        reviveAreaEnterObserver.onEnter(reviveArea, playerId);
                    }
                }
            }
        }
    }
}
