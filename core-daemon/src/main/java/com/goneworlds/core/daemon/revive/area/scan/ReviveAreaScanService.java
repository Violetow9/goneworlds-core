package com.goneworlds.core.daemon.revive.area.scan;

import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.player.GamePlayerService;
import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.goneworlds.core.daemon.revive.area.ReviveAreaObserver;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.Set;
import java.util.UUID;

@Singleton
public class ReviveAreaScanService {
    private final ReviveAreaScanRepository repository;
    private final ReviveAreaScanner scanner;
    private final GamePlayerService gamePlayerService;
    private final Set<ReviveAreaObserver> observers;

    @Inject
    public ReviveAreaScanService(
            ReviveAreaScanRepository repository,
            ReviveAreaScanner scanner,
            GamePlayerService gamePlayerService,
            Set<ReviveAreaObserver> observers
    ) {
        this.repository = repository;
        this.scanner = scanner;
        this.gamePlayerService = gamePlayerService;
        this.observers = observers;
    }

    public void scanArea(@NotNull ReviveArea area) {
        ReviveAreaScanResult previousScanResult = this.repository.getByArea(area).orElse(null);
        ReviveAreaScanResult newScanResult = this.scanner.scanArea(area);

        // Persist the new scan result
        this.repository.save(area, newScanResult);

        if (previousScanResult == null) {
            for (UUID playerId : newScanResult) {
                GamePlayer gamePlayer = this.gamePlayerService.getById(playerId).orElse(null);
                if (gamePlayer == null) {
                    continue;
                }
                for (ReviveAreaObserver observer : this.observers) {
                    observer.onEnter(area, gamePlayer);
                }
            }
            return;
        }

        // Detect players who have left the area
        for (UUID playerId : previousScanResult) {
            if (!newScanResult.contains(playerId)) {
                GamePlayer gamePlayer = this.gamePlayerService.getById(playerId).orElse(null);
                if (gamePlayer == null) {
                    continue;
                }
                for (ReviveAreaObserver observer : this.observers) {
                    observer.onLeave(area, gamePlayer);
                }
            }
        }

        // Detect players who have entered the area
        for (UUID playerId : newScanResult) {
            if (!previousScanResult.contains(playerId)) {
                GamePlayer gamePlayer = this.gamePlayerService.getById(playerId).orElse(null);
                if (gamePlayer == null) {
                    continue;
                }
                for (ReviveAreaObserver observer : this.observers) {
                    observer.onEnter(area, gamePlayer);
                }
            }
        }
    }
}
