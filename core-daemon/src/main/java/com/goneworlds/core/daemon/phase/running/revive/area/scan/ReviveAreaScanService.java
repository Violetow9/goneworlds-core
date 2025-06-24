package com.goneworlds.core.daemon.phase.running.revive.area.scan;

import com.goneworlds.core.daemon.phase.running.revive.area.ReviveArea;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/**
 * Created by Violetow9 on 4/1/25
 */

@RequiredArgsConstructor
public class ReviveAreaScanService {
    private final ReviveAreaScanRepository reviveAreaScanRepository;

    public @NotNull ReviveAreaScanResult scan(
            @NotNull ReviveArea area,
            @NotNull ReviveAreaScanner scanner
    ) {
        return area.scan(scanner);
    }

    public void deleteScan(@NotNull ReviveArea area) {
        this.reviveAreaScanRepository.remove(area);
    }

    public @NotNull Optional<ReviveAreaScanResult> getLastScan(@NotNull ReviveArea area) {
        return this.reviveAreaScanRepository.getByArea(area);
    }
}
