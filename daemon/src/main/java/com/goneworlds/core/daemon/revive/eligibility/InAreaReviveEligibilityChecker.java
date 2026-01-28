package com.goneworlds.core.daemon.revive.eligibility;

import com.goneworlds.core.daemon.revive.ReviveEntry;
import com.goneworlds.core.daemon.revive.area.scan.ReviveAreaScanRepository;
import com.goneworlds.core.daemon.revive.area.scan.ReviveAreaScanResult;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

@Singleton
public class InAreaReviveEligibilityChecker implements ReviveEligibilityChecker {
    private final ReviveAreaScanRepository reviveAreaScanRepository;

    @Inject
    public InAreaReviveEligibilityChecker(ReviveAreaScanRepository reviveAreaScanRepository) {
        this.reviveAreaScanRepository = reviveAreaScanRepository;
    }

    @Override
    public boolean canRevive(@NotNull ReviveEntry entry) {
        ReviveAreaScanResult scanResult = this.reviveAreaScanRepository.getByArea(entry.area()).orElseThrow();
        return scanResult.contains(entry.initiator().id());
    }
}
