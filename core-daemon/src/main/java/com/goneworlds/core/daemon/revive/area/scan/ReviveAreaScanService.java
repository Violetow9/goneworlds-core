package com.goneworlds.core.daemon.revive.area.scan;

import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.goneworlds.core.daemon.revive.area.ReviveAreaEnterObserver;
import com.goneworlds.core.daemon.revive.area.ReviveAreaLeaveObserver;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.Set;
import java.util.UUID;

@Singleton
public class ReviveAreaScanService {
    private final ReviveAreaScanRepository repository;
    private final ReviveAreaScanner scanner;
    private final Set<ReviveAreaEnterObserver> enterObservers;
    private final Set<ReviveAreaLeaveObserver> leaveObservers;

    @Inject
    public ReviveAreaScanService(
            ReviveAreaScanRepository repository,
            ReviveAreaScanner scanner,
            Set<ReviveAreaEnterObserver> enterObservers,
            Set<ReviveAreaLeaveObserver> leaveObservers
    ) {
        this.repository = repository;
        this.scanner = scanner;
        this.enterObservers = enterObservers;
        this.leaveObservers = leaveObservers;
    }

    public void scanArea(@NotNull ReviveArea area) {
        ReviveAreaScanResult previousScanResult = this.repository.getByArea(area).orElse(null);
        ReviveAreaScanResult newScanResult = this.scanner.scanArea(area);

        // Persist the new scan result
        this.repository.save(area, newScanResult);

        if (previousScanResult == null) {
            for (UUID playerId : newScanResult) {
                for (ReviveAreaEnterObserver reviveAreaEnterObserver : this.enterObservers) {
                    reviveAreaEnterObserver.onEnter(area, playerId);
                }
            }
            return;
        }

        // Detect players who have left the area
        for (UUID playerId : previousScanResult) {
            if (!newScanResult.contains(playerId)) {
                for (ReviveAreaLeaveObserver reviveAreaLeaveObserver : this.leaveObservers) {
                    reviveAreaLeaveObserver.onLeave(area, playerId);
                }
            }
        }

        // Detect players who have entered the area
        for (UUID playerId : newScanResult) {
            if (!previousScanResult.contains(playerId)) {
                for (ReviveAreaEnterObserver reviveAreaEnterObserver : this.enterObservers) {
                    reviveAreaEnterObserver.onEnter(area, playerId);
                }
            }
        }
    }
}
