package com.goneworlds.core.daemon.phase.running.revive.area.scan;

import com.goneworlds.core.daemon.phase.running.revive.area.ReviveArea;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Created by Violetow9 on 4/1/25
 */

@RequiredArgsConstructor
public class InMemoryReviveAreaScanRepository implements ReviveAreaScanRepository {
    private final Map<ReviveArea, ReviveAreaScanResult> scanResults;

    @Override
    public @NotNull Optional<ReviveAreaScanResult> getByArea(@NotNull ReviveArea area) {
        return Optional.ofNullable(this.scanResults.get(area));
    }

    @Override
    public @NotNull Set<Map.Entry<ReviveArea, ReviveAreaScanResult>> getAll() {
        return this.scanResults.entrySet();
    }

    @Override
    public void put(@NotNull ReviveArea area, @NotNull ReviveAreaScanResult scanResult) {
        this.scanResults.put(area, scanResult);
    }

    @Override
    public void remove(@NotNull ReviveArea area) {
        this.scanResults.remove(area);
    }

    @Override
    public void clear() {
        this.scanResults.clear();
    }
}
