package com.goneworlds.core.daemon.revive.area.scan;

import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Created by Violetow9 on 4/1/25
 */

@Singleton
public class InMemoryReviveAreaScanRepository implements ReviveAreaScanRepository {
    private final Map<ReviveArea, ReviveAreaScanResult> scanResults = new ConcurrentHashMap<>();

    @Override
    public @NotNull Optional<ReviveAreaScanResult> getByArea(@NotNull ReviveArea area) {
        return Optional.ofNullable(this.scanResults.get(area));
    }

    @Override
    public @NotNull Set<Map.Entry<ReviveArea, ReviveAreaScanResult>> getAll() {
        return this.scanResults.entrySet();
    }

    @Override
    public void save(@NotNull ReviveArea area, @NotNull ReviveAreaScanResult scanResult) {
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
